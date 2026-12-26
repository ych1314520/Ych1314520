package com.db.glassauth

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.rememberCoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import androidx.compose.animation.core.Spring
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Canvas
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Size
import androidx.compose.foundation.background
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.ui.graphics.lerp
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kyant.backdrop.drawBackdrop
import com.kyant.backdrop.effects.blur as glassBlur
import com.kyant.backdrop.effects.lens
import com.kyant.backdrop.effects.vibrancy
import com.kyant.backdrop.highlight.Highlight
import com.kyant.backdrop.shadow.InnerShadow
import androidx.compose.ui.graphics.BlendMode
import com.kyant.backdrop.shadow.Shadow
import com.kyant.shapes.Capsule
import androidx.compose.ui.graphics.drawscope.DrawScope
import com.kyant.backdrop.Backdrop
import com.kyant.backdrop.catalog.components.LiquidButton
import kotlinx.coroutines.delay

internal fun copyCode(context: Context, code: String) {
    val manager = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
    manager.setPrimaryClip(ClipData.newPlainText("otp", code))
}

/* ---------------------------------- 账户列表 ---------------------------------- */

@Composable
internal fun AccountsPage(
    backdrop: Backdrop,
    accounts: List<Account>,
    now: Long,
    hideCodes: Boolean,
    spaced: Boolean,
    groupSize: Int,
    onCopy: (String) -> Unit,
    onAdd: () -> Unit,
    onDeleteRequest: (Account) -> Unit,
    onEdit: (Account) -> Unit,
    onSubPage: (Boolean) -> Unit
) {
    var menuAccount by remember { mutableStateOf<Account?>(null) }
    var qrAccount by remember { mutableStateOf<Account?>(null) }
    var secretAccount by remember { mutableStateOf<Account?>(null) }
    var pinDraft by remember { mutableStateOf<Account?>(null) }
    var editAccount by remember { mutableStateOf<Account?>(null) }

    val editing = editAccount != null
    LaunchedEffect(editing) { onSubPage(editing) }
    if (editing) {
        PeriodEditPage(
            backdrop = backdrop,
            account = editAccount,
            onDismiss = { editAccount = null },
            onSave = { period, type, digits ->
                val fresh = editAccount
                editAccount = null
                if (fresh != null) {
                    val next = if (fresh.type == type) {
                        fresh.copy(
                            period = period,
                            // 同类型下只可能改 CHARS 的位数（8/16），别的类型不动
                            digits = if (fresh.isChars && digits != 0) digits else fresh.digits
                        )
                    } else {
                        val (d, _, alg) = defaultsOf(type)
                        fresh.copy(
                            type = type,
                            digits = if (type == TYPE_CHARS && digits != 0) digits else d,
                            algorithm = alg,
                            period = period,
                            counter = if (type == TYPE_HOTP) fresh.counter else 0L
                        )
                    }
                    // Yandex / mOTP 没有 PIN 算不出码，先弹 PIN 输入框
                    if ((next.isYandex || next.isMotp) && fresh.pin.isBlank() &&
                        fresh.type != next.type
                    ) {
                        pinDraft = next
                    } else {
                        onEdit(next)
                    }
                }
            }
        )
        return
    }

    PageColumn {
        BasicText(S("s001"), style = titleStyle())
        BasicText(
            S("s002"),
            style = subtitleStyle()
        )

        if (accounts.isEmpty()) {
            GlassCard(backdrop) {
                BasicText(S("s003"), style = bodyStyle())
                Spacer(Modifier.height(6.dp))
                BasicText(
                    S("s004"),
                    style = captionStyle()
                )
                Spacer(Modifier.height(14.dp))
                LiquidButton(
                    onClick = onAdd,
                    backdrop = backdrop,
                    tint = Color(0xFF0A84FF),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    BasicText(
                        S("s005"),
                        style = TextStyle(color = Color.White, fontSize = 15.sp)
                    )
                }
            }
        } else {
            // 平板 / 电视：卡片分成两栏，别在大屏上拉成一条长条
            if (LocalWide.current) {
                val half = (accounts.size + 1) / 2
                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Column(
                        Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        accounts.take(half).forEach { account ->
                            AccountCard(
                                backdrop = backdrop,
                                account = account,
                                now = now,
                                hideCodes = hideCodes,
                                spaced = spaced,
                                groupSize = groupSize,
                                onCopy = onCopy,
                                onLongPress = { menuAccount = account },
                                onAdvance = onEdit
                            )
                        }
                    }
                    Column(
                        Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        accounts.drop(half).forEach { account ->
                            AccountCard(
                                backdrop = backdrop,
                                account = account,
                                now = now,
                                hideCodes = hideCodes,
                                spaced = spaced,
                                groupSize = groupSize,
                                onCopy = onCopy,
                                onLongPress = { menuAccount = account },
                                onAdvance = onEdit
                            )
                        }
                    }
                }
            } else {
                accounts.forEach { account ->
                    AccountCard(
                        backdrop = backdrop,
                        account = account,
                        now = now,
                        hideCodes = hideCodes,
                        spaced = spaced,
                        groupSize = groupSize,
                        onCopy = onCopy,
                        onLongPress = { menuAccount = account },
                        onAdvance = onEdit
                    )
                }
            }

            BasicText(
                S("s006") +
                    if (hideCodes) S("s007") else "",
                style = captionStyle()
            )

        }
    }

    AccountMenuDialog(
        backdrop = backdrop,
        account = menuAccount,
        onDismiss = { menuAccount = null },
        onShowQr = {
            qrAccount = menuAccount
            menuAccount = null
        },
        onShowSecret = {
            secretAccount = menuAccount
            menuAccount = null
        },
        onChangePeriod = {
            val target = menuAccount
            menuAccount = null
            if (target != null) editAccount = target
        },
        onDelete = {
            val target = menuAccount
            menuAccount = null
            if (target != null) onDeleteRequest(target)
        },
        onToggleType = {
            // 用 id 回到最新列表里取，别用菜单里可能已经旧掉的那份副本
            val id = menuAccount?.id
            menuAccount = null
            val fresh = accounts.firstOrNull { it.id == id }
            if (fresh != null) {
                val (d, per, alg) = defaultsOf(if (fresh.isSteam) TYPE_TOTP else TYPE_STEAM)
                onEdit(
                    fresh.copy(
                        type = if (fresh.isSteam) TYPE_TOTP else TYPE_STEAM,
                        digits = d,
                        period = per,
                        algorithm = alg,
                        counter = 0L
                    )
                )
            }
        },
        onEditPin = {
            pinDraft = accounts.firstOrNull { it.id == menuAccount?.id }
            menuAccount = null
        },
        onResetCounter = {
            val id = menuAccount?.id
            menuAccount = null
            val fresh = accounts.firstOrNull { it.id == id }
            if (fresh != null) onEdit(fresh.copy(counter = 0L))
        }
    )

    PinDialog(
        backdrop = backdrop,
        account = pinDraft,
        onDismiss = { pinDraft = null },
        onPick = { pin ->
            val target = pinDraft
            pinDraft = null
            if (target != null) onEdit(target.copy(pin = pin))
        }
    )

    SecretDialog(
        backdrop = backdrop,
        account = secretAccount,
        onDismiss = { secretAccount = null }
    )

    QrDialog(
        backdrop = backdrop,
        account = qrAccount,
        onDismiss = { qrAccount = null }
    )
}

