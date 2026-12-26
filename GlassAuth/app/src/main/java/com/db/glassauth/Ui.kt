package com.db.glassauth

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Image
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.ui.unit.IntOffset
import com.kyant.backdrop.catalog.components.LiquidButton
import com.kyant.shapes.Capsule
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.focusable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.key
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.animation.core.Animatable
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.changedToUpIgnoreConsumed
import androidx.compose.ui.input.pointer.positionChange
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import kotlin.math.abs
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kyant.backdrop.Backdrop
import com.kyant.backdrop.backdrops.rememberLayerBackdrop
import com.kyant.backdrop.backdrops.layerBackdrop
import com.kyant.backdrop.backdrops.rememberCombinedBackdrop
import com.kyant.backdrop.backdrops.rememberBackdrop
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.util.lerp
import com.kyant.backdrop.drawBackdrop
import com.kyant.backdrop.effects.blur as glassBlur
import com.kyant.backdrop.effects.lens
import com.kyant.backdrop.effects.vibrancy
import com.kyant.backdrop.highlight.Highlight
import com.kyant.backdrop.isRenderEffectSupported
import com.kyant.backdrop.shadow.InnerShadow
import com.kyant.backdrop.shadow.Shadow
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/* ---------------------------------- 主题 ---------------------------------- */

internal data class Palette(
    val isLight: Boolean,
    val title: Color,
    val subtitle: Color,
    val body: Color,
    val label: Color,
    val film: Color,
    val fallback: Color
)

private val DarkPalette = Palette(
    isLight = false,
    title = Color.White,
    subtitle = Color(0xB3FFFFFF),
    body = Color(0xE6FFFFFF),
    label = Color(0xB3FFFFFF),
    film = Color(0x08FFFFFF),
    fallback = Color(0x1AFFFFFF)
)

private val LightPalette = Palette(
    isLight = true,
    title = Color(0xFF0E1116),
    subtitle = Color(0x8A101623),
    body = Color(0xE60E1116),
    label = Color(0x8A101623),
    film = Color(0x33FFFFFF),
    fallback = Color(0xE6F2F4FA)
)

internal val LocalPalette = staticCompositionLocalOf { DarkPalette }

internal fun paletteFor(light: Boolean) = if (light) LightPalette else DarkPalette

@Composable
internal fun titleStyle() = TextStyle(
    color = LocalPalette.current.title,
    fontSize = 28.sp,
    fontWeight = FontWeight.SemiBold
)

@Composable
internal fun subtitleStyle() = TextStyle(color = LocalPalette.current.subtitle, fontSize = 13.sp)
@Composable
internal fun bodyStyle() = TextStyle(color = LocalPalette.current.body, fontSize = 15.sp)
@Composable
internal fun labelStyle() = TextStyle(color = LocalPalette.current.label, fontSize = 12.sp)
@Composable
internal fun captionStyle() = TextStyle(
    color = LocalPalette.current.label,
    fontSize = 12.sp,
    lineHeight = 18.sp
)

/* ---------------------------------- 排版 ---------------------------------- */

/**
 * 平板 / 电视这种宽屏：内容不再拉满整屏，居中限宽；手机上行为和以前完全一样。
 * 阈值由 MainActivity 用 screenWidthDp 算，见 LocalWide。
 */
internal val LocalWide = compositionLocalOf { false }

