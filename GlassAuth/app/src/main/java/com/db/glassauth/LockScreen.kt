package com.db.glassauth

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kyant.backdrop.Backdrop
import com.kyant.backdrop.catalog.components.LiquidButton
import com.kyant.backdrop.drawBackdrop
import com.kyant.backdrop.effects.blur as glassBlur
import com.kyant.backdrop.effects.lens
import com.kyant.backdrop.effects.vibrancy
import com.kyant.backdrop.highlight.Highlight
import com.kyant.backdrop.shadow.Shadow


/** 挡住底下所有点击：只要这层在，页面、底栏、卡片一个都点不动 */
private fun Modifier.blockInput(): Modifier = this.pointerInput(Unit) {
    awaitPointerEventScope {
        while (true) {
            val event = awaitPointerEvent(PointerEventPass.Initial)
            event.changes.forEach { it.consume() }
        }
    }
}

/** 启动锁：整屏压暗 + 一张玻璃卡，验证走系统弹窗 */
@Composable
internal fun LockGate(
    backdrop: Backdrop,
    error: String?,
    authAvailable: Boolean,
    onVerify: () -> Unit,
    onSkip: () -> Unit,
    onQuit: () -> Unit
) {
    val p = LocalPalette.current
    Box(
        Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        // 只挡别人，不挡自己：这一层和卡片是兄弟，卡片画在它上面
        Box(
            Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.55f))
                .blockInput()
        )
        Column(
            Modifier
                .padding(horizontal = 28.dp)
                .fillMaxWidth()
                .drawBackdrop(
                    backdrop = backdrop,
                    shape = { RoundedCornerShape(30.dp) },
                    effects = {
                        vibrancy()
                        glassBlur(18f.dp.toPx())
                        lens(16f.dp.toPx(), 26f.dp.toPx())
                    },
                    highlight = { Highlight.Default },
                    shadow = { Shadow(radius = 30.dp) },
                    onDrawSurface = {
                        drawRect(
                            if (p.isLight) Color.White.copy(alpha = 0.42f)
                            else Color.Black.copy(alpha = 0.38f)
                        )
                    }
                )
                .padding(horizontal = 22.dp, vertical = 26.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = rememberVectorPainter(TabIcons.Lock),
                contentDescription = null,
                colorFilter = ColorFilter.tint(p.title),
                modifier = Modifier.size(38.dp)
            )

            Spacer(Modifier.height(16.dp))
            BasicText(
                S("s094"),
                style = TextStyle(
                    color = p.title,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.SemiBold,
                    textAlign = TextAlign.Center
                )
            )
            Spacer(Modifier.height(8.dp))
            BasicText(
                if (authAvailable) S("s095")
                else S("s096"),
                style = TextStyle(
                    color = p.label,
                    fontSize = 13.sp,
                    lineHeight = 19.sp,
                    textAlign = TextAlign.Center
                )
            )

            if (!error.isNullOrBlank()) {
                Spacer(Modifier.height(10.dp))
                BasicText(
                    error,
                    style = TextStyle(
                        color = Color(0xFFE0A030),
                        fontSize = 12.sp,
                        lineHeight = 17.sp,
                        textAlign = TextAlign.Center
                    )
                )
            }

            Spacer(Modifier.height(20.dp))

            if (authAvailable) {
                LiquidButton(
                    onClick = onVerify,
                    backdrop = backdrop,
                    tint = Color(0xFF0A84FF),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    BasicText(S("s044"), style = TextStyle(color = Color.White, fontSize = 15.sp))
                }
            } else {
                LiquidButton(
                    onClick = onSkip,
                    backdrop = backdrop,
                    tint = Color(0xFF0A84FF),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    BasicText(S("s097"), style = TextStyle(color = Color.White, fontSize = 15.sp))
                }
            }

            Spacer(Modifier.height(8.dp))
            LiquidButton(
                onClick = onQuit,
                backdrop = backdrop,
                modifier = Modifier.fillMaxWidth()
            ) {
                BasicText(S("s098"), style = TextStyle(color = p.body, fontSize = 15.sp))
            }
        }
    }
}