@Composable
private fun AccountCard(
    backdrop: Backdrop,
    account: Account,
    now: Long,
    hideCodes: Boolean,
    spaced: Boolean,
    groupSize: Int,
    onCopy: (String) -> Unit,
    onLongPress: () -> Unit,
    onAdvance: (Account) -> Unit
) {
    // 类型 / 位数 / 哈希 / 周期 / 计数器 / PIN 一变，整张卡片按新参数重建：
    // 里面的验证码、进度条、闪烁、震动状态全部从当前这一秒重新开始，
    // 不会残留上一套（Steam 5 位）的缓存。
    key(
        account.id, account.type, account.digits, account.algorithm,
        account.period, account.counter, account.pin
    ) {
        AccountCardBody(
            backdrop = backdrop,
            account = account,
            now = now,
            hideCodes = hideCodes,
            spaced = spaced,
            groupSize = groupSize,
            onCopy = onCopy,
            onLongPress = onLongPress,
            onAdvance = onAdvance
        )
    }
}

@Composable
private fun AccountCardBody(
    backdrop: Backdrop,
    account: Account,
    now: Long,
    hideCodes: Boolean,
    spaced: Boolean,
    groupSize: Int,
    onCopy: (String) -> Unit,
    onLongPress: () -> Unit,
    onAdvance: (Account) -> Unit
) {
    val p = LocalPalette.current
    var revealed by remember { mutableStateOf(false) }
    var copied by remember { mutableStateOf(false) }

    LaunchedEffect(revealed) {
        if (revealed) {
            delay(20_000)
            revealed = false
        }
    }
    LaunchedEffect(copied) {
        if (copied) {
            delay(1200)
            copied = false
        }
    }

    // 有时限的码 30 秒（MOTP 10 秒）才变一次，不要跟着 250ms 的时钟每帧重算 HMAC
    val step = if (account.isTimed) now / 1000L / account.period else 0L
    val code = remember(
        account.secret, account.digits, account.period, account.type, account.algorithm,
        account.counter, account.pin, step
    ) {
        codeFor(account, now)
    }
    // 手势回调是在 pointerInput 启动那一刻抓的快照，key 只有 masked，
    // 所以闭包里拿到的 code 会一直停在启动时那一串。这里用 rememberUpdatedState 保证
    // 点一下复制到的是“此刻屏幕上这一串”，而不是卡片第一次出现时的那串。
    val latestCode by rememberUpdatedState(code)
    val masked = hideCodes && !revealed
    val maskedText = "•".repeat(account.codeLength)
    val raw = if (masked) maskedText else code
    // 分组位数由设置页控制（2/3/4）；Steam 固定 5 位、HOTP 也按 3+2 断更好读
    val display = when {
        !spaced -> raw
        account.isChars && !masked -> raw
        (account.isSteam || account.isHotp) && !masked -> raw.chunked(3).joinToString(" ")
        else -> raw.chunked(groupSize.coerceIn(2, 4)).joinToString(" ")
    }

    val remaining = if (account.isTimed) {
        account.period - ((now / 1000) % account.period).toInt()
    } else 0
    // 闪烁只发生在剩 3/2/1 秒；HOTP 没有时间轴，永远不闪
    val urgentFlash = account.isTimed && account.period > 3 && remaining in 1..3

    // 倒计时震动：剩 3/2/1 秒各轻震一下，刷新那一秒重震一下。
    // 时钟每 250ms 走一次，用“整秒”当 key，一秒只触发一次，不会连着震四回；
    // 刷新那种只看“是否跨了一个周期”，所以刚进页面不会莫名其妙重震。
    val hapticContext = LocalContext.current
    // 照搬 Aegis 的到期动画：最后 3 秒里验证码先渐隐到 50%、再在 500ms 内亮回 100%，
    // 一个整秒一个来回，连着三拍，最后一拍正好落在刷新上。
    // 这里做成 460ms + 460ms，比 500+500 略短，保证下一秒开始时已经落回原样，不会串拍。
    val blink = remember(account.id) { Animatable(1f) }
    val second = now / 1000L
    val periodStep = second / account.period
    var prevStep by remember(account.id) { mutableLongStateOf(-1L) }
    LaunchedEffect(account.id, account.period, second) {
        if (!account.isTimed) return@LaunchedEffect
        val crossed = prevStep != -1L && periodStep != prevStep
        prevStep = periodStep
        when {
            crossed -> {
                // Aegis 的到期动画在刷新前 0.5 秒就播完了，刷新那一刻是干净的。
                // 所以这里刷新只重震一下，不再闪：把透明度直接落回 1f。
                Haptics.refresh(hapticContext)
                blink.snapTo(1f)
            }
            urgentFlash -> {
                Haptics.tick(hapticContext)
                blink.snapTo(1f)
                blink.animateTo(0.5f, tween(460, easing = LinearEasing))
                blink.animateTo(1f, tween(460, easing = LinearEasing))
            }
            else -> if (blink.value < 1f) blink.snapTo(1f)
        }
    }
    // 进度条的值只在绘制阶段读取（Canvas 的 lambda 里），
    // 这样倒计时走动只触发重绘，不会让整张玻璃卡重新合成
    // 进度条照 Aegis 的 TotpProgressBar 来：按真实毫秒线性推进、匀速、每一秒都精确落在整秒刻度上，
    // 不用弹簧（弹簧会“过冲再回弹”，越到后面越跑偏，跟倒计时数字对不上）。
    val progress = remember(account.id) {
        mutableFloatStateOf(if (account.isTimed) remaining / account.period.toFloat() else 0f)
    }
    val resumed = LocalResumed.current
    // 原来这里是每帧（60fps）改一次进度值：玻璃卡每改一次就要重录一次整屏背景，
    // 卡片越多越猛，一天下来能吃掉上 G 内存。改成 30fps 封顶 + 变化太小就不写。
    LaunchedEffect(account.id, account.period, account.type, resumed) {
        if (!account.isTimed || !resumed) return@LaunchedEffect
        val periodMs = account.period * 1000L
        var lastFrame = 0L
        var lastWritten = -1f
        while (true) {
            withFrameNanos { now ->
                if (now - lastFrame < 33_000_000L) return@withFrameNanos
                lastFrame = now
                val left = periodMs - (System.currentTimeMillis() % periodMs)
                val v = (left.toFloat() / periodMs.toFloat()).coerceIn(0f, 1f)
                if (kotlin.math.abs(v - lastWritten) > 0.0015f || v < lastWritten) {
                    lastWritten = v
                    progress.floatValue = v
                }
            }
        }
    }

    GlassCard(backdrop) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                Modifier
                    .size(36.dp)
                    .background(
                        if (p.isLight) Color(0x1A101623) else Color(0x33FFFFFF),
                        CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                BasicText(
                    account.issuer.take(1).uppercase(),
                    style = TextStyle(color = p.body, fontSize = 15.sp, fontWeight = FontWeight.Medium)
                )
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                BasicText(
                    account.issuer,
                    style = TextStyle(color = p.body, fontSize = 15.sp, fontWeight = FontWeight.Medium)
                )
                Spacer(Modifier.height(2.dp))
                BasicText(account.account, style = labelStyle())
            }
            val tag = typeTag(account.type)
            if (tag.isNotEmpty()) {
                Box(
                    Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .background(if (p.isLight) Color(0x14101623) else Color(0x1AFFFFFF))
                        .padding(horizontal = 6.dp, vertical = 2.dp)
                ) {
                    BasicText(
                        tag,
                        style = TextStyle(color = p.label, fontSize = 9.sp, fontWeight = FontWeight.Medium)
                    )
                }
                Spacer(Modifier.width(8.dp))
            }
            BasicText(
                when {
                    copied -> S("s008")
                    masked -> S("s009")
                    account.isHotp -> S("s232").format(account.counter)
                    else -> "${remaining}s"
                },
                style = TextStyle(
                    color = when {
                        copied -> Color(0xFF2FA36B)
                        account.isTimed && remaining <= 5 -> Color(0xFFFF453A)
                        else -> p.label
                    },
                    fontSize = 12.sp
                )
            )
        }

        Spacer(Modifier.height(14.dp))

        Box(
            Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(14.dp))
                .pointerInput(masked) {
                    detectTapGestures(
                        onTap = {
                            if (masked) {
                                revealed = true
                            } else {
                                onCopy(latestCode)
                                copied = true
                            }
                        },
                        onLongPress = { onLongPress() }
                    )
                }
                // 电视端：确定键=点一下，菜单键=原来长按弹出的菜单
                .tvKeys(
                    onCenter = {
                        if (masked) {
                            revealed = true
                        } else {
                            onCopy(latestCode)
                            copied = true
                        }
                    },
                    onMenu = { onLongPress() },
                    cornerDp = 14f
                )
                .padding(vertical = 6.dp)
        ) {
            val hot = account.isTimed && remaining <= 5
            // 颜色只负责“变红”，闪由下面的 alpha 负责，两者分开不会互相打架
            val codeColor = if (hot) Color(0xFFFF453A) else p.body
            // 位数不同、字符宽窄不同（CHARS 里有 } & + 这类宽字符），靠猜字号迟早会顶出卡片。
            // 交给 BasicText 自己做自适应：一行排不下就按 1sp 一档往下降，永远留得住内边距。
            val baseSize = when {
                account.isSteam -> 38f
                account.codeLength >= 12 -> 26f
                account.codeLength >= 8 -> 30f
                else -> 34f
            }
            val spacing = when {
                account.isChars && account.codeLength >= 12 -> 1.5f
                spaced -> 3f
                else -> 5f
            }
            BasicText(
                display,
                modifier = Modifier
                    .fillMaxWidth()
                    // 6 位和 16 位保持同一行高，卡片高度不会忽高忽低
                    .heightIn(min = 46.dp)
                    .wrapContentHeight(Alignment.CenterVertically)
                    .graphicsLayer { alpha = blink.value },
                style = TextStyle(
                    color = codeColor,
                    fontSize = baseSize.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = spacing.sp
                ),
                maxLines = 1,
                autoSize = TextAutoSize.StepBased(
                    minFontSize = 11.sp,
                    maxFontSize = baseSize.sp,
                    stepSize = 1.sp
                )
            )
        }

        Spacer(Modifier.height(8.dp))

        if (account.isHotp) {
            // HOTP 没有时间轴：给一个「下一个」把计数器推一格，
            // 码立刻跟着换（服务端那边也是点一次用一次）
            Row(
                Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                BasicText(
                    S("s237"),
                    style = TextStyle(color = p.label, fontSize = 11.sp),
                    modifier = Modifier.weight(1f)
                )
                GlassChip(
                    S("s231"),
                    selected = false,
                    backdrop = backdrop,
                    modifier = Modifier.width(96.dp)
                ) {
                    Haptics.tick(hapticContext)
                    onAdvance(account.copy(counter = account.counter + 1))
                }
            }
        } else {
            Spacer(Modifier.height(4.dp))
            Canvas(
                Modifier
                    .fillMaxWidth()
                    .height(3.dp)
                    .clip(RoundedCornerShape(2.dp))
            ) {
                val track = if (p.isLight) Color(0x14101623) else Color(0x22FFFFFF)
                drawRoundRect(track, cornerRadius = CornerRadius(size.height / 2f))
                val fill = if (remaining <= 5) Color(0xFFFF6B6B)
                else if (p.isLight) Color(0xFF0A84FF)
                else Color(0xFF4C9AFF)
                val w = size.width * progress.floatValue.coerceIn(0f, 1f)
                if (w > 0f) {
                    drawRoundRect(
                        fill,
                        size = Size(w, size.height),
                        cornerRadius = CornerRadius(size.height / 2f)
                    )
                }
            }
        }
    }
}

