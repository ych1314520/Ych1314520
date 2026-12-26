package com.db.glassauth

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeOut
import androidx.compose.animation.fadeIn
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.expandVertically
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.drop
import kotlinx.coroutines.launch
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kyant.backdrop.catalog.components.LiquidSlider
import kotlin.math.roundToInt
import com.kyant.backdrop.Backdrop
import com.kyant.backdrop.catalog.components.LiquidButton
import com.kyant.backdrop.catalog.components.LiquidToggle

@Composable
internal fun SettingsPage(
    backdrop: Backdrop,
    bgId: Int,
    customBg: String?,
    hideCodes: Boolean,
    blockShots: Boolean,
    unlockOnLaunch: Boolean,
    secureActive: Boolean,
    spaced: Boolean,
    groupSize: Int,
    lang: Lang,
    glassBlur: () -> Float,
    glassCorner: () -> Int,
    glassOpacity: () -> Float,
    accountCount: Int,
    onBackground: (Int) -> Unit,
    onCustomBg: (String) -> Unit,
    onHideCodes: (Boolean) -> Unit,
    onBlockShots: (Boolean) -> Unit,
    onUnlockOnLaunch: (Boolean) -> Unit,
    onSpaced: (Boolean) -> Unit,
    onGroupSize: (Int) -> Unit,
    onLanguage: (Lang) -> Unit,
    onGlassBlur: (Float) -> Unit,
    onGlassCorner: (Int) -> Unit,
    onGlassOpacity: (Float) -> Unit,
    onGlassCommit: () -> Unit,
    onAdd: () -> Unit
) {
    var langOpen by remember { mutableStateOf(false) }

    PageColumn {
        BasicText(S("s101"), style = titleStyle())
        BasicText(S("s113"), style = subtitleStyle())

        SectionLabel(S("s114"))
        GlassCard(backdrop) {
            ToggleRow(
                title = S("s115"),
                desc = S("s116"),
                checked = unlockOnLaunch,
                backdrop = backdrop,
                onChange = onUnlockOnLaunch
            )
            Divider()
            ToggleRow(
                title = S("s117"),
                desc = S("s118"),
                checked = hideCodes,
                backdrop = backdrop,
                onChange = onHideCodes
            )
            Divider()
            ToggleRow(
                title = S("s119"),
                desc = S("s120"),
                checked = blockShots,
                backdrop = backdrop,
                onChange = onBlockShots
            )
            Spacer(Modifier.height(8.dp))
            // 直接读系统窗口上的真实标记：开关有没有生效，这里说了算
            val consistent = blockShots == secureActive
            BasicText(
                when {
                    blockShots && secureActive -> S("s121")
                    blockShots && !secureActive -> S("s122")
                    !blockShots && secureActive -> S("s123")
                    else -> S("s124")
                },
                style = TextStyle(
                    color = if (consistent) LocalPalette.current.label else Color(0xFFE0A030),
                    fontSize = 12.sp,
                    lineHeight = 17.sp
                )
            )
            Spacer(Modifier.height(10.dp))
            BasicText(
                S("s125") +
                    S("s126"),
                style = captionStyle()
            )
        }

        SectionLabel(S("s127"))
        BackgroundPicker(
            backdrop = backdrop,
            current = bgId,
            customBg = customBg,
            onPick = onBackground,
            onCustomBg = onCustomBg
        )

        SectionLabel(S("s128"))
        GlassCard(backdrop) {
            Row(
                Modifier
                    .fillMaxWidth()
                    .pointerInput(lang) { detectTapGestures { langOpen = true } }
                    .tvKeys(onCenter = { langOpen = true }, cornerDp = 14f),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(Modifier.weight(1f)) {
                    BasicText(
                        S("s129"),
                        style = TextStyle(color = LocalPalette.current.body, fontSize = 15.sp)
                    )
                    Spacer(Modifier.height(3.dp))
                    BasicText(S("s130"), style = captionStyle())
                }
                BasicText(
                    lang.label,
                    style = TextStyle(
                        color = if (LocalPalette.current.isLight) Color(0xFF0A84FF) else Color(0xFF4C9AFF),
                        fontSize = 14.sp
                    )
                )
            }
        }

        SectionLabel(S("s131"))
        GlassCard(backdrop) {
            SliderRow(
                title = S("s132"),
                desc = S("s133"),
                value = glassBlur,
                range = 0f..40f,
                format = { "${it.roundToInt()} dp" },
                backdrop = backdrop,
                onChange = onGlassBlur,
                onCommit = onGlassCommit
            )

            Divider()
            SliderRow(
                title = S("s134"),
                desc = S("s135"),
                value = { glassCorner().toFloat() },
                range = 8f..40f,
                format = { "${it.roundToInt()} dp" },
                backdrop = backdrop,
                onChange = { onGlassCorner(it.roundToInt()) },
                onCommit = onGlassCommit
            )
            Divider()
            SliderRow(
                title = S("s136"),
                desc = S("s137"),
                value = glassOpacity,
                range = 0.2f..1.6f,
                format = { "%.2f×".format(it) },
                backdrop = backdrop,
                onChange = onGlassOpacity,
                onCommit = onGlassCommit
            )
        }

        SectionLabel(S("s138"))
        GlassCard(backdrop) {
            ToggleRow(
                title = S("s139"),
                desc = S("s140"),
                checked = spaced,
                backdrop = backdrop,
                onChange = onSpaced
            )
            if (spaced) {
                Divider()
                Spacer(Modifier.height(12.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf(2, 3, 4).forEach { n ->
                        GroupChip(
                            text = S("s227").format(n),
                            selected = groupSize == n,
                            backdrop = backdrop,
                            modifier = Modifier.weight(1f)
                        ) { onGroupSize(n) }
                    }
                }
                Spacer(Modifier.height(6.dp))
                BasicText(S("s228"), style = captionStyle())
            }
        }

        SectionLabel(S("s141"))
        GlassCard(backdrop) {
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    BasicText(
                        S("s142"),
                        style = TextStyle(color = LocalPalette.current.body, fontSize = 15.sp)
                    )
                    Spacer(Modifier.height(3.dp))
                    BasicText(S("s143").format(accountCount), style = captionStyle())
                }
            }
            Spacer(Modifier.height(14.dp))
            LiquidButton(
                onClick = onAdd,
                backdrop = backdrop,
                tint = Color(0xFF0A84FF),
                modifier = Modifier.fillMaxWidth()
            ) {
                BasicText(S("s014"), style = TextStyle(color = Color.White, fontSize = 15.sp))
            }
        }
    }

    // 和其他页面一样挂在页面最外层，不塞进卡片/滚动列里
    LangDialog(
        backdrop = backdrop,
        visible = langOpen,
        current = lang,
        onDismiss = { langOpen = false },
        onPick = {
            langOpen = false
            onLanguage(it)
        }
    )
}

