package com.db.glassauth

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import kotlinx.coroutines.launch
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kyant.backdrop.Backdrop
import com.kyant.backdrop.catalog.components.LiquidButton

/**
 * 改刷新间隔的独立页面：不再挤在弹窗那个小数字框里，
 * 整页给大数字、加减按钮和预设，输入框只是备选。
 */
@Composable
internal fun PeriodEditPage(
    backdrop: Backdrop,
    account: Account?,
    onDismiss: () -> Unit,
    onSave: (period: Int, type: String, digits: Int) -> Unit
) {
    val p = LocalPalette.current
    var shown by remember { mutableStateOf<Account?>(null) }
    if (account != null) shown = account
    var text by remember(shown?.id, account?.id) {
        mutableStateOf((account?.period ?: shown?.period ?: 30).toString())
    }
    var type by remember(shown?.id, account?.id) {
        mutableStateOf(account?.type ?: shown?.type ?: TYPE_TOTP)
    }
    // 只有 CHARS 能选 8 / 16 位；其他类型沿用原来的 6 / 8 位数字
    var charsDigits by remember(shown?.id, account?.id) {
        mutableStateOf(
            (account?.digits ?: shown?.digits ?: 8).let { if (it == 16) 16 else 8 }
        )
    }
    val parsed = text.toLongOrNull()?.coerceIn(1L, MAX_PERIOD)?.toInt() ?: 30
    // 键盘顶起来时：视口缩到键盘上方，并且把输入框滚到可见位置
    val scroll = androidx.compose.foundation.rememberScrollState()
    val scope = androidx.compose.runtime.rememberCoroutineScope()

    AnimatedVisibility(
        visible = account != null,
        enter = fadeIn(tween(180)) + slideInVertically(tween(220)) { it / 12 },
        exit = fadeOut(tween(140)) + slideOutVertically(tween(180)) { it / 12 }
    ) {
        Box(Modifier.fillMaxSize()) {
            val current = shown
            PageColumn(
                bottomPadding = 40,
                modifier = Modifier.imePadding(),
                scrollState = scroll
            ) {
                // 顶部：返回 + 标题
                Row(
                    Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    LiquidButton(
                        onClick = onDismiss,
                        backdrop = backdrop,
                        height = 38.dp,
                        contentPaddingHorizontal = 14.dp
                    ) {
                        BasicText("‹ 返回", style = TextStyleCompat.body(p))
                    }
                    Spacer(Modifier.width(12.dp))
                    BasicText(
                        S("s052"),
                        style = titleStyle()
                    )
                }

                // 账户类型：原来菜单里那 5 个胶囊，搬到这里
                BasicText(S("s202"), style = androidx.compose.ui.text.TextStyle(color = p.label, fontSize = 12.sp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    ALL_TYPES.take(3).forEach { t ->
                        GlassChip(
                            text = t.uppercase(),
                            selected = type == t,
                            backdrop = backdrop,
                            modifier = Modifier.weight(1f)
                        ) { type = t }
                    }
                }
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    ALL_TYPES.drop(3).forEach { t ->
                        GlassChip(
                            text = t.uppercase(),
                            selected = type == t,
                            backdrop = backdrop,
                            modifier = Modifier.weight(1f)
                        ) { type = t }
                    }
                    Spacer(Modifier.weight(1f))
                }

                // CHARS 专属：出 8 位还是 16 位
                if (type == TYPE_CHARS) {
                    Spacer(Modifier.height(2.dp))
                    BasicText(
                        S("s266"),
                        style = androidx.compose.ui.text.TextStyle(color = p.label, fontSize = 12.sp)
                    )
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        GlassChip(
                            text = S("s226"),
                            selected = charsDigits == 8,
                            backdrop = backdrop,
                            modifier = Modifier.weight(1f)
                        ) { charsDigits = 8 }
                        GlassChip(
                            text = "16 位",
                            selected = charsDigits == 16,
                            backdrop = backdrop,
                            modifier = Modifier.weight(1f)
                        ) { charsDigits = 16 }
                    }
                    BasicText(S("s267"), style = captionStyle())
                }

                // 大数字：整页的主角
                GlassCard(backdrop) {
                    BasicText(
                        "${parsed}",
                        modifier = Modifier.fillMaxWidth(),
                        style = androidx.compose.ui.text.TextStyle(
                            color = p.title,
                            fontSize = 72.sp,
                            fontWeight = FontWeight.SemiBold,
                            textAlign = TextAlign.Center,
                            letterSpacing = (-2).sp
                        )
                    )
                    BasicText(
                        S("s054"),
                        modifier = Modifier.fillMaxWidth(),
                        style = captionStyle().copy(textAlign = TextAlign.Center)
                    )
                    Spacer(Modifier.height(14.dp))
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        StepButton("−1", backdrop, Modifier.weight(1f)) {
                            text = ((parsed - 1).coerceAtLeast(1)).toString()
                        }
                        StepButton("+1", backdrop, Modifier.weight(1f)) {
                            text = ((parsed + 1).coerceAtMost(MAX_PERIOD.toInt())).toString()
                        }
                    }
                    Spacer(Modifier.height(8.dp))
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        StepButton("−5", backdrop, Modifier.weight(1f)) {
                            text = ((parsed - 5).coerceAtLeast(1)).toString()
                        }
                        StepButton("+5", backdrop, Modifier.weight(1f)) {
                            text = ((parsed + 5).coerceAtMost(MAX_PERIOD.toInt())).toString()
                        }
                    }
                }

                // 预设
                BasicText(
                    S("s053").format(current?.period ?: 30, MAX_PERIOD),
                    style = captionStyle()
                )
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf(30, 60, 120, 300).forEach { preset ->
                        GlassChip(
                            text = "${preset}s",
                            selected = parsed == preset,
                            backdrop = backdrop,
                            modifier = Modifier.weight(1f)
                        ) { text = preset.toString() }
                    }
                }

                // 手输：想填精确值就用这个
                GlassField(
                    label = S("s054"),
                    value = text,
                    onValueChange = { input ->
                        val digits = input.filter { it.isDigit() }
                        if (digits.isEmpty()) {
                            text = ""
                        } else {
                            val v = digits.toLongOrNull()
                            if (v != null && v <= MAX_PERIOD) text = digits
                        }
                    },
                    placeholder = "30",
                    backdrop = backdrop,
                    monospace = true,
                    numberOnly = true,
                    onFocusChange = { focused ->
                        if (focused) {
                            scope.launch {
                                // 等键盘高度落定再滚，不然算出来的 maxValue 还是旧的
                                kotlinx.coroutines.delay(260)
                                scroll.animateScrollTo(scroll.maxValue)
                            }
                        }
                    }
                )

                Spacer(Modifier.height(4.dp))
                LiquidButton(
                    onClick = { onSave(parsed, type, if (type == TYPE_CHARS) charsDigits else 0) },
                    backdrop = backdrop,
                    tint = Color(0xFF0A84FF),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    BasicText(
                        S("s055").format(parsed),
                        style = TextStyleCompat.body(p).copy(color = Color.White, fontSize = 15.sp)
                    )
                }
                LiquidButton(
                    onClick = onDismiss,
                    backdrop = backdrop,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    BasicText(S("s030"), style = TextStyleCompat.body(p).copy(fontSize = 15.sp))
                }
            }
        }
    }
}

@Composable
private fun StepButton(
    label: String,
    backdrop: Backdrop,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val p = LocalPalette.current
    LiquidButton(
        onClick = onClick,
        backdrop = backdrop,
        modifier = modifier,
        height = 46.dp
    ) {
        BasicText(
            label,
            style = androidx.compose.ui.text.TextStyle(
                color = p.body,
                fontSize = 17.sp,
                fontWeight = FontWeight.Medium
            )
        )
    }
}

/** 小工具：统一正文样式，省得每处都写一遍 */
private object TextStyleCompat {
    fun body(p: Palette) = androidx.compose.ui.text.TextStyle(color = p.body, fontSize = 14.sp)
}