/* ---------------------------------- 添加账户 ---------------------------------- */

@Composable
internal fun AddAccountDialog(
    backdrop: Backdrop,
    visible: Boolean,
    seed: Account?,
    onRequestCamera: () -> Unit,
    onDismiss: () -> Unit,
    onConfirm: (Account) -> Unit
) {
    val context = LocalContext.current
    var issuer by remember { mutableStateOf("") }
    var account by remember { mutableStateOf("") }
    var secret by remember { mutableStateOf("") }
    var digits by remember { mutableStateOf(6) }
    var period by remember { mutableStateOf(30) }
    var type by remember { mutableStateOf(TYPE_TOTP) }
    var algorithm by remember { mutableStateOf(ALG_SHA1) }
    var counter by remember { mutableStateOf("0") }
    var pin by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }
    val scope = rememberCoroutineScope()
    var scanning by remember { mutableStateOf(false) }

    LaunchedEffect(visible, seed) {
        if (visible) {
            // 扫码 / 相册识别成功后会把解析结果塞进 seed，这里直接预填，用户核对一下就能存
            issuer = seed?.issuer?.takeUnless { it == S("s010") }.orEmpty()
            account = seed?.account?.takeUnless { it == S("s011") }.orEmpty()
            secret = seed?.secret.orEmpty()
            digits = seed?.digits ?: 6
            period = seed?.period ?: 30
            type = seed?.type ?: TYPE_TOTP
            algorithm = seed?.algorithm ?: ALG_SHA1
            counter = (seed?.counter ?: 0L).toString()
            pin = seed?.pin.orEmpty()
            error = ""
            scanning = false
        }
    }

    val pickImage = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        if (uri == null) return@rememberLauncherForActivityResult
        scanning = true
        error = ""
        scope.launch {
            val decoded = withContext(Dispatchers.IO) { decodeQrFromUri(context, uri) }
            scanning = false
            if (decoded == null) {
                error = S("s012")
            } else {
                val parsed = parseOtpAuth(decoded, System.currentTimeMillis())
                if (parsed == null) {
                    error = S("s013")
                } else {
                    issuer = parsed.issuer
                    account = parsed.account
                    secret = parsed.secret
                    digits = parsed.digits
                    period = parsed.period
                    type = parsed.type
                    algorithm = parsed.algorithm
                    counter = parsed.counter.toString()
                    pin = parsed.pin
                    error = ""
                }
            }
        }
    }

    GlassDialogFrame(backdrop, visible, onDismiss) {
        val p = LocalPalette.current
        BasicText(
            S("s014"),
            style = TextStyle(color = p.title, fontSize = 19.sp, fontWeight = FontWeight.SemiBold)
        )
        Spacer(Modifier.height(4.dp))
        BasicText(
            if (scanning) S("s015")
            else S("s016"),
            style = captionStyle()
        )
        Spacer(Modifier.height(14.dp))

        GlassField(S("s017"), issuer, { issuer = it }, S("s018"), backdrop)
        Spacer(Modifier.height(10.dp))
        GlassField(S("s019"), account, { account = it }, S("s020"), backdrop)
        Spacer(Modifier.height(10.dp))
        GlassField(S("s021"), secret, { secret = it }, S("s022"), backdrop, monospace = true)
        Spacer(Modifier.height(12.dp))
        BasicText(S("s202"), style = TextStyle(color = p.label, fontSize = 12.sp))
        Spacer(Modifier.height(8.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            ALL_TYPES.take(3).forEach { value ->
                GlassChip(value.uppercase(), type == value, backdrop, Modifier.weight(1f)) {
                    type = value
                    val (d, per, alg) = defaultsOf(value)
                    digits = d
                    period = per
                    algorithm = alg
                }
            }
        }
        Spacer(Modifier.height(6.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            ALL_TYPES.drop(3).forEach { value ->
                GlassChip(value.uppercase(), type == value, backdrop, Modifier.weight(1f)) {
                    type = value
                    val (d, per, alg) = defaultsOf(value)
                    digits = d
                    period = per
                    algorithm = alg
                }
            }
            Spacer(Modifier.weight(1f))
        }

        // 每种类型的参数都不一样：Yandex 固定 8 位 / SHA-256 / 30 秒，mOTP 固定 6 位 / 10 秒 / MD5，
        // 所以这里只把能调的摆出来，免得调了半天其实不生效
        when (type) {
            TYPE_YANDEX -> {
                Spacer(Modifier.height(10.dp))
                BasicText(S("s235"), style = captionStyle())
            }
            TYPE_MOTP -> {
                Spacer(Modifier.height(10.dp))
                BasicText(S("s236"), style = captionStyle())
            }
            else -> {
                if (type == TYPE_TOTP || type == TYPE_HOTP || type == TYPE_CHARS) {
                    Spacer(Modifier.height(12.dp))
                    BasicText(S("s220"), style = TextStyle(color = p.label, fontSize = 12.sp))
                    Spacer(Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf(ALG_SHA1 to "SHA-1", ALG_SHA256 to "SHA-256", ALG_SHA512 to "SHA-512")
                            .forEach { (value, label) ->
                                GlassChip(label, algorithm == value, backdrop, Modifier.weight(1f)) {
                                    algorithm = value
                                }
                            }
                    }
                }
                if (type == TYPE_TOTP || type == TYPE_HOTP) {
                    Spacer(Modifier.height(12.dp))
                    BasicText(S("s224"), style = TextStyle(color = p.label, fontSize = 12.sp))
                    Spacer(Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        GlassChip(S("s225"), digits == 6, backdrop, Modifier.weight(1f)) { digits = 6 }
                        GlassChip(S("s226"), digits == 8, backdrop, Modifier.weight(1f)) { digits = 8 }
                    }
                }
            }
        }

        // 计数器：只有 HOTP 有，从服务商给的初始值开始
        if (type == TYPE_HOTP) {
            Spacer(Modifier.height(12.dp))
            GlassField(
                label = S("s230"),
                value = counter,
                onValueChange = { input -> counter = input.filter { it.isDigit() }.take(12) },
                placeholder = "0",
                backdrop = backdrop,
                monospace = true,
                numberOnly = true
            )
        }

        // PIN：Yandex / mOTP 算码必须掺进去，少了就是错的码
        if (type == TYPE_YANDEX || type == TYPE_MOTP) {
            Spacer(Modifier.height(12.dp))
            GlassField(
                label = S("s229"),
                value = pin,
                onValueChange = { pin = it.filter { c -> c.isLetterOrDigit() }.take(16) },
                placeholder = "1234",
                backdrop = backdrop,
                monospace = true
            )
        }

        if (error.isNotEmpty()) {
            Spacer(Modifier.height(8.dp))
            BasicText(error, style = TextStyle(color = Color(0xFFFF6B6B), fontSize = 12.sp))
        }

        Spacer(Modifier.height(14.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            LiquidButton(
                onClick = {
                    val clip = (context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager)
                        .primaryClip?.getItemAt(0)?.text?.toString().orEmpty()
                    val parsed = parseOtpAuth(clip, System.currentTimeMillis())
                    if (parsed == null) {
                        error = S("s023")
                    } else {
                        issuer = parsed.issuer
                        account = parsed.account
                        secret = parsed.secret
                        digits = parsed.digits
                        period = parsed.period
                        type = parsed.type
                        algorithm = parsed.algorithm
                        counter = parsed.counter.toString()
                        pin = parsed.pin
                        error = ""
                    }
                },
                backdrop = backdrop,
                modifier = Modifier.weight(1f)
            ) {
                BasicText(S("s024"), style = TextStyle(color = p.body, fontSize = 14.sp))
            }
            LiquidButton(
                onClick = { pickImage.launch("image/*") },
                backdrop = backdrop,
                modifier = Modifier.weight(1f)
            ) {
                BasicText(S("s025"), style = TextStyle(color = p.body, fontSize = 14.sp))
            }
        }
        Spacer(Modifier.height(10.dp))
        LiquidButton(
            onClick = onRequestCamera,
            backdrop = backdrop,
            modifier = Modifier.fillMaxWidth()
        ) {
            BasicText(S("s026"), style = TextStyle(color = p.body, fontSize = 14.sp))
        }
        Spacer(Modifier.height(10.dp))
        LiquidButton(
            onClick = {
                val cleaned = secret.replace(" ", "").uppercase()
                when {
                    cleaned.isEmpty() -> error = S("s027")
                    // MOTP 的密钥是十六进制，本来就过不了 base32 校验
                    type != TYPE_MOTP && !isBase32(cleaned) -> error = S("s028")
                    (type == TYPE_YANDEX || type == TYPE_MOTP) && pin.isBlank() -> error = S("s233")
                    else -> onConfirm(
                        Account(
                            id = System.currentTimeMillis(),
                            issuer = issuer.ifBlank { S("s010") },
                            account = account.ifBlank { S("s011") },
                            secret = cleaned,
                            digits = when (type) {
                                TYPE_STEAM -> 5
                                TYPE_YANDEX -> 8
                                TYPE_MOTP -> 6
                                else -> digits
                            },
                            period = when (type) {
                                TYPE_YANDEX -> 30
                                TYPE_MOTP -> 10
                                else -> period
                            },
                            type = type,
                            algorithm = when (type) {
                                TYPE_STEAM -> ALG_SHA1
                                TYPE_YANDEX -> ALG_SHA256
                                else -> algorithm
                            },
                            counter = counter.toLongOrNull() ?: 0L,
                            pin = pin
                        )
                    )
                }
            },
            backdrop = backdrop,
            tint = Color(0xFF0A84FF),
            modifier = Modifier.fillMaxWidth()
        ) {
            BasicText(S("s029"), style = TextStyle(color = Color.White, fontSize = 14.sp))
        }
        Spacer(Modifier.height(8.dp))
        LiquidButton(onClick = onDismiss, backdrop = backdrop, modifier = Modifier.fillMaxWidth()) {
            BasicText(S("s030"), style = TextStyle(color = p.body, fontSize = 14.sp))
        }
    }
}

/* ---------------------------------- 删除 / 清空 ---------------------------------- */

@Composable
internal fun DeleteDialog(
    backdrop: Backdrop,
    account: Account?,
    onDismiss: () -> Unit,
    onConfirm: () -> Unit
) {
    val p = LocalPalette.current
    GlassDialogFrame(backdrop, account != null, onDismiss) {
        BasicText(
            S("s031"),
            style = TextStyle(color = p.title, fontSize = 19.sp, fontWeight = FontWeight.SemiBold)
        )
        Spacer(Modifier.height(8.dp))
        BasicText(
            S("s032").format(account?.issuer.orEmpty(), account?.account.orEmpty()),
            style = TextStyle(color = p.body, fontSize = 14.sp, lineHeight = 21.sp)
        )
        Spacer(Modifier.height(16.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            LiquidButton(onClick = onDismiss, backdrop = backdrop, modifier = Modifier.weight(1f)) {
                BasicText(S("s030"), style = TextStyle(color = p.body, fontSize = 14.sp))
            }
            LiquidButton(
                onClick = onConfirm,
                backdrop = backdrop,
                tint = Color(0xFFFF5A5A),
                modifier = Modifier.weight(1f)
            ) {
                BasicText(S("s033"), style = TextStyle(color = Color.White, fontSize = 14.sp))
            }
        }
    }
}

/* ---------------------------------- 账户操作菜单 / 二维码 ---------------------------------- */

@Composable
private fun AccountMenuDialog(
    backdrop: Backdrop,
    account: Account?,
    onDismiss: () -> Unit,
    onShowQr: () -> Unit,
    onShowSecret: () -> Unit,
    onChangePeriod: () -> Unit,
    onToggleType: () -> Unit,
    onEditPin: () -> Unit,
    onResetCounter: () -> Unit,
    onDelete: () -> Unit
) {
    val p = LocalPalette.current
    var shown by remember { mutableStateOf<Account?>(null) }
    if (account != null) shown = account
    var expanded by remember(account?.id) { mutableStateOf(false) }

    GlassDialogFrame(backdrop, account != null, onDismiss) {
        val current = shown
        BasicText(
            current?.issuer.orEmpty(),
            style = TextStyle(color = p.title, fontSize = 19.sp, fontWeight = FontWeight.SemiBold)
        )
        Spacer(Modifier.height(4.dp))
        BasicText(
            when {
                current?.isSteam == true -> S("s206")
                current?.isHotp == true -> S("s232").format(current.counter)
                current?.isYandex == true -> S("s238")
                current?.isMotp == true -> S("s239")
                else -> S("s034").format(
                    "${current?.account.orEmpty()} · ${algLabel(current?.algorithm ?: ALG_SHA1)}",
                    current?.digits ?: 6,
                    current?.period ?: 30
                )
            },
            style = captionStyle()
        )
        Spacer(Modifier.height(16.dp))
        LiquidButton(
            onClick = onShowQr,
            backdrop = backdrop,
            tint = Color(0xFF0A84FF),
            modifier = Modifier.fillMaxWidth()
        ) {
            BasicText(S("s035"), style = TextStyle(color = Color.White, fontSize = 15.sp))
        }
        Spacer(Modifier.height(4.dp))
        // 弹窗只留两个按钮，其余操作折进「展开更多 ⌄」
        val arrowAngle by animateFloatAsState(
            targetValue = if (expanded) 180f else 0f,
            animationSpec = tween(200),
            label = "moreArrow"
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .pointerInput(Unit) { detectTapGestures { expanded = !expanded } }
                .padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            BasicText(S(if (expanded) "s244" else "s243"), style = captionStyle())
            Spacer(Modifier.width(4.dp))
            Canvas(
                Modifier
                    .size(9.dp)
                    .graphicsLayer { rotationZ = arrowAngle }
            ) {
                val w = size.width
                val h = size.height
                val path = Path().apply {
                    moveTo(0f, h * 0.28f)
                    lineTo(w * 0.5f, h * 0.74f)
                    lineTo(w, h * 0.28f)
                }
                drawPath(
                    path = path,
                    color = p.label,
                    style = Stroke(width = w * 0.16f, cap = StrokeCap.Round, join = StrokeJoin.Round)
                )
            }
        }
        AnimatedVisibility(visible = expanded) {
            Column {
        LiquidButton(
            onClick = onShowSecret,
            backdrop = backdrop,
            modifier = Modifier.fillMaxWidth()
        ) {
            BasicText(S("s036"), style = TextStyle(color = p.body, fontSize = 15.sp))
        }
        Spacer(Modifier.height(8.dp))
        if (current?.isHotp != true) {
            LiquidButton(
                onClick = onChangePeriod,
                backdrop = backdrop,
                modifier = Modifier.fillMaxWidth()
            ) {
                BasicText(S("s037"), style = TextStyle(color = p.body, fontSize = 15.sp))
            }
            Spacer(Modifier.height(8.dp))
        }
        if (current?.isYandex == true || current?.isMotp == true) {
            LiquidButton(
                onClick = onEditPin,
                backdrop = backdrop,
                modifier = Modifier.fillMaxWidth()
            ) {
                BasicText(S("s240"), style = TextStyle(color = p.body, fontSize = 15.sp))
            }
            Spacer(Modifier.height(8.dp))
        }
        if (current?.isHotp == true) {
            LiquidButton(
                onClick = onResetCounter,
                backdrop = backdrop,
                modifier = Modifier.fillMaxWidth()
            ) {
                BasicText(S("s241"), style = TextStyle(color = p.body, fontSize = 15.sp))
            }
            Spacer(Modifier.height(8.dp))
        }

        LiquidButton(
            onClick = onDelete,
            backdrop = backdrop,
            tint = Color(0xFFFF5A5A),
            modifier = Modifier.fillMaxWidth()
        ) {
            BasicText(S("s031"), style = TextStyle(color = Color.White, fontSize = 15.sp))
        }
            }
        }
        Spacer(Modifier.height(8.dp))
        LiquidButton(onClick = onDismiss, backdrop = backdrop, modifier = Modifier.fillMaxWidth()) {
            BasicText(S("s030"), style = TextStyle(color = p.body, fontSize = 15.sp))
        }
    }
}

@Composable
private fun PinDialog(
    backdrop: Backdrop,
    account: Account?,
    onDismiss: () -> Unit,
    onPick: (String) -> Unit
) {
    val p = LocalPalette.current
    var text by remember { mutableStateOf("") }
    LaunchedEffect(account?.id) {
        if (account != null) text = account.pin
    }

    GlassDialogFrame(backdrop, account != null, onDismiss) {
        BasicText(
            S("s229"),
            style = TextStyle(color = p.title, fontSize = 19.sp, fontWeight = FontWeight.SemiBold)
        )
        Spacer(Modifier.height(4.dp))
        BasicText(S("s242"), style = captionStyle())
        Spacer(Modifier.height(14.dp))
        GlassField(
            label = S("s229"),
            value = text,
            onValueChange = { text = it.filter { c -> c.isLetterOrDigit() }.take(16) },
            placeholder = "1234",
            backdrop = backdrop,
            monospace = true
        )
        Spacer(Modifier.height(14.dp))
        LiquidButton(
            onClick = { if (text.isNotBlank()) onPick(text) },
            backdrop = backdrop,
            tint = Color(0xFF0A84FF),
            modifier = Modifier.fillMaxWidth()
        ) {
            BasicText(S("s029"), style = TextStyle(color = Color.White, fontSize = 15.sp))
        }
        Spacer(Modifier.height(8.dp))
        LiquidButton(onClick = onDismiss, backdrop = backdrop, modifier = Modifier.fillMaxWidth()) {
            BasicText(S("s030"), style = TextStyle(color = p.body, fontSize = 15.sp))
        }
    }
}

@Composable
private fun QrDialog(
    backdrop: Backdrop,
    account: Account?,
    onDismiss: () -> Unit
) {
    val p = LocalPalette.current
    var shown by remember { mutableStateOf<Account?>(null) }
    if (account != null) shown = account

    GlassDialogFrame(backdrop, account != null, onDismiss) {
        val current = shown
        BasicText(
            S("s038"),
            style = TextStyle(color = p.title, fontSize = 19.sp, fontWeight = FontWeight.SemiBold)
        )
        Spacer(Modifier.height(4.dp))
        BasicText(
            S("s039") +
                S("s040"),
            style = captionStyle()
        )
        Spacer(Modifier.height(16.dp))
        Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
            if (current != null) {
                QrImage(otpAuthUri(current))
            }
        }
        Spacer(Modifier.height(14.dp))
        BasicText(
            "${current?.issuer.orEmpty()} · ${current?.account.orEmpty()}",
            style = TextStyle(color = p.body, fontSize = 13.sp)
        )
        Spacer(Modifier.height(4.dp))
        BasicText(
            S("s041").format(maskSecret(current?.secret.orEmpty())),
            style = TextStyle(
                color = p.label,
                fontSize = 11.sp,
                fontFamily = FontFamily.Monospace
            )
        )
        Spacer(Modifier.height(12.dp))
        BasicText(
            S("s042"),
            style = TextStyle(color = Color(0xFFFFA34D), fontSize = 12.sp, lineHeight = 17.sp)
        )
        Spacer(Modifier.height(14.dp))
        LiquidButton(onClick = onDismiss, backdrop = backdrop, modifier = Modifier.fillMaxWidth()) {
            BasicText(S("s043"), style = TextStyle(color = p.body, fontSize = 15.sp))
        }
    }
}

/** 密钥打码：只留首尾各 4 位，中间全用圆点 */
private fun maskSecret(secret: String): String {
    if (secret.length <= 8) {
        val head = secret.take(4)
        return head + "•".repeat((secret.length - head.length).coerceAtLeast(0))
    }
    return secret.take(4) + "•".repeat(secret.length - 8) + secret.takeLast(4)
}

/* ---------------------------------- 密钥 / 刷新间隔 ---------------------------------- */

@Composable
private fun SecretDialog(
    backdrop: Backdrop,
    account: Account?,
    onDismiss: () -> Unit
) {
    val p = LocalPalette.current
    val ctx = LocalContext.current
    var shown by remember { mutableStateOf<Account?>(null) }
    if (account != null) shown = account

    val key = account?.id
    var unlocked by remember(key) { mutableStateOf(false) }
    var error by remember(key) { mutableStateOf<String?>(null) }
    var copied by remember(key) { mutableStateOf(false) }

    val activity = ctx.findActivity() as? androidx.fragment.app.FragmentActivity
    val authAvailable = remember(ctx) { canAuthenticate(ctx) }

    fun requestAuth() {
        error = null
        if (!authAvailable || activity == null) {
            // 系统里连锁屏都没有，没法验证，只能直接给，界面上会写明原因
            unlocked = true
            return
        }
        promptIdentity(
            activity = activity,
            title = S("s044"),
            subtitle = S("s045"),
            onSuccess = { unlocked = true },
            onFailure = { message -> error = message }
        )
    }

    LaunchedEffect(key) {
        if (account != null) {
            unlocked = false
            error = null
            copied = false
            requestAuth()
        }
    }

    GlassDialogFrame(backdrop, account != null, onDismiss) {
        val current = shown
        BasicText(
            S("s046"),
            style = TextStyle(color = p.title, fontSize = 19.sp, fontWeight = FontWeight.SemiBold)
        )
        Spacer(Modifier.height(4.dp))
        BasicText(current?.issuer.orEmpty(), style = captionStyle())
        Spacer(Modifier.height(14.dp))

        val secret = current?.secret.orEmpty()
        val displayed = if (unlocked) secret else maskSecret(secret)

        Box(
            Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(14.dp))
                .background(Color.White.copy(alpha = 0.10f))
                .padding(horizontal = 14.dp, vertical = 14.dp)
        ) {
            BasicText(
                displayed,
                style = TextStyle(
                    color = p.body,
                    fontSize = 15.sp,
                    fontFamily = FontFamily.Monospace,
                    letterSpacing = 1.sp
                )
            )
        }
        Spacer(Modifier.height(10.dp))

        when {
            unlocked && !authAvailable -> BasicText(
                S("s047"),
                style = captionStyle()
            )

            unlocked -> BasicText(
                S("s048"),
                style = captionStyle()
            )

            else -> BasicText(
                error ?: S("s049"),
                style = captionStyle()
            )
        }

        Spacer(Modifier.height(16.dp))

        if (unlocked) {
            LiquidButton(
                onClick = {
                    copyText(ctx, secret)
                    copied = true
                },
                backdrop = backdrop,
                tint = Color(0xFF0A84FF),
                modifier = Modifier.fillMaxWidth()
            ) {
                BasicText(
                    if (copied) S("s008") else S("s050"),
                    style = TextStyle(color = Color.White, fontSize = 15.sp)
                )
            }
            Spacer(Modifier.height(8.dp))
        } else if (authAvailable) {
            LiquidButton(
                onClick = { requestAuth() },
                backdrop = backdrop,
                tint = Color(0xFF0A84FF),
                modifier = Modifier.fillMaxWidth()
            ) {
                BasicText(S("s051"), style = TextStyle(color = Color.White, fontSize = 15.sp))
            }
            Spacer(Modifier.height(8.dp))
        }

        LiquidButton(onClick = onDismiss, backdrop = backdrop, modifier = Modifier.fillMaxWidth()) {
            BasicText(S("s043"), style = TextStyle(color = p.body, fontSize = 15.sp))
        }
    }
}

/**
 * 刷新间隔上限。
 * 正式版：10,000,000 秒（1000 万秒，约 115.7 天），再输就直接吞掉这次按键；
 * 测试版（com.db.glassdemo）：1,000,000,000 秒（1000 兆），用来验证极端周期。
 */
internal val MAX_PERIOD: Long =
    if (BuildConfig.APPLICATION_ID == "com.db.glassdemo") 1_000_000_000L else 10_000_000L

/** 把任意文本塞进剪贴板 */
internal fun copyText(context: android.content.Context, text: String) {
    val cm = context.getSystemService(android.content.Context.CLIPBOARD_SERVICE)
            as? android.content.ClipboardManager ?: return
    cm.setPrimaryClip(android.content.ClipData.newPlainText("secret", text))
}