@Composable
private fun groupTagStyle() = TextStyle(
    color = LocalPalette.current.label,
    fontSize = 11.sp
)

@Composable
private fun SectionLabel(text: String) {
    BasicText(
        text,
        Modifier.padding(start = 4.dp),
        style = TextStyle(
            color = LocalPalette.current.label,
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium
        )
    )
}

@Composable
private fun Divider() {
    Spacer(
        Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp)
            .height(1.dp)
            .background(
                if (LocalPalette.current.isLight) Color(0x14101623) else Color(0x14FFFFFF)
            )
    )
}

/** 分组位数选择：2 / 3 / 4 位一组 */
@Composable
private fun GroupChip(
    text: String,
    selected: Boolean,
    backdrop: Backdrop,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    GlassChip(text = text, selected = selected, backdrop = backdrop, modifier = modifier, onClick = onClick)
}

@Composable
private fun ToggleRow(
    title: String,
    desc: String,
    checked: Boolean,
    backdrop: Backdrop,
    onChange: (Boolean) -> Unit
) {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Column(Modifier.weight(1f)) {
            BasicText(
                title,
                style = TextStyle(color = LocalPalette.current.body, fontSize = 15.sp)
            )
            Spacer(Modifier.height(3.dp))
            BasicText(desc, style = captionStyle())
        }
        Spacer(Modifier.width(12.dp))
        // 电视端：LiquidToggle 本身只吃触摸，外面包一层让遥控器选中、确定键切换
        Box(
            Modifier
                .tvKeys(onCenter = { onChange(!checked) }, cornerDp = 24f)
                .padding(2.dp)
        ) {
            LiquidToggle(selected = { checked }, onSelect = onChange, backdrop = backdrop)
        }
    }
}

