package dev.ych.glass

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kyant.backdrop.backdrops.layerBackdrop
import com.kyant.backdrop.backdrops.rememberLayerBackdrop

private val ink = Color(0xFF10131A)
private val ink2 = Color(0xFF4B5464)

/**
 * 一屏把液态玻璃的开关/滑块/按钮/卡片/搜索框/底部标签栏全摆出来，
 * 每个控件都是真折射，背后是彩色壁纸（换成自己的 Image 也一样，只要打在 layerBackdrop 里）。
 *
 * 用法：setContent { GlassGalleryScreen() }
 */
@Composable
fun GlassGalleryScreen(modifier: Modifier = Modifier) {
    val backdrop = rememberLayerBackdrop()

    var switchOn by remember { mutableStateOf(true) }
    var sliderValue by remember { mutableFloatStateOf(0.42f) }
    var tabIndex by remember { mutableIntStateOf(0) }
    var query by remember { mutableStateOf("") }

    Box(modifier.fillMaxSize()) {
        // 背景层：既画壁纸，又记录进 backdrop，供上面所有玻璃控件取样
        Box(
            Modifier
                .fillMaxSize()
                .layerBackdrop(backdrop)
                .background(
                    Brush.linearGradient(
                        colors = listOf(
                            Color(0xFFFF9AD5), Color(0xFF7FB8FF),
                            Color(0xFF8EF2C8), Color(0xFFFFD479), Color(0xFFB89BFF)
                        ),
                        start = Offset.Zero,
                        end = Offset(1100f, 1900f)
                    )
                )
        ) {
            Box(
                Modifier
                    .size(260.dp)
                    .align(Alignment.TopEnd)
                    .background(
                        Brush.radialGradient(
                            listOf(Color(0xFFFFFFFF), Color(0x00FFFFFF))
                        )
                    )
            )
        }

        Column(
            Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            BasicText(
                text = "液态玻璃",
                style = TextStyle(color = ink, fontSize = 30.sp, fontWeight = FontWeight.Bold)
            )

            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                BasicText("开关", style = TextStyle(color = ink2, fontSize = 15.sp))
                LiquidToggle(
                    selected = { switchOn },
                    onSelect = { switchOn = it },
                    backdrop = backdrop
                )
            }

            BasicText("滑块", style = TextStyle(color = ink2, fontSize = 15.sp))
            LiquidSlider(
                value = { sliderValue },
                onValueChange = { sliderValue = it },
                valueRange = 0f..1f,
                visibilityThreshold = 0.01f,
                backdrop = backdrop
            )

            LiquidButton(
                onClick = { },
                backdrop = backdrop
            ) {
                BasicText("液态玻璃按钮", style = TextStyle(color = ink, fontSize = 15.sp))
            }

            LiquidGlassSearchField(
                backdrop = backdrop,
                value = query,
                onValueChange = { query = it },
                leading = { BasicText("⌕", style = TextStyle(color = ink2, fontSize = 16.sp)) }
            )

            LiquidGlassCard(backdrop = backdrop) {
                BasicText(
                    "玻璃卡片",
                    style = TextStyle(color = ink, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
                )
                BasicText(
                    "文字压在折射层上，边缘高光是 1px 白色内描边。",
                    style = TextStyle(color = ink2, fontSize = 13.sp)
                )
            }

            Box(Modifier.weight(1f))

            LiquidBottomTabs(
                selectedTabIndex = { tabIndex },
                onTabSelected = { tabIndex = it },
                backdrop = backdrop,
                tabsCount = 3
            ) {
                listOf("首页", "发现", "我的").forEach { label ->
                    BasicText(label, style = TextStyle(color = ink, fontSize = 12.sp))
                }
            }
        }
    }
}