@Composable
internal fun PageColumn(
    bottomPadding: Int = 130,
    modifier: Modifier = Modifier,
    scrollState: androidx.compose.foundation.ScrollState = rememberScrollState(),
    content: @Composable ColumnScope.() -> Unit
) {
    val wide = LocalWide.current
    val tv = LocalTv.current
    // 电视有 overscan：屏幕四边会被电视机自己裁掉一圈，所以左右再多留一点、顶部抬高
    val side = if (tv) 48.dp else 20.dp
    val top = if (tv) 40.dp else 54.dp
    Box(
        Modifier
            .fillMaxSize()
            .then(modifier)
            .verticalScroll(scrollState)
    ) {
        Column(
            Modifier
                .align(Alignment.TopCenter)
                .then(if (wide) Modifier.widthIn(max = 780.dp) else Modifier)
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(start = side, end = side, top = top, bottom = bottomPadding.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            content = content
        )
    }
}

@Composable
internal fun GlassCard(
    backdrop: Backdrop,
    cornerDp: Int = 26,
    content: @Composable ColumnScope.() -> Unit
) {
    val effectsSupported = isRenderEffectSupported()
    val p = LocalPalette.current
    val style = LocalGlassStyle.current
    val lowEnd = LocalLowEnd.current
    val blurDp = if (lowEnd) style.blurDp.coerceAtMost(8f) else style.blurDp
    val lensAmount = if (lowEnd) 6f else 10f
    val radius = if (cornerDp != 26) cornerDp.dp else style.cornerDp.dp

    Column(
        Modifier
            .fillMaxWidth()
            .drawBackdrop(
                backdrop = backdrop,
                shape = { RoundedCornerShape(radius) },
                effects = {
                    vibrancy()
                    if (blurDp > 0.5f) glassBlur(blurDp.dp.toPx())
                    if (lowEnd) lens(lensAmount.dp.toPx(), 10f.dp.toPx())
                    else lens(10f.dp.toPx(), 18f.dp.toPx())
                },
                highlight = { Highlight.Default },
                shadow = { Shadow(radius = 18f.dp) },
                onDrawSurface = {
                    if (effectsSupported) {
                        drawRect(p.film.copy(alpha = p.film.alpha * style.opacity))
                    } else {
                        drawRect(p.fallback)
                    }
                }
            )
            .padding(18.dp),
        content = content
    )
}

/* 小胶囊按钮：直接用开源库的 LiquidButton（折射/高光/按压光斑/可拖动都在库里），只压矮一点 */
@Composable
internal fun GlassChip(
    text: String,
    selected: Boolean,
    backdrop: Backdrop,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val p = LocalPalette.current
    LiquidButton(
        onClick = onClick,
        backdrop = backdrop,
        modifier = modifier,
        tint = if (selected) Color(0xFF0A84FF) else Color.Unspecified,
        height = 36.dp,
        contentPaddingHorizontal = 6.dp
    ) {
        BasicText(
            text,
            style = TextStyle(
                color = if (selected) Color.White else p.body,
                fontSize = 13.sp
            )
        )
    }
}

/* 玻璃输入框：白膜 + 折射 + 内阴影，和卡片同源 */
@Composable
internal fun GlassField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    backdrop: Backdrop,
    monospace: Boolean = false,
    password: Boolean = false,
    numberOnly: Boolean = false,
    focusRequester: androidx.compose.ui.focus.FocusRequester? = null,
    onFocusChange: ((Boolean) -> Unit)? = null
) {
    val p = LocalPalette.current
    val style = LocalGlassStyle.current
    var focused by remember { mutableStateOf(false) }
    // 照开源库 LiquidSearchField 的样式：一颗胶囊玻璃，里面只放文字，
    // 没有放大镜、没有清除叉，就是一个玻璃搜索框
    Column(Modifier.fillMaxWidth()) {
        BasicText(label, style = TextStyle(color = p.label, fontSize = 12.sp))
        Spacer(Modifier.height(6.dp))
        Row(
            Modifier
                .fillMaxWidth()
                .height(46.dp)
                .drawBackdrop(
                    backdrop = backdrop,
                    shape = { Capsule() },
                    effects = {
                        vibrancy()
                        if (style.blurDp > 0.5f) glassBlur(style.blurDp.dp.toPx() * 0.7f)
                        lens(10f.dp.toPx(), 24f.dp.toPx(), depthEffect = true)
                    },
                    highlight = { Highlight(width = 1f.dp, alpha = 0.9f) },
                    shadow = { Shadow(radius = 8f.dp, color = Color.Black.copy(alpha = 0.12f)) },
                    innerShadow = { InnerShadow(radius = 10f.dp) },
                    onDrawSurface = {
                        drawRect(p.film)
                        if (focused) drawRect(Color.White.copy(alpha = 0.05f))
                    }
                )
                .padding(horizontal = 18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(Modifier.weight(1f), contentAlignment = Alignment.CenterStart) {
                if (value.isEmpty()) {
                    BasicText(
                        placeholder,
                        style = TextStyle(color = p.label.copy(alpha = 0.7f), fontSize = 15.sp)
                    )
                }
                BasicTextField(
                    value = value,
                    onValueChange = onValueChange,
                    singleLine = true,
                    textStyle = TextStyle(
                        color = p.body,
                        fontSize = 15.sp,
                        fontFamily = if (monospace) {
                            androidx.compose.ui.text.font.FontFamily.Monospace
                        } else {
                            null
                        }
                    ),
                    visualTransformation = if (password) {
                        androidx.compose.ui.text.input.PasswordVisualTransformation()
                    } else {
                        androidx.compose.ui.text.input.VisualTransformation.None
                    },
                    cursorBrush = SolidColor(p.body),
                    keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(
                        keyboardType = if (numberOnly) {
                            androidx.compose.ui.text.input.KeyboardType.Number
                        } else {
                            androidx.compose.ui.text.input.KeyboardType.Text
                        },
                        imeAction = androidx.compose.ui.text.input.ImeAction.Done
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .onFocusChanged {
                            focused = it.isFocused
                            onFocusChange?.invoke(it.isFocused)
                        }
                        .then(
                            if (focusRequester != null) {
                                Modifier.focusRequester(focusRequester)
                            } else {
                                Modifier
                            }
                        )
                )
            }
        }
    }
}

/* 顶部浅色 / 深色切换 */
@Composable
internal fun ThemeSwitch(
    backdrop: Backdrop,
    light: Boolean,
    onToggle: () -> Unit,
    modifier: Modifier = Modifier
) {
    val p = LocalPalette.current
    var pressed by remember { mutableStateOf(false) }
    val press by animateFloatAsState(
        targetValue = if (pressed) 1f else 0f,
        animationSpec = spring(dampingRatio = 0.6f, stiffness = Spring.StiffnessMedium),
        label = "themePress"
    )

    Row(
        modifier
            .graphicsLayer {
                val s = 1f - 0.05f * press
                scaleX = s
                scaleY = s
            }
            .drawBackdrop(
                backdrop = backdrop,
                shape = { RoundedCornerShape(50) },
                effects = {
                    vibrancy()
                    lens(6f.dp.toPx(), 12f.dp.toPx())
                },
                highlight = { Highlight.Default },
                shadow = { Shadow(radius = 10f.dp) },
                onDrawSurface = { drawRect(p.film) }
            )
            .pointerInput(Unit) {
                detectTapGestures(
                    onPress = {
                        pressed = true
                        tryAwaitRelease()
                        pressed = false
                    },
                    onTap = { onToggle() }
                )
            }
            .padding(horizontal = 12.dp, vertical = 7.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Box(
            Modifier
                .size(9.dp)
                .background(if (light) Color(0xFFF2A93B) else Color(0xFF86A8FF), CircleShape)
        )
        BasicText(if (light) S("s180") else S("s181"), style = TextStyle(color = p.body, fontSize = 12.sp))
    }
}

/* ---------------------------------- 玻璃样式（可调） ---------------------------------- */

/** 卡片的模糊、圆角、玻璃浓度，全局由设置页控制 */
internal data class GlassStyle(
    val blurDp: Float = 14f,
    val cornerDp: Int = 26,
    val opacity: Float = 1f
)

internal val LocalGlassStyle = compositionLocalOf { GlassStyle() }

/** 低端机标记：由 MainActivity 判定后注入，用来砍掉最贵的几项效果 */
internal val LocalLowEnd = compositionLocalOf { false }

internal fun detectLowEnd(context: android.content.Context): Boolean {
    val am = context.getSystemService(android.content.Context.ACTIVITY_SERVICE)
            as? android.app.ActivityManager
    val lowRam = am?.isLowRamDevice == true
    val memClass = am?.memoryClass ?: 512
    val cores = Runtime.getRuntime().availableProcessors()
    return lowRam || memClass <= 192 || cores <= 4
}

/* ---------------------------------- 背景预设 ---------------------------------- */

internal data class BgPreset(
    val id: Int,
    val name: String,
    val light: Boolean,
    val base: Color,
    val blobs: List<Color>
)

// 色值来源：把各家自带壁纸下下来，缩到 160px 用中位切分量化取主色，
// 暗底取画面最暗的那一档，光晕取占比最高的 4 个主色（原始值见每行注释），
// 再统一提亮/提饱和到能在暗底上发光的程度。不是凭印象调色。
internal const val CUSTOM_BG_ID = 99

internal val bgPresets = listOf(
    BgPreset(
        id = 0, name = "s182", light = false,
        base = Color(0xFF030A15),
        // 原始主色 #16275E 55% / #142D97 / #576DDC / #1F566B
        blobs = listOf(
            Color(0xCC4F6BE0), Color(0xCC2B4ACB), Color(0xAA58AECE), Color(0xAA9AA8DD)
        )
    ),
    BgPreset(
        id = 1, name = "s183", light = false,
        base = Color(0xFF0D0503),
        // 原始主色 #1D0D07 57% / #5A290B / #A1561B / #DFA756 / #585D5C
        blobs = listOf(
            Color(0xD9DFA756), Color(0xAA585D5C), Color(0xCCA1561B), Color(0xAADA8F31)
        )
    ),
    BgPreset(
        id = 2, name = "s184", light = false,
        base = Color(0xFF0D0913),
        // 原始主色 #A4699E 43% / #272653 / #554961 / #D46E97，绿色取自同批流体壁纸
        blobs = listOf(
            Color(0xCCCE58C2), Color(0xCCD65153), Color(0xAA50D78F), Color(0xAA8A58CE)
        )
    ),
    BgPreset(
        id = 3, name = "s185", light = true,
        base = Color(0xFFE9F1FF),
        // 原始主色 #D6DBFA 40% / #ADCFFA / #94B6FB / #689FFB / #C1BEF0
        blobs = listOf(
            Color(0xB39FBBFF), Color(0xA66FA4FF), Color(0x99FFC2D6), Color(0x99C9C4F5)
        )
    ),
    BgPreset(
        id = 4, name = "s186", light = false,
        base = Color(0xFF060D17),
        // 原始主色 #246895 38% / #134A72 / #64A7D0 / #98CBE8
        blobs = listOf(
            Color(0xCC52A1D5), Color(0xCC246895), Color(0xAA98CBE8), Color(0xAA134A72)
        )
    ),
    BgPreset(
        id = 5, name = "s187", light = false,
        base = Color(0xFF061218),
        // 原始主色 #E8D3A3 42% / #9DD0DD / #66CDF2 / #EF9C60
        blobs = listOf(
            Color(0xCCEB853C), Color(0xCC39BEEE), Color(0xAADEC07C), Color(0xAA58B6CE)
        )
    ),
    BgPreset(
        id = 6, name = "s188", light = false,
        base = Color(0xFF120718),
        // 原始主色 #DDA2F3 40% / #6158D8 / #E2CDF6 / #5C1B61 / #D75FA5
        blobs = listOf(
            Color(0xCCDDA2F3), Color(0xC86158D8), Color(0xAAD75FA5), Color(0xAA9E66E9)
        )
    ),
    BgPreset(
        id = 7, name = "s189", light = false,
        base = Color(0xFF080405),
        // 原始主色 #E9CCB1 11% / #E8BAA3 / #EF9E5E / #ABCFB2 / #B0B0D1
        blobs = listOf(
            Color(0xCCEF9E5E), Color(0xCCE9CCB1), Color(0xAAABCFB2), Color(0xAAB0B0D1)
        )
    ),
    BgPreset(
        id = 8, name = "s190", light = false,
        base = Color(0xFF040913),
        // 原始主色 #09152B 48% / #132A57 / #2C569B / #6494CE / #8CB4DD，绿色取自同批
        blobs = listOf(
            Color(0xCC4E7DD9), Color(0xCC2FAE7A), Color(0xAA8CB4DD), Color(0xAA2C569B)
        )
    ),
    BgPreset(
        id = 9, name = "s191", light = false,
        base = Color(0xFF010208),
        // 原始主色 #030613 58% / #072458 / #14679A / #1A9DD3 / #012B8E
        blobs = listOf(
            Color(0xCC012B8E), Color(0xCC1A9DD3), Color(0xAAE19046), Color(0xAA14679A)
        )
    ),
    BgPreset(
        id = 10, name = "s192", light = true,
        base = Color(0xFFF3F5FA),
        blobs = listOf(
            Color(0xB37C9BFF), Color(0xA68FD9C8), Color(0x99FFB7D5), Color(0x99C6B8FF)
        )
    ),
    BgPreset(
        id = 11, name = "s193", light = false,
        base = Color(0xFF000000),
        blobs = listOf(
            Color(0x33DFA756), Color(0x22585D5C), Color(0x1AC97424), Color(0x1A8E4A12)
        )
    )
)

internal fun presetOf(id: Int): BgPreset = bgPresets.getOrElse(id) { bgPresets[0] }

/* ---------------------------------- 背景 ---------------------------------- */

@Composable
internal fun AnimatedBackground(
    modifier: Modifier = Modifier,
    preset: BgPreset,
    customPath: String? = null,
    animate: Boolean = true
) {
    // 自定义图片背景：直接铺图 + 一层压暗，玻璃照样实时折射它
    if (customPath != null) {
        val bitmap = remember(customPath) {
            runCatching { android.graphics.BitmapFactory.decodeFile(customPath) }
                .getOrNull()
                ?.asImageBitmap()
        }
        Box(modifier) {
            if (bitmap != null) {
                Image(
                    bitmap = bitmap,
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            } else {
                Box(Modifier.fillMaxSize().background(Color(0xFF07080F)))
            }
            // 只压一点点暗保证白字可读，不做模糊：卡片自己会折射模糊，
            // 背景再糊一层就没有清晰度可言了
            Box(Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.18f)))
        }
        return
    }

    var progress by remember { mutableFloatStateOf(0f) }

    val resumed = LocalResumed.current
    // 低端机不跑动画：背景静止，省掉每一帧的玻璃重录；退后台也立刻停
    LaunchedEffect(animate, resumed) {
        if (!animate || !resumed) return@LaunchedEffect
        val start = withFrameNanos { it }
        while (true) {
            withFrameNanos { now ->
                val t = ((now - start) / 1_000_000_000f / 30f) % 1f
                // 背景限帧：玻璃不会每帧重录
                if (t > progress + 0.03f || t < progress) {
                    progress = t
                }
            }
        }
    }

    Canvas(modifier) {
        val w = size.width
        val h = size.height
        val a = progress * 2f * PI.toFloat()

        drawRect(preset.base)

        fun blob(cx: Float, cy: Float, radius: Float, color: Color) {
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(color, Color.Transparent),
                    center = Offset(cx, cy),
                    radius = radius
                ),
                radius = radius,
                center = Offset(cx, cy)
            )
        }

        // 四个柔光块按预设配色走，位置与速度保持同一套节奏，
        // 这样换背景只是换颜色，玻璃的折射关系不变
        blob(
            w * (0.22f + 0.09f * cos(a)),
            h * (0.14f + 0.05f * sin(a)),
            w * 0.70f,
            preset.blobs[0]
        )
        blob(
            w * (0.86f + 0.08f * sin(a * 1.3f)),
            h * (0.30f + 0.06f * cos(a * 0.8f)),
            w * 0.62f,
            preset.blobs[1]
        )
        blob(
            w * (0.52f + 0.13f * cos(a * 0.7f)),
            h * (0.72f + 0.05f * sin(a * 1.1f)),
            w * 0.74f,
            preset.blobs[2]
        )
        blob(
            w * (0.14f + 0.06f * cos(a * 1.7f)),
            h * (0.90f + 0.04f * sin(a * 0.9f)),
            w * 0.58f,
            preset.blobs[3]
        )
    }
}