/* ---------------------------------- 关于 ---------------------------------- */

@Composable
internal fun AboutPage(backdrop: Backdrop) {
    PageColumn {
        BasicText(S("s102"), style = titleStyle())
        BasicText(
            S("s144").format(BuildConfig.VERSION_NAME, BuildConfig.VERSION_CODE),
            style = subtitleStyle()
        )

        GlassCard(backdrop) {
            BasicText(
                S("s145"),
                style = TextStyle(
                    color = LocalPalette.current.body,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium
                )
            )
            Spacer(Modifier.height(6.dp))
            BasicText(
                S("s146") +
                    S("s147"),
                style = captionStyle()
            )
        }

        GlassCard(backdrop) {
            BasicText(
                S("s148"),
                style = TextStyle(
                    color = LocalPalette.current.body,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium
                )
            )
            Spacer(Modifier.height(6.dp))
            BasicText(
                S("s149") +
                    S("s150"),
                style = captionStyle()
            )
        }

        GlassCard(backdrop) {
            BasicText(
                S("s151"),
                style = TextStyle(
                    color = LocalPalette.current.body,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium
                )
            )
            Spacer(Modifier.height(6.dp))
            BasicText(
                S("s152") +
                    S("s153") +
                    S("s154"),
                style = captionStyle()
            )
        }

        GlassCard(backdrop) {
            BasicText(
                S("s155"),
                style = TextStyle(
                    color = LocalPalette.current.body,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium
                )
            )
            Spacer(Modifier.height(6.dp))
            BasicText(S("s156"), style = captionStyle())
            Spacer(Modifier.height(12.dp))
            val ctx = LocalContext.current
            BasicText(S("s157"), style = groupTagStyle())
            Spacer(Modifier.height(7.dp))
            qqGroups.forEach { group ->
                LiquidButton(
                    onClick = { openQqGroup(ctx, group) },
                    backdrop = backdrop,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        BasicText(
                            S(group.label),
                            Modifier.weight(1f),
                            style = TextStyle(
                                color = LocalPalette.current.body,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Medium
                            )
                        )
                        BasicText(
                            group.code,
                            style = TextStyle(
                                color = LocalPalette.current.label,
                                fontSize = 13.sp
                            )
                        )
                    }
                }
                Spacer(Modifier.height(8.dp))
            }
            LiquidButton(
                onClick = { openTencentChannel(ctx) },
                backdrop = backdrop,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    BasicText(
                        S("s158"),
                        Modifier.weight(1f),
                        style = TextStyle(
                            color = LocalPalette.current.body,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Medium
                        )
                    )
                    BasicText(
                        S("s159"),
                        style = TextStyle(
                            color = LocalPalette.current.label,
                            fontSize = 13.sp
                        )
                    )
                }
            }
            Spacer(Modifier.height(8.dp))
            dingGroups.forEach { group ->
                LiquidButton(
                    onClick = { openDingTalk(ctx, group.url) },
                    backdrop = backdrop,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        BasicText(
                            S(group.label),
                            Modifier.weight(1f),
                            style = TextStyle(
                                color = LocalPalette.current.body,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Medium
                            )
                        )
                        BasicText(
                            S("s160"),
                            style = TextStyle(
                                color = LocalPalette.current.label,
                                fontSize = 13.sp
                            )
                        )
                    }
                }
                Spacer(Modifier.height(8.dp))
            }
            BasicText(S("s161"), style = groupTagStyle())
            Spacer(Modifier.height(7.dp))
            LiquidButton(
                onClick = { openFacebook(ctx) },
                backdrop = backdrop,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    BasicText(
                        S("s162"),
                        Modifier.weight(1f),
                        style = TextStyle(
                            color = LocalPalette.current.body,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Medium
                        )
                    )
                    BasicText(
                        S("s160"),
                        style = TextStyle(
                            color = LocalPalette.current.label,
                            fontSize = 13.sp
                        )
                    )
                }
            }
        }
    }
}

private data class QqGroup(val label: String, val code: String, val shareUrl: String)

