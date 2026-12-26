package com.kyant.backdrop.catalog.components

import androidx.compose.animation.core.spring
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.util.fastCoerceIn
import androidx.compose.ui.util.lerp
import com.kyant.backdrop.Backdrop
import com.kyant.backdrop.backdrops.layerBackdrop
import com.kyant.backdrop.backdrops.rememberBackdrop
import com.kyant.backdrop.backdrops.rememberCombinedBackdrop
import com.kyant.backdrop.backdrops.rememberLayerBackdrop
import com.kyant.backdrop.catalog.utils.DampedDragAnimation
import com.kyant.backdrop.catalog.utils.LocalGlassLight
import com.kyant.backdrop.drawBackdrop
import com.kyant.backdrop.effects.blur
import com.kyant.backdrop.effects.lens
import com.kyant.backdrop.highlight.Highlight
import com.kyant.backdrop.shadow.InnerShadow
import com.kyant.backdrop.shadow.Shadow
import com.kyant.shapes.Capsule
import kotlinx.coroutines.flow.collectLatest

@Composable
fun LiquidToggle(
    selected: () -> Boolean,
    onSelect: (Boolean) -> Unit,
    backdrop: Backdrop,
    modifier: Modifier = Modifier
) {
    val isLightTheme = LocalGlassLight.current
    val accentColor =
        if (isLightTheme) Color(0xFF34C759)
        else Color(0xFF30D158)
    val trackColor =
        if (isLightTheme) Color(0xFF787878).copy(0.2f)
        else Color(0xFF787880).copy(0.36f)

    // onDragStopped 被 remember 固化在 DampedDragAnimation 里，
    // 如果直接捕获 selected / onSelect，拿到的是首次组合时的那份闭包：
    // 父层传的是 Boolean 参数时它被固化成常量，点按就只能单向切换（能开不能关）。
    // 用 rememberUpdatedState 保证每次读到的都是最新的状态与回调。
    val latestSelected = rememberUpdatedState(selected)
    val latestOnSelect = rememberUpdatedState(onSelect)

    val density = LocalDensity.current
    val isLtr = LocalLayoutDirection.current == LayoutDirection.Ltr
    val dragWidth = with(density) { 20f.dp.toPx() }
    val animationScope = rememberCoroutineScope()
    var didDrag by remember { mutableStateOf(false) }
    // 只有手指还按着的时候才 1:1 跟手；松手必须走动画，否则就是“瞬移”
    var dragging by remember { mutableStateOf(false) }
    var fraction by remember { mutableFloatStateOf(if (selected()) 1f else 0f) }
    val dampedDragAnimation = remember(animationScope) {
        DampedDragAnimation(
            animationScope = animationScope,
            initialValue = fraction,
            valueRange = 0f..1f,
            visibilityThreshold = 0.001f,
            initialScale = 1f,
            pressedScale = 1.5f,
            onDragStarted = { dragging = true },
            onDragStopped = {
                dragging = false
                val target = if (didDrag) {
                    if (targetValue >= 0.5f) 1f else 0f
                } else {
                    if (latestSelected.value()) 0f else 1f
                }
                didDrag = false
                // 这里以前是直接把目标值写进去（updateValue），白色圆钮瞬间跳到对面，
                // 后面的动画等于从终点再动到终点，所以永远看不到过程 = 瞬移。
                // 现在只记目标，真正的位置交给 animateToValue 滑过去。
                fraction = target
                animateToValue(target)
                latestOnSelect.value(target == 1f)
            },
            onDrag = { _, dragAmount ->
                if (!didDrag) {
                    didDrag = dragAmount.x != 0f
                }
                val delta = dragAmount.x / dragWidth
                fraction =
                    if (isLtr) (fraction + delta).fastCoerceIn(0f, 1f)
                    else (fraction - delta).fastCoerceIn(0f, 1f)
            },
            // 开关的节奏单独放慢：像 iOS 那样差不多 0.45s 走完，带一点点回弹，
            // 按下放大和回弹也一起放慢，不再“啪”一下就完事
            // 完全照抄开源原版 Kyant0/AndroidLiquidGlass 的四条弹簧，
            // 不做任何“放慢”改动：spring(1.0, 1000, 0.001) 约 0.29 秒走完
            valueAnimationSpec = spring(1f, 1000f, 0.001f),
            pressProgressAnimationSpec = spring(1f, 1000f, 0.001f),
            scaleXAnimationSpec = spring(0.6f, 250f, 0.001f),
            scaleYAnimationSpec = spring(0.7f, 250f, 0.001f)
        )
    }
    LaunchedEffect(dampedDragAnimation) {
        snapshotFlow { fraction }
            .collectLatest { fraction ->
                // 拖动中才跟手；程序改（点按 / 外部改状态）一律走动画
                if (dragging) dampedDragAnimation.updateValue(fraction)
            }
    }
    LaunchedEffect(Unit) {
        snapshotFlow { latestSelected.value() }
            .collectLatest { isSelected ->
                val target = if (isSelected) 1f else 0f
                // 已经在往同一个目标走（onDragStopped 刚起过动画）就不要再起一次，
                // 两次 animateToValue 会互相取消、从半路重来，时长就一次一个样
                if (target != fraction && dampedDragAnimation.targetValue != target) {
                    fraction = target
                    dampedDragAnimation.animateToValue(target)
                }
            }
    }

    val trackBackdrop = rememberLayerBackdrop()

    Box(
        modifier,
        contentAlignment = Alignment.CenterStart
    ) {
        Box(
            Modifier
                .layerBackdrop(trackBackdrop)
                .clip(Capsule())
                .drawBehind {
                    val fraction = dampedDragAnimation.value
                    drawRect(lerp(trackColor, accentColor, fraction))
                }
                .size(64f.dp, 28f.dp)
        )

        Box(
            Modifier
                .graphicsLayer {
                    val fraction = dampedDragAnimation.value
                    val padding = 2f.dp.toPx()
                    translationX =
                        if (isLtr) lerp(padding, padding + dragWidth, fraction)
                        else lerp(-padding, -(padding + dragWidth), fraction)
                }
                .semantics {
                    role = Role.Switch
                }
                .then(dampedDragAnimation.modifier)
                .drawBackdrop(
                    backdrop = rememberCombinedBackdrop(
                        backdrop,
                        rememberBackdrop(trackBackdrop) { drawBackdrop ->
                            val progress = dampedDragAnimation.pressProgress
                            val scaleX = lerp(2f / 3f, 0.75f, progress)
                            val scaleY = lerp(0f, 0.75f, progress)
                            scale(scaleX, scaleY) {
                                drawBackdrop()
                            }
                        }
                    ),
                    shape = { Capsule() },
                    effects = {
                        val progress = dampedDragAnimation.pressProgress
                        blur(8f.dp.toPx() * (1f - progress))
                        lens(
                            5f.dp.toPx() * progress,
                            10f.dp.toPx() * progress,
                            chromaticAberration = true
                        )
                    },
                    highlight = {
                        val progress = dampedDragAnimation.pressProgress
                        Highlight.Ambient.copy(
                            width = Highlight.Ambient.width / 1.5f,
                            blurRadius = Highlight.Ambient.blurRadius / 1.5f,
                            alpha = progress
                        )
                    },
                    shadow = {
                        Shadow(
                            radius = 4f.dp,
                            color = Color.Black.copy(alpha = 0.05f)
                        )
                    },
                    innerShadow = {
                        val progress = dampedDragAnimation.pressProgress
                        InnerShadow(
                            radius = 4f.dp * progress,
                            alpha = progress
                        )
                    },
                    layerBlock = {
                        // 圆钮保留一定的液态拉伸：滑动时横向略拉长、纵向略收，
                        // 幅度控制在 12% 以内，快滑也不会被拉成椭圆或者消失。
                        val sx = dampedDragAnimation.scaleX.takeIf { it.isFinite() } ?: 1f
                        val sy = dampedDragAnimation.scaleY.takeIf { it.isFinite() } ?: 1f
                        val v = (dampedDragAnimation.velocity / 60f)
                            .let { if (it.isFinite()) it else 0f }
                            .fastCoerceIn(-0.12f, 0.12f)
                        scaleX = (sx / (1f - v * 0.75f)).fastCoerceIn(0.85f, 1.7f)
                        scaleY = (sy * (1f - v * 0.35f)).fastCoerceIn(0.85f, 1.7f)
                    },
                    onDrawSurface = {
                        val progress = dampedDragAnimation.pressProgress
                        drawRect(Color.White.copy(alpha = 1f - progress))
                    }
                )
                .size(40f.dp, 24f.dp)
        )
    }
}