/* ---------------------------------- 弹窗 ---------------------------------- */

/** 横向还能移动多少：屏宽减去卡片宽度的一半，再留点边 */
private fun rowLimit(screenW: Float, cardW: Float, margin: Float): Float =
    ((screenW - cardW) / 2f - margin).coerceAtLeast(0f)


@Composable
internal fun GlassDialogFrame(
    backdrop: Backdrop,
    visible: Boolean,
    onDismiss: () -> Unit,
    content: @Composable ColumnScope.() -> Unit
) {
    val progress by animateFloatAsState(
        targetValue = if (visible) 1f else 0f,
        animationSpec = spring(dampingRatio = 0.78f, stiffness = Spring.StiffnessMediumLow),
        label = "dialog"
    )
    if (progress < 0.01f) return
    val p = LocalPalette.current
    val effectsSupported = isRenderEffectSupported()

    Box(
        Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.34f * progress))
            .pointerInput(Unit) { detectTapGestures { onDismiss() } },
        contentAlignment = Alignment.Center
    ) {
        val maxCardH = (LocalConfiguration.current.screenHeightDp * 0.76f).dp
        Column(
            Modifier
                .padding(horizontal = 26.dp)
                .fillMaxWidth()
                .heightIn(max = maxCardH)
                .verticalScroll(rememberScrollState())
                .graphicsLayer {
                    val s = 0.92f + 0.08f * progress
                    scaleX = s
                    scaleY = s
                    alpha = progress
                }
                .drawBackdrop(
                    backdrop = backdrop,
                    shape = { RoundedCornerShape(28.dp) },
                    effects = {
                        vibrancy()
                        lens(16f.dp.toPx(), 26f.dp.toPx())
                    },
                    highlight = { Highlight.Default },
                    shadow = { Shadow(radius = 32f.dp) },
                    innerShadow = { InnerShadow(radius = 16f.dp) },
                    onDrawSurface = {
                        // 面板只留一层很淡的底：玻璃感交给里面的按钮，别整块做成实心卡
                        if (!effectsSupported) {
                            drawRect(p.fallback.copy(alpha = 0.55f))
                        } else {
                            drawRect(p.film.copy(alpha = p.film.alpha * 0.30f))
                        }
                    }
                )
                .pointerInput(Unit) { detectTapGestures { } }
                .padding(20.dp),
            content = content
        )
    }
}
/* ---------------------------------- 可拖玻璃滑块 ---------------------------------- */