private val qqGroups = listOf(
    QqGroup(
        "s194",
        "1063807305",
        "https://qun.qq.com/universal-share/share?ac=1&authKey=%2FGieH0XmUzbqGYwB3PENZ%2BY1tApX%2FjeW6TrGScGwq4X6VTqkaMMCIsDPhnKw0YxQ&busi_data=eyJncm91cENvZGUiOiIxMDYzODA3MzA1IiwidG9rZW4iOiJLMEZRTFhoVmQxTWlnWkFGSzBiMWN6Mi9mZi80RDFJNWhEUWlya2Z3dzFBK0JmTlE0NmZaL2hjVTlBckw3eWpiIiwidWluIjoiMzc5NzE5Nzg4NCJ9&data=NXlrMhjVgcLCu5mUxenuqpegcZsH6JlpZUKheu92yjo5o5fYhk8ziWwaUShLpzDfJFFImoiVorE-i_toUdu1SA&svctype=4&tempid=h5_group_info"
    ),
    QqGroup(
        "s195",
        "901252597",
        "https://qun.qq.com/universal-share/share?ac=1&authKey=KuBWXVLdH2RS5nzo47h8kgRt%2FZ0DgbooYHY64ZASkWZ5GQzPSCJv7ip91aGcJezG&busi_data=eyJncm91cENvZGUiOiI5MDEyNTI1OTciLCJ0b2tlbiI6IjZXUHVGWGRXSXZvdG4wSHQ1eE9rTkw1TkY3bjdxYlVkc0NnbGE0Z0NyOUpQWlZNci90NzAwMnlUZWN6czR1WU0iLCJ1aW4iOiIzNzk3MTk3ODg0In0%3D&data=3wqfCh6CJ5S1qtR-OF0jtb0VrbW7j7qfnAlJJxr72D0VYWBHkddyq72hOn0U_bOYeasq0nGleBX2Kfco4tZmBw&svctype=4&tempid=h5_group_info"
    )
)

private fun isQqInstalled(context: Context): Boolean {
    return try {
        context.packageManager.getPackageInfo("com.tencent.mobileqq", 0)
        true
    } catch (t: Throwable) {
        false
    }
}

private fun openQqGroup(context: Context, group: QqGroup) {
    if (isQqInstalled(context)) {
        // QQ 装了就别绕浏览器，直接拉起 QQ 的群卡片
        val deepLink = Uri.parse(
            "mqqapi://card/show_pslcard?src_type=internal&version=1" +
                "&uin=${group.code}&card_type=group&source=qrcode"
        )
        try {
            context.startActivity(Intent(Intent.ACTION_VIEW, deepLink))
            return
        } catch (_: Throwable) {
        }
        // 深链被拦，就至少把 QQ 本体打开，群里搜一下也能进
        try {
            val launch = context.packageManager.getLaunchIntentForPackage("com.tencent.mobileqq")
            if (launch != null) {
                context.startActivity(launch)
                Toast.makeText(context, S("s163").format(group.code), Toast.LENGTH_LONG).show()
                copyGroupCode(context, group.code)
                return
            }
        } catch (_: Throwable) {
        }
    }
    // 没装 QQ：只能走网页，同时把群号塞进剪贴板
    copyGroupCode(context, group.code)
    try {
        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(group.shareUrl)))
        Toast.makeText(context, S("s164").format(group.code), Toast.LENGTH_LONG).show()
    } catch (t: Throwable) {
        Toast.makeText(context, S("s165").format(group.code), Toast.LENGTH_LONG).show()
    }
}

private fun copyGroupCode(context: Context, code: String) {
    val cm = context.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager
    cm?.setPrimaryClip(ClipData.newPlainText(S("s166"), code))
}


/* ---------------------------------- 语言选择 ---------------------------------- */

