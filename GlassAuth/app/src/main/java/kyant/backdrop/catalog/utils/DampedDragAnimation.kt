package com.kyant.backdrop.catalog.utils

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.AnimationSpec
import androidx.compose.animation.core.animate
import androidx.compose.animation.core.spring
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.foundation.MutatorMutex
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.input.pointer.util.VelocityTracker
import androidx.compose.ui.unit.IntSize
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlin.math.abs
import kotlin.time.Clock

class DampedDragAnimation(
    private val animationScope: CoroutineScope,
    val initialValue: Float,
    val valueRange: ClosedRange<Float>,
    val visibilityThreshold: Float,
    val initialScale: Float,
    val pressedScale: Float,
    val onDragStarted: DampedDragAnimation.(position: Offset) -> Unit,
    val onDragStopped: DampedDragAnimation.() -> Unit,
    val onDrag: DampedDragAnimation.(size: IntSize, dragAmount: Offset) -> Unit,
    // 动画节奏开放给调用方：底栏要跟着手指跑，开关则要像 iOS 那样慢一拍。
    // 默认值沿用库里原来那套（偏快），需要慢的地方自己传。
    private val valueAnimationSpec: AnimationSpec<Float> =
        spring(1f, 1000f, visibilityThreshold),
    private val pressProgressAnimationSpec: AnimationSpec<Float> =
        spring(1f, 1000f, 0.001f),
    private val scaleXAnimationSpec: AnimationSpec<Float> =
        spring(0.6f, 250f, 0.001f),
    private val scaleYAnimationSpec: AnimationSpec<Float> =
        spring(0.7f, 250f, 0.001f)
) {

    private val velocityAnimationSpec =
        spring(0.5f, 300f, visibilityThreshold * 10f)

    // 拖动位置不再用 Animatable：每来一个触摸事件就 launch 一次 animateTo，
    // 快速拖动时一帧内堆几十个协程互相取消，就是“速度一快就卡”的根源。
    // 现在拖动期间直接改状态值（1:1 跟手），松手才起一次动画。
    private val valueState = mutableFloatStateOf(initialValue)
    private val targetState = mutableFloatStateOf(initialValue)
    private val velocityState = mutableFloatStateOf(0f)
    private val pressProgressAnimation =
        Animatable(0f, 0.001f)
    private val scaleXAnimation =
        Animatable(initialScale, 0.001f)
    private val scaleYAnimation =
        Animatable(initialScale, 0.001f)

    private val mutatorMutex = MutatorMutex()

    // 点按专用：一次完整的“弹起再落下”，不受 mutatorMutex 影响，
    // 连点再快也会把上一次掐掉重来，不会出现“点了没泡泡”
    private val pulseAnimation = Animatable(0f, 0.001f)
    private var pulseJob: kotlinx.coroutines.Job? = null

    private val velocityTracker = VelocityTracker()


    // 每次 animateToValue 领一个号。被后来的调用取消时（mutatorMutex 会取消），
    // 老的那次 finally 不许再执行 release —— 否则新动画刚把泡泡吹起来，
    // 老动画的 release 立刻把按压值收回去，就是“滑得快就弹不起来”。
    private var animationToken = 0

    val value: Float get() = valueState.floatValue
    val progress: Float get() = (value - valueRange.start) / (valueRange.endInclusive - valueRange.start)
    val targetValue: Float get() = targetState.floatValue
    val pressProgress: Float get() = pressProgressAnimation.value
    /** 长按/拖动带来的压力值 与 点按脉冲 取大的那个，泡泡不会因为连点被吃掉 */
    val pressVisual: Float get() = maxOf(pressProgressAnimation.value, pulseAnimation.value)
    val scaleX: Float get() = scaleXAnimation.value
    val scaleY: Float get() = scaleYAnimation.value
    val velocity: Float get() = velocityState.floatValue

    val modifier: Modifier = Modifier.pointerInput(Unit) {
        inspectDragGestures(
            onDragStart = { down ->
                onDragStarted(down.position)
                press()
            },
            onDragEnd = {
                onDragStopped()
                release()
            },
            onDragCancel = {
                onDragStopped()
                release()
            }
        ) { change, dragAmount ->
            onDrag(size, dragAmount)
        }
    }

    /** 点一下标签就放一次泡泡：弹起到 1、停 ~90ms、再落回去，全程约 0.35 秒 */
    fun pulse() {
        pulseJob?.cancel()
        pulseJob = animationScope.launch {
            pulseAnimation.snapTo(0f)
            pulseAnimation.animateTo(1f, spring(1f, 1100f, 0.001f))
            kotlinx.coroutines.delay(90)
            pulseAnimation.animateTo(0f, spring(1f, 320f, 0.001f))
        }
    }

    fun press() {
        velocityTracker.resetTracking()
        animationScope.launch {
            // 手指一落下就鼓起来，不等 —— 以前用弹簧要 0.18~0.29 秒才长满，
            // 按得稍快一点动画还没走完就抬手了，看上去就是“非要按住一会儿才弹”。
            launch { pressProgressAnimation.animateTo(1f, pressProgressAnimationSpec) }
            launch { scaleXAnimation.animateTo(pressedScale, scaleXAnimationSpec) }
            launch { scaleYAnimation.animateTo(pressedScale, scaleYAnimationSpec) }
        }
    }

    fun release() {
        animationScope.launch {
            // 抄开源库的做法：松手后先不急着缩小，等位置基本滑到目标再收，
            // 这样按下放大的那一坨会跟着一起“弹”过去，才有泡泡感。
            // 但必须兜住两种意外：动画被取消、或者根本没开始 —— 最多等 1.2 秒就收，
            // 否则按压态会一直挂着（那就是之前“按一下就不见了”的原因）。
            runCatching {
                awaitFrame()
                if (value != targetValue) {
                    // 阈值放宽到 6%，等的时间上限收到 0.5 秒：
                    // 这就是“滑到位就松手”，不是硬拖 1.2 秒
                    val threshold = (valueRange.endInclusive - valueRange.start) * 0.025f
                    kotlinx.coroutines.withTimeoutOrNull(550L) {
                        snapshotFlow { valueState.floatValue }
                            .filter { abs(it - targetState.floatValue) < threshold }
                            .first()
                    }
                }
            }
            launch { pressProgressAnimation.animateTo(0f, pressProgressAnimationSpec) }
            launch { scaleXAnimation.animateTo(initialScale, scaleXAnimationSpec) }
            launch { scaleYAnimation.animateTo(initialScale, scaleYAnimationSpec) }
        }
    }

    fun updateValue(value: Float) {
        val targetValue = value.coerceIn(valueRange)
        targetState.floatValue = targetValue
        // 拖动中直接赋值，不 launch、不插值，快速划过也不会积协程
        valueState.floatValue = targetValue
        updateVelocity()
    }

    fun animateToValue(value: Float) {
        animationScope.launch {
            val token = ++animationToken
            try {
                mutatorMutex.mutate {
                    press()
                    val targetValue = value.coerceIn(valueRange)
                    targetState.floatValue = targetValue
                    animate(
                        valueState.floatValue,
                        targetValue,
                        animationSpec = valueAnimationSpec
                    ) { v, _ ->
                        valueState.floatValue = v
                    }
                    if (velocityState.floatValue != 0f) {
                        animate(
                            velocityState.floatValue,
                            0f,
                            animationSpec = velocityAnimationSpec
                        ) { v, _ -> velocityState.floatValue = v }
                    }
                }
            } finally {
                // mutate 会被下一次点击 / 下一次拖动取消（collectLatest、快速连点都会），
                // 原来 release() 写在 mutate 里面，一取消就永远跑不到 —— 按压值停在 1，
                // 泡泡一直保持放大且没有底色，看着就是“胶囊按一下就没了、再也弹不回来”。
                // 但只有“最新那次”才许 release，被顶掉的旧任务一律不管。
                if (token == animationToken) release()
            }
        }
    }

    private fun updateVelocity() {
        velocityTracker.addPosition(
            Clock.System.now().toEpochMilliseconds(),
            Offset(value, 0f)
        )
        val range = valueRange.endInclusive - valueRange.start
        val raw = if (range > 0f) velocityTracker.calculateVelocity().x / range else 0f
        // 速度值直接写，不再每次 launch 一次弹簧动画（原来每帧一个协程）；
        // 快速甩动时速度可能大得离谱甚至算成无穷，先夹到合理范围，避免把缩放算坏
        velocityState.floatValue = if (raw.isFinite()) raw.coerceIn(-20f, 20f) else 0f
    }
}