/**
 * 上游 LiquidSlider 只能捏住那 40x24dp 的小圆点拖，手指稍微偏一点就没反应。
 * 这里是同一套玻璃效果，但整条 44dp 高的轨道都能按、能拖，落点即取值。
 */
@Composable
internal fun GlassSlider(
    value: Float,
    range: ClosedFloatingPointRange<Float>,
    backdrop: Backdrop,
    onValueChange: (Float) -> Unit,
    onValueChangeFinished: () -> Unit = {}
) {
    val p = LocalPalette.current
    val span = (range.endInclusive - range.start).takeIf { it > 0f } ?: 1f
    val fraction = ((value - range.start) / span).coerceIn(0f, 1f)
    val track = if (p.isLight) Color(0x33101623) else Color(0x40FFFFFF)
    val active = if (p.isLight) Color(0xFF0A84FF) else Color(0xFF4C9AFF)
    var pressed by remember { mutableStateOf(false) }
    val press by animateFloatAsState(
        targetValue = if (pressed) 1f else 0f,
        animationSpec = androidx.compose.animation.core.spring(
            dampingRatio = 0.55f,
            stiffness = Spring.StiffnessMediumLow
        ),
        label = "glassSliderPress"
    )

    BoxWithConstraints(
        Modifier
            .fillMaxWidth()
            .height(44.dp)
    ) {
        val widthPx = constraints.maxWidth.toFloat()

        // 把轨道单独录成一层，滑块要折射的正是这层：液体玻璃的tr("放大")感全从这里来
        val trackBackdrop = rememberLayerBackdrop()
        Box(Modifier.layerBackdrop(trackBackdrop)) {
            Box(
                Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(RoundedCornerShape(3.dp))
                    .background(track)
            )
            Box(
                Modifier
                    .fillMaxWidth(fraction)
                    .height(6.dp)
                    .clip(RoundedCornerShape(3.dp))
                    .background(active)
            )
        }

        // 滑块本体：玻璃胶囊 + 白膜，跟着取值走
        Box(
            Modifier
                .align(Alignment.CenterStart)
                .offset { IntOffset((widthPx * fraction - 20.dp.toPx()).toInt(), 0) }
                .size(40.dp, 24.dp)
                .drawBackdrop(
                    backdrop = rememberCombinedBackdrop(
                        backdrop,
                        // 第二层：轨道本身，按下去时纵向展开，像液体被压开
                        rememberBackdrop(trackBackdrop) { drawBackdrop ->
                            val sx = lerp(2f / 3f, 1f, press)
                            val sy = lerp(0f, 1f, press)
                            scale(sx, sy) { drawBackdrop() }
                        }
                    ),
                    shape = { Capsule() },
                    effects = {
                        vibrancy()
                        glassBlur((5f - 3.5f * press).dp.toPx())
                        lens(
                            12f.dp.toPx(),
                            18f.dp.toPx(),
                            chromaticAberration = true
                        )
                    },
                    highlight = { Highlight.Default },
                    innerShadow = {
                        InnerShadow(radius = 5f.dp * press, alpha = 0.65f * press)
                    },
                    shadow = {
                        Shadow(radius = 7f.dp, color = Color.Black.copy(alpha = 0.22f))
                    },
                    layerBlock = {
                        // 按住时横向涨、纵向压回去，松手弹回，就是那口tr("液体")的感觉
                        scaleX = 1f + 0.16f * press
                        scaleY = 1f - 0.06f * press
                    },
                    onDrawSurface = {
                        drawRect(Color.White.copy(alpha = 0.44f - 0.26f * press))
                    }
                )
        )

        Box(
            Modifier
                .matchParentSize()
                .pointerInput(span, widthPx) {
                    awaitEachGesture {
                        val down = awaitFirstDown(requireUnconsumed = false)
                        pressed = true
                        fun emit(x: Float) {
                            val raw = range.start + (x / widthPx).coerceIn(0f, 1f) * span
                            onValueChange(raw.coerceIn(range))
                        }
                        emit(down.position.x)
                        down.consume()
                        var id = down.id
                        while (true) {
                            val event = awaitPointerEvent()
                            val change = event.changes.firstOrNull { it.id == id } ?: break
                            if (!change.pressed) break
                            emit(change.position.x)
                            change.consume()
                            id = change.id
                        }
                        pressed = false
                        onValueChangeFinished()
                    }
                }
        )
    }
}