@Composable
private fun LangDialog(
    backdrop: Backdrop,
    visible: Boolean,
    current: Lang,
    onDismiss: () -> Unit,
    onPick: (Lang) -> Unit
) {
    val p = LocalPalette.current
    GlassDialogFrame(backdrop, visible, onDismiss) {
        BasicText(
            S("s129"),
            style = TextStyle(color = p.title, fontSize = 19.sp, fontWeight = FontWeight.SemiBold)
        )
        Spacer(Modifier.height(4.dp))
        BasicText(S("s167"), style = captionStyle())
        Spacer(Modifier.height(14.dp))
        Lang.entries.forEach { item ->
            val selected = item == current
            Row(
                Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(
                        if (selected) {
                            Color(0xFF0A84FF).copy(alpha = 0.22f)
                        } else {
                            Color.Transparent
                        }
                    )
                    .pointerInput(item) { detectTapGestures { onPick(item) } }
                    .tvKeys(onCenter = { onPick(item) }, cornerDp = 14f)
                    .padding(horizontal = 12.dp, vertical = 11.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                BasicText(
                    item.label,
                    Modifier.weight(1f),
                    style = TextStyle(
                        color = if (selected) p.body else p.label,
                        fontSize = 15.sp
                    )
                )
                if (selected) {
                    BasicText("✓", style = TextStyle(color = Color(0xFF4C9AFF), fontSize = 15.sp))
                }
            }
        }
        Spacer(Modifier.height(8.dp))
        BasicText(S("s130"), style = captionStyle())
    }
}

/* ---------------------------------- 背景选择 ---------------------------------- */

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun BackgroundPicker(
    backdrop: Backdrop,
    current: Int,
    customBg: String?,
    onPick: (Int) -> Unit,
    onCustomBg: (String) -> Unit
) {
    val p = LocalPalette.current
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()
    var loading by remember { mutableStateOf(false) }
    var expanded by remember { mutableStateOf(false) }

    val picker = rememberLauncherForActivityResult(
        androidx.activity.result.contract.ActivityResultContracts.GetContent()
    ) { uri ->
        if (uri != null) {
            loading = true
            scope.launch {
                val path = saveCustomBg(ctx, uri)
                loading = false
                if (path != null) {
                    onCustomBg(path)
                } else {
                    android.widget.Toast
                        .makeText(ctx, S("s168"), android.widget.Toast.LENGTH_SHORT)
                        .show()
                }
            }
        }
    }

    GlassCard(backdrop) {
        BasicText(
            S("s127"),
            style = TextStyle(color = p.body, fontSize = 15.sp)
        )
        Spacer(Modifier.height(4.dp))
        BasicText(S("s169"), style = captionStyle())
        Spacer(Modifier.height(14.dp))
        // 一行正好 4 个：每格用 weight 均分，不让第 4 个被挤到第二行去白占高度
        val rowOf: @Composable (List<BgPreset>, Boolean) -> Unit = { rowItems, addTopGap ->
            Column(Modifier.fillMaxWidth()) {
                if (addTopGap) Spacer(Modifier.height(14.dp))
                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    rowItems.forEach { preset ->
                        PresetDot(
                            preset = preset,
                            selected = preset.id == current,
                            modifier = Modifier.weight(1f),
                            onClick = { onPick(preset.id) }
                        )
                    }
                    repeat(4 - rowItems.size) { Spacer(Modifier.weight(1f)) }
                }
            }
        }
        rowOf(bgPresets.take(4), false)
        // 展开是“长出来”的，不是瞬间蹦出来的：高度自上而下撑开 + 淡入
        AnimatedVisibility(
            visible = expanded,
            enter = expandVertically(
                animationSpec = tween(240, easing = FastOutSlowInEasing),
                expandFrom = Alignment.Top
            ) + fadeIn(tween(180)),
            exit = shrinkVertically(
                animationSpec = tween(180, easing = FastOutSlowInEasing),
                shrinkTowards = Alignment.Top
            ) + fadeOut(tween(120))
        ) {
            Column(Modifier.fillMaxWidth()) {
                bgPresets.drop(4).chunked(4).forEach { rowItems ->
                    rowOf(rowItems, true)
                }
            }
        }

        // 折起来只留一行，开关做成一行小字 + 小箭头，不占一格高度
        if (bgPresets.size > 4) {
            Spacer(Modifier.height(6.dp))
            val arrow by animateFloatAsState(if (expanded) 180f else 0f, label = "chev")
            val chevColor = p.label
            Row(
                Modifier
                    .fillMaxWidth()
                    .height(26.dp)
                    .pointerInput(Unit) {
                        detectTapGestures { expanded = !expanded }
                    }
                    .tvKeys(onCenter = { expanded = !expanded }, cornerDp = 8f),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {
                BasicText(
                    if (expanded) S("s263") else S("s262"),
                    style = TextStyle(color = p.label, fontSize = 12.sp)
                )
                Spacer(Modifier.width(5.dp))
                Canvas(
                    Modifier
                        .size(9.dp)
                        .rotate(arrow)
                ) {
                    val w = size.width
                    val h = size.height
                    drawLine(
                        color = chevColor,
                        start = Offset(w * 0.12f, h * 0.34f),
                        end = Offset(w * 0.5f, h * 0.72f),
                        strokeWidth = 1.6.dp.toPx(),
                        cap = StrokeCap.Round
                    )
                    drawLine(
                        color = chevColor,
                        start = Offset(w * 0.5f, h * 0.72f),
                        end = Offset(w * 0.88f, h * 0.34f),
                        strokeWidth = 1.6.dp.toPx(),
                        cap = StrokeCap.Round
                    )
                }
            }
        }

        // 自定义照片：一个玻璃按钮
        Spacer(Modifier.height(14.dp))
        LiquidButton(
            onClick = { picker.launch("image/*") },
            backdrop = backdrop,
            tint = if (customBg != null) Color(0xFF0A84FF) else Color.Unspecified,
            height = 44.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            BasicText(
                if (loading) S("s171") else S("s259"),
                style = TextStyle(
                    color = if (customBg != null) Color.White else p.body,
                    fontSize = 14.sp
                )
            )
        }
        Spacer(Modifier.height(8.dp))
        BasicText(
            if (customBg == null) S("s264") else S("s265"),
            style = captionStyle()
        )
    }
}

/* ---------------------------------- 滑块行 ---------------------------------- */

@Composable
private fun SliderRow(
    title: String,
    desc: String,
    value: () -> Float,
    range: ClosedFloatingPointRange<Float>,
    format: (Float) -> String,
    backdrop: Backdrop,
    onChange: (Float) -> Unit,
    onCommit: () -> Unit
) {
    val p = LocalPalette.current
    val current = value()
    // 这个滑杆组件只有“拖动中”的回调，没有松手回调，
    // 所以以前只在电视上按左右键才会写进设置，手指拖完根本没保存：
    // 进程一被划掉，重新打开读到的还是默认值。
    // 这里补两条：停手 500ms 落盘一次；离开设置页时再落盘一次。
    LaunchedEffect(Unit) {
        snapshotFlow { value() }
            .drop(1)
            .collectLatest {
                delay(500)
                onCommit()
            }
    }
    DisposableEffect(Unit) {
        onDispose { onCommit() }
    }
    Column(Modifier.fillMaxWidth().padding(vertical = 10.dp)) {
        Row(
            Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(Modifier.weight(1f)) {
                BasicText(title, style = TextStyle(color = p.title, fontSize = 15.sp))
                Spacer(Modifier.height(3.dp))
                BasicText(desc, style = captionStyle())
            }
            Spacer(Modifier.width(10.dp))
            BasicText(
                format(current),
                style = TextStyle(color = p.body, fontSize = 12.sp)
            )
        }
        Spacer(Modifier.height(10.dp))
        // 用回开源项目自带的 LiquidSlider：白药丸、按下化玻璃、色散都是它原本的形，
        // 只在 vendored 源码里把热区铺满整条，解决tr("捏不住小圆点就拖不动")
        val step = (range.endInclusive - range.start) / 20f
        Box(
            Modifier
                .fillMaxWidth()
                .tvSeek(
                    onLeft = {
                        onChange((value() - step).coerceIn(range))
                        onCommit()
                    },
                    onRight = {
                        onChange((value() + step).coerceIn(range))
                        onCommit()
                    }
                )
        ) {
            LiquidSlider(
                value = value,
                onValueChange = onChange,
                valueRange = range,
                visibilityThreshold = (range.endInclusive - range.start) / 200f,
                backdrop = backdrop,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

private const val CHANNEL_URL = "https://pd.qq.com/s/3165nfqtc6?b=9"

// 钉钉群邀请链接，钉钉装了就直接用钉钉开，没装走浏览器
private data class DingGroup(val label: String, val url: String)

private val dingGroups = listOf(
    DingGroup(
        "s196",
        "https://qr.dingtalk.com/action/joingroup?code=v1,k1,f7jtwFye7imqEwz7p5rZxilOXE5TU9QM8/jPHoeoZVduRVJIwrSsXmL8oFqU5ajJ&_dt_no_comment=1&origin=11"
    ),
    DingGroup(
        "s197",
        "https://qr.dingtalk.com/action/joingroup?code=v1,k1,lOd7wDZD/lvPd3iOPfFqLClOXE5TU9QMCs3Cj6J0N9NuRVJIwrSsXmL8oFqU5ajJ&_dt_no_comment=1&origin=11"
    ),
    DingGroup(
        "s198",
        "https://qr.dingtalk.com/action/joingroup?code=v1,k1,8cYH/BcSFwBckuyRvhR1sSlOXE5TU9QMOKET8C0Yfx1uRVJIwrSsXmL8oFqU5ajJ&_dt_no_comment=1&origin=11"
    ),
    DingGroup(
        "s199",
        "https://qr.dingtalk.com/action/joingroup?code=v1,k1,XunXgSvTa8U9IvKSpRb1yClOXE5TU9QMkxfI7SHjLy5uRVJIwrSsXmL8oFqU5ajJ&_dt_no_comment=1&origin=11"
    ),
    DingGroup(
        "s200",
        "https://qr.dingtalk.com/action/joingroup?code=v1,k1,poO8LxG/QMJwDbasHop7VilOXE5TU9QMAWv1QXLRvWFuRVJIwrSsXmL8oFqU5ajJ&_dt_no_comment=1&origin=11"
    )
)

private const val FACEBOOK_URL = "https://www.facebook.com/share/g/1Cc6pAQh4Z/"

private fun openFacebook(context: Context) {
    val uri = Uri.parse(FACEBOOK_URL)
    try {
        context.startActivity(Intent(Intent.ACTION_VIEW, uri).setPackage("com.facebook.katana"))
        return
    } catch (_: Throwable) {
    }
    try {
        context.startActivity(Intent(Intent.ACTION_VIEW, uri))
    } catch (t: Throwable) {
        copyGroupCode(context, FACEBOOK_URL)
        Toast.makeText(context, S("s177"), Toast.LENGTH_LONG).show()
    }
}

private fun openDingTalk(context: Context, url: String) {
    val uri = Uri.parse(url)
    try {
        context.startActivity(Intent(Intent.ACTION_VIEW, uri).setPackage("com.alibaba.android.rimet"))
        return
    } catch (_: Throwable) {
    }
    try {
        context.startActivity(Intent(Intent.ACTION_VIEW, uri))
    } catch (t: Throwable) {
        copyGroupCode(context, url)
        Toast.makeText(context, S("s178"), Toast.LENGTH_LONG).show()
    }
}

private fun openTencentChannel(context: Context) {
    val uri = Uri.parse(CHANNEL_URL)
    if (isQqInstalled(context)) {
        // 指定包名让 QQ 自己打开这个链接，不会落到浏览器
        try {
            context.startActivity(Intent(Intent.ACTION_VIEW, uri).setPackage("com.tencent.mobileqq"))
            return
        } catch (_: Throwable) {
        }
    }
    try {
        context.startActivity(Intent(Intent.ACTION_VIEW, uri))
    } catch (t: Throwable) {
        copyGroupCode(context, CHANNEL_URL)
        Toast.makeText(context, S("s179"), Toast.LENGTH_LONG).show()
    }
}

@Composable
private fun PresetDot(
    preset: BgPreset,
    selected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val p = LocalPalette.current
    Column(
        modifier
            .pointerInput(preset.id) { detectTapGestures { onClick() } }
            .tvKeys(onCenter = onClick, cornerDp = 12f),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            Modifier
                .size(38.dp)
                .clip(CircleShape)
                .then(
                    if (selected) {
                        Modifier.border(2.dp, Color.White.copy(alpha = 0.85f), CircleShape)
                    } else {
                        Modifier
                    }
                )
                .padding(if (selected) 4.dp else 0.dp)
                .clip(CircleShape)
                .background(
                    Brush.linearGradient(
                        listOf(
                            preset.blobs[0].copy(alpha = 1f),
                            preset.blobs[2].copy(alpha = 1f)
                        )
                    )
                )
        )
        Spacer(Modifier.height(6.dp))
        BasicText(
            S(preset.name),
            style = TextStyle(
                color = if (selected) p.body else p.label,
                fontSize = 10.sp
            )
        )
    }
}
