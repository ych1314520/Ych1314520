package dev.ych.glass

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.isSpecified
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.kyant.backdrop.Backdrop
import com.kyant.backdrop.drawBackdrop
import com.kyant.backdrop.effects.blur
import com.kyant.backdrop.effects.lens
import com.kyant.backdrop.effects.vibrancy
import com.kyant.shapes.RoundedRectangle

/**
 * 液态玻璃卡片。
 *
 * 折射/模糊全部交给 backdrop 库的 AGSL Shader：lens() 干边缘折射，blur() 干背后的模糊，
 * vibrancy() 提饱和度，所以卡片里透出来的是真实壁纸，不是画上去的假渐变。
 *
 * 上游库里没有现成的"卡片"组件（只有按钮/开关/滑块/底部标签栏），这个文件是按同一套 API 拼出来的。
 *
 * @param backdrop 必须和背景同一个 LayerBackdrop，见 GlassGalleryScreen 里的用法
 * @param cornerRadius 圆角，建议 24~32dp
 * @param tint 可选染色（会以 Hue 混合模式叠一层，跟着主题变）
 * @param surfaceColor 可选实色覆盖层，需要完全不透明时用
 */
@Composable
fun LiquidGlassCard(
    backdrop: Backdrop,
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 28.dp,
    tint: Color = Color.Unspecified,
    surfaceColor: Color = Color.Unspecified,
    contentPadding: Dp = 18.dp,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier
            .drawBackdrop(
                backdrop = backdrop,
                shape = { RoundedRectangle(cornerRadius) },
                effects = {
                    vibrancy()
                    blur(2f.dp.toPx())
                    lens(16f.dp.toPx(), 32f.dp.toPx())
                },
                onDrawSurface = {
                    if (tint.isSpecified) {
                        drawRect(tint, blendMode = BlendMode.Hue)
                        drawRect(tint.copy(alpha = 0.75f))
                    }
                    if (surfaceColor.isSpecified) {
                        drawRect(surfaceColor)
                    }
                }
            )
            .padding(contentPadding),
        content = content
    )
}