/* -------------------------------- 电视遥控器 -------------------------------- */

/**
 * 是否在电视端（遥控器操作）。由 MainActivity 用 Data.kt 的 isTelevision 提供。
 */
internal val LocalTv = compositionLocalOf { false }

/**
 * 应用是否在前台（RESUMED）。所有 withFrameNanos 的逐帧循环都要看它：
 * 退到后台还继续跑，玻璃每一帧都要重录整屏，白占内存和电。
 */
internal val LocalResumed = compositionLocalOf { true }

/**
 * 焦点框：只有拿到遥控器焦点时才画一圈蓝框。非电视端直接返回原 Modifier，零开销。
 * 用在自绘的点击区域上（这些区域是 pointerInput，遥控器本来选不中）。
 */
@Composable
internal fun Modifier.tvRing(cornerDp: Float = 18f): Modifier {
    if (!LocalTv.current) return this
    var focused by remember { mutableStateOf(false) }
    return this
        .onFocusChanged { focused = it.hasFocus }
        .drawBehind {
            if (!focused) return@drawBehind
            val w = 2.dp.toPx()
            drawRoundRect(
                color = Color(0xFF4C9AFF),
                topLeft = androidx.compose.ui.geometry.Offset(w / 2f, w / 2f),
                size = androidx.compose.ui.geometry.Size(size.width - w, size.height - w),
                cornerRadius = androidx.compose.ui.geometry.CornerRadius(cornerDp.dp.toPx()),
                style = androidx.compose.ui.graphics.drawscope.Stroke(w)
            )
        }
}

/**
 * 把一个纯手势区域变成遥控器可选中、按确定键能触发。
 * onMenu 给菜单键（原来是长按），没有就传 null。
 */
@Composable
internal fun Modifier.tvKeys(
    onCenter: () -> Unit,
    onMenu: (() -> Unit)? = null,
    cornerDp: Float = 18f
): Modifier {
    if (!LocalTv.current) return this
    return this
        .focusable()
        .onKeyEvent { event ->
            if (event.type != KeyEventType.KeyUp) return@onKeyEvent false
            when (event.key) {
                Key.DirectionCenter, Key.Enter -> {
                    onCenter()
                    true
                }
                Key.Menu -> {
                    if (onMenu != null) {
                        onMenu()
                        true
                    } else {
                        false
                    }
                }
                else -> false
            }
        }
        .tvRing(cornerDp)
}

/**
 * 滑块用：选中后左右键调值，确定键不动（滑块本来也没有"点击"语义）。
 */
@Composable
internal fun Modifier.tvSeek(
    onLeft: () -> Unit,
    onRight: () -> Unit,
    cornerDp: Float = 22f
): Modifier {
    if (!LocalTv.current) return this
    return this
        .focusable()
        .onKeyEvent { event ->
            if (event.type != KeyEventType.KeyUp) return@onKeyEvent false
            when (event.key) {
                Key.DirectionLeft -> {
                    onLeft()
                    true
                }
                Key.DirectionRight -> {
                    onRight()
                    true
                }
                else -> false
            }
        }
        .tvRing(cornerDp)
}
