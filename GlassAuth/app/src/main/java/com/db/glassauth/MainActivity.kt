package com.db.glassauth

import android.app.Activity
import android.content.pm.ActivityInfo
import android.os.Bundle
import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.ui.text.font.FontWeight
import com.kyant.backdrop.catalog.components.LiquidButton
import androidx.compose.animation.core.Animatable
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import com.kyant.backdrop.backdrops.layerBackdrop
import com.kyant.backdrop.backdrops.rememberCombinedBackdrop
import com.kyant.backdrop.backdrops.rememberLayerBackdrop
import com.kyant.backdrop.catalog.components.LiquidBottomTab
import com.kyant.backdrop.catalog.components.LiquidBottomTabs
import com.kyant.backdrop.catalog.utils.LocalGlassLight
import kotlinx.coroutines.delay

class MainActivity : androidx.fragment.app.FragmentActivity() {

    /** 当前是否要禁止截屏。放在 Activity 上，onResume 时按它重新套一遍。 */
    var wantsSecure: Boolean = false

    /** 每次真正回到前台就 +1，Compose 那边读到就上锁 */
    var lockTrigger by mutableIntStateOf(0)

    private var leftAt = 0L

    /** 我们自己拉起的系统验证会造成一次前后台切换，那一次不算「重新打开」 */
    var suppressNextStart = false

    override fun onStart() {
        super.onStart()
        val left = leftAt
        leftAt = 0L
        if (suppressNextStart) {
            suppressNextStart = false
            return
        }
        // 小于 1.2 秒的多半是系统弹窗引起的中断，不当成重新打开
        if (left > 0L && android.os.SystemClock.elapsedRealtime() - left > 1200L) {
            lockTrigger++
        }
    }

    override fun onStop() {
        super.onStop()
        leftAt = android.os.SystemClock.elapsedRealtime()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // 屏幕方向按设备类型定死：电视锁横屏、手机锁竖屏、平板横竖都随它
        applyWindowOrientation()
        enableEdgeToEdge()
        // 一进 Activity 就按存储里的设置落地一次，不依赖 Compose 首帧的时机
        wantsSecure = Settings.blockShots(this)
        applySecure(wantsSecure)
        // 语言同理：进 Activity 就按存的那份定下来，第一帧就是对的
        Loc.current = Lang.of(Settings.language(this))
        // 字体 + 全部界面文案都从 assets/fonts/fonts.js 读，必须在首帧之前
        Res.load(this)
        // demo 包首次启动种一个测试账号（正式包会直接 return）
        seedDemoAccount(this)
        setContent {
            AuthApp()
        }
    }

    /**
     * 电视 = 大屏横着放，强制横屏；平板 = 大屏可以转，跟随重力；
     * 手机 = 小屏，锁竖屏（横过来会砸穿布局）。
     * 判据用 smallestScreenWidthDp（跟屏幕当前朝向无关），手机横过来也不会被误判成大屏。
     */
    private fun applyWindowOrientation() {
        requestedOrientation = when {
            isTelevision(this) -> ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE
            resources.configuration.smallestScreenWidthDp >= 600 ->
                ActivityInfo.SCREEN_ORIENTATION_FULL_SENSOR
            else -> ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
        }
    }

    /**
     * 每次回到前台都按当前设置重设一次 FLAG_SECURE。
     * 有些 ROM（尤其带隐私保护的国产系统）会在 Activity 切后台再回来时把窗口标记还原，
     * 只在 Compose 里 set 一次的话，回来就变成tr("设置是关的但还在拦截图")。
     */
    override fun onResume() {
        super.onResume()
        Haptics.foreground = true
        // 直接读存储，避免 Compose 状态还没同步时用旧值
        wantsSecure = Settings.blockShots(this)
        applySecure(wantsSecure)
    }

    override fun onPause() {
        Haptics.foreground = false
        super.onPause()
    }

    fun applySecure(enable: Boolean) {
        if (enable) {
            window.addFlags(WindowManager.LayoutParams.FLAG_SECURE)
        } else {
            window.clearFlags(WindowManager.LayoutParams.FLAG_SECURE)
        }
    }

    fun isSecureActive(): Boolean =
        (window.attributes.flags and WindowManager.LayoutParams.FLAG_SECURE) != 0
}

/** recreate() 会建新的 Activity 实例，这两个值用文件级变量带过去：切语言后停在设置页、不再弹锁 */
internal var pendingTab = 0
internal var skipLockOnce = false

/** Compose 的 view.context 可能被 ContextThemeWrapper 包了几层，逐层解包找 Activity */
internal tailrec fun android.content.Context.findActivity(): Activity? = when (this) {
    is Activity -> this
    is android.content.ContextWrapper -> baseContext.findActivity()
    else -> null
}

@Composable
private fun AuthApp() {
    val context = LocalContext.current
    // 大屏（平板横竖都算、电视）：内容限宽居中，账户页改双栏
    val wide = LocalConfiguration.current.screenWidthDp >= 600
    // 电视端：遥控器焦点框、overscan 留白都靠这个开关
    val tv = remember(context) { isTelevision(context) }
    val backdrop = rememberLayerBackdrop()
    // 页面内容单独录一层，底栏玻璃要折射的是这层（滚动中的文字），不只是壁纸
    val pageBackdrop = rememberLayerBackdrop()

    // tabTarget 让底部气泡先动，tab 等气泡到位后才切内容，不会一点就跳走
    var tabTarget by remember { mutableIntStateOf(pendingTab) }
    var tab by remember { mutableIntStateOf(pendingTab) }
    // 每点一次底栏 +1，只用来放泡泡；连点同一个标签也照样弹
    var tabTick by remember { mutableIntStateOf(0) }
    var bgId by remember { mutableStateOf(Settings.background(context)) }
    var customBg by remember { mutableStateOf(customBgPath(context)) }
    val preset = presetOf(bgId)
    val light = preset.light
    // 记住上一个深色背景，顶部那颗小药丸切回深色时用
    var lastDarkBg by remember { mutableStateOf(if (preset.light) 0 else bgId) }
    var hideCodes by remember { mutableStateOf(Settings.hideCodes(context)) }
    var blockShots by remember { mutableStateOf(Settings.blockShots(context)) }
    var spaced by remember { mutableStateOf(Settings.spacedCodes(context)) }
    var groupSize by remember { mutableStateOf(Settings.codeGroup(context)) }
    var glassBlur by remember { mutableStateOf(Settings.glassBlur(context)) }
    var glassCorner by remember { mutableStateOf(Settings.glassCorner(context)) }
    var glassOpacity by remember { mutableStateOf(Settings.glassOpacity(context)) }
    // ---- 启动锁 ----
    val mainActivity = context.findActivity() as? MainActivity
    var unlockOnLaunch by remember { mutableStateOf(Settings.unlockOnLaunch(context)) }
    var locked by remember { mutableStateOf(Settings.unlockOnLaunch(context) && !skipLockOnce) }
    var lockError by remember { mutableStateOf<String?>(null) }
    val authAvailable = remember(context) { canAuthenticate(context) }
    val lockTrigger = mainActivity?.lockTrigger ?: 0
    // 纯代码层优化：自动识别低配机，不设任何用户开关
    val lowEnd = remember { detectLowEnd(context) }
    var accounts by remember { mutableStateOf(AuthStore.load(context)) }
    var showAdd by remember { mutableStateOf(false) }
    var pendingDelete by remember { mutableStateOf<Account?>(null) }
    // 账户页里有没有在开独立子页面（改间隔 + 选类型那一页）
    var subPage by remember { mutableStateOf(false) }
    var showScanner by remember { mutableStateOf(false) }
    var addSeed by remember { mutableStateOf<Account?>(null) }
    var scanError by remember { mutableStateOf<String?>(null) }
    var now by remember { mutableLongStateOf(System.currentTimeMillis()) }

        fun requestUnlock() {
        lockError = null
        val act = mainActivity ?: return
        if (!authAvailable) return
        act.suppressNextStart = true
        promptIdentity(
            activity = act,
            title = S("s044"),
            subtitle = S("s099"),
            onSuccess = { locked = false },
            onFailure = { message -> lockError = message }
        )
    }

    // 从后台回来（不是我们自己弹的验证）就重新上锁
    LaunchedEffect(lockTrigger) {
        if (lockTrigger > 0 && unlockOnLaunch) {
            locked = true
            lockError = null
        }
    }

    // 一锁上就自动弹系统验证
    LaunchedEffect(locked) {
        if (locked && authAvailable) requestUnlock()
    }

    // 前台状态：退到后台就把所有逐帧循环停掉
    var appResumed by remember { mutableStateOf(true) }
    DisposableEffect(Unit) {
        val owner = context.findActivity() as? androidx.lifecycle.LifecycleOwner
        if (owner == null) {
            onDispose { }
        } else {
            val obs = androidx.lifecycle.LifecycleEventObserver { _, _ ->
                appResumed = owner.lifecycle.currentState
                    .isAtLeast(androidx.lifecycle.Lifecycle.State.RESUMED)
            }
            owner.lifecycle.addObserver(obs)
            onDispose { owner.lifecycle.removeObserver(obs) }
        }
    }

    // 只在账户页跑时钟；文案只显示到秒，250ms 一次等于把整页玻璃白重组三遍
    LaunchedEffect(tab, appResumed) {
        if (tab != 0 || !appResumed) return@LaunchedEffect
        while (true) {
            now = System.currentTimeMillis()
            delay(500)
        }
    }

    val view = LocalView.current
    var secureActive by remember { mutableStateOf(false) }

    SideEffect {
        val activity = view.context.findActivity() ?: return@SideEffect
        val window = activity.window

        // 先登记意图，再真正落地，最后把tr("系统窗口上到底有没有这个标记")读回来给界面看，
        // 这样开关是真是假一眼能看出来，而不是靠猜。
        if (activity is MainActivity) {
            activity.wantsSecure = blockShots
        }
        if (blockShots) {
            window.addFlags(WindowManager.LayoutParams.FLAG_SECURE)
        } else {
            window.clearFlags(WindowManager.LayoutParams.FLAG_SECURE)
        }
        val active = (window.attributes.flags and WindowManager.LayoutParams.FLAG_SECURE) != 0
        if (active != secureActive) {
            secureActive = active
        }
        // 再延后一帧读一次：个别 ROM 要等窗口真正 commit 之后标记才出现在 attributes 上
        view.post {
            val again = (window.attributes.flags and WindowManager.LayoutParams.FLAG_SECURE) != 0
            if (again != secureActive) secureActive = again
        }

        val controller = WindowCompat.getInsetsController(window, view)
        controller.isAppearanceLightStatusBars = light
        controller.isAppearanceLightNavigationBars = light
    }

    SideEffect {
        pendingTab = 0
        skipLockOnce = false
    }

    val palette = paletteFor(light)

    CompositionLocalProvider(
        LocalGlassLight provides light,
        LocalPalette provides palette,
        LocalWide provides wide,
        LocalTv provides tv,
        LocalResumed provides appResumed
    ) {
        Box(
            Modifier
                .fillMaxSize()
                .background(if (light) Color(0xFFF4F6FB) else Color(0xFF05070D))
        ) {
            AnimatedBackground(
                Modifier.fillMaxSize().layerBackdrop(backdrop),
                preset,
                customPath = if (bgId == CUSTOM_BG_ID) customBg else null,
                animate = !lowEnd
            )

            CompositionLocalProvider(
                LocalGlassStyle provides GlassStyle(glassBlur, glassCorner, glassOpacity),
                LocalLowEnd provides lowEnd
            ) {
            val pageAlpha = remember { Animatable(1f) }
            LaunchedEffect(tab) {
                pageAlpha.snapTo(0.35f)
                pageAlpha.animateTo(
                    1f,
                    animationSpec = androidx.compose.animation.core.tween(220)
                )
            }

            val pageVisible = !subPage
            androidx.compose.foundation.layout.Box(
                Modifier
                    .fillMaxSize()
                    .graphicsLayer { alpha = pageAlpha.value }
                    .layerBackdrop(pageBackdrop)
            ) {
            when (tab) {
                0 -> AccountsPage(
                    backdrop = backdrop,
                    accounts = accounts,
                    now = now,
                    hideCodes = hideCodes,
                    spaced = spaced,
                    groupSize = groupSize,
                    onCopy = { code -> copyCode(context, code) },
                    onAdd = { showAdd = true },
                    onDeleteRequest = { pendingDelete = it },
                    onSubPage = { subPage = it },
                    onEdit = { updated ->
                        accounts = accounts.map { if (it.id == updated.id) updated else it }
                        AuthStore.save(context, accounts)
                        // 改完立刻把时钟推到“现在”，切类型 / 改周期后
                        // 卡片马上按当前整秒重排，不用等下一次刷新
                        now = System.currentTimeMillis()
                    }
                )

                1 -> BackupPage(
                    backdrop = backdrop,
                    accounts = accounts,
                    onImport = { imported ->
                        val existing = accounts
                            .map { it.issuer to it.account to it.secret }
                            .toSet()
                        val fresh = imported.filter {
                            (it.issuer to it.account to it.secret) !in existing
                        }
                        accounts = accounts + fresh
                        AuthStore.save(context, accounts)
                    }
                )

                2 -> SettingsPage(
                    backdrop = backdrop,
                    bgId = bgId,
                    customBg = customBg,
                    hideCodes = hideCodes,
                    blockShots = blockShots,
                    unlockOnLaunch = unlockOnLaunch,
                    secureActive = secureActive,
                    spaced = spaced,
                    groupSize = groupSize,
                    lang = Lang.of(Settings.language(context)),
                    glassBlur = { glassBlur },
                    glassCorner = { glassCorner },
                    glassOpacity = { glassOpacity },
                    accountCount = accounts.size,
                    onBackground = { id ->
                        bgId = id
                        Settings.setBackground(context, id)
                        if (!presetOf(id).light) lastDarkBg = id
                    },
                    onCustomBg = { path ->
                        customBg = path
                        bgId = CUSTOM_BG_ID
                        Settings.setBackground(context, CUSTOM_BG_ID)
                    },
                    onHideCodes = { hideCodes = it; Settings.setHideCodes(context, it) },
                    onBlockShots = { blockShots = it; Settings.setBlockShots(context, it) },
                    onUnlockOnLaunch = {
                        unlockOnLaunch = it
                        Settings.setUnlockOnLaunch(context, it)
                    },
                    onSpaced = { spaced = it; Settings.setSpacedCodes(context, it) },
                    onGroupSize = {
                        groupSize = it
                        Settings.setCodeGroup(context, it)
                    },
                    onLanguage = { picked ->
                        Settings.setLanguage(context, picked.code)
                        Loc.current = picked
                        // 界面文字散在整棵树的各处，只改状态会留下几处旧文案；
                        // 和系统改语言一样整页重建，顺带停在设置页、不重复过锁
                        pendingTab = 2
                        skipLockOnce = !locked
                        mainActivity?.recreate()
                    },
                    onGlassBlur = { glassBlur = it },
                    onGlassCorner = { glassCorner = it },
                    onGlassOpacity = { glassOpacity = it },
                    // 拖动过程中只改内存状态，松手才落盘，免得每帧写一次文件
                    onGlassCommit = {
                        Settings.setGlassBlur(context, glassBlur)
                        Settings.setGlassCorner(context, glassCorner)
                        Settings.setGlassOpacity(context, glassOpacity)
                    },
                    onAdd = { showAdd = true }
                )

                else -> AboutPage(backdrop)
            }
            }
            }

            if (!subPage) ThemeSwitch(
                backdrop = backdrop,
                light = light,
                onToggle = {
                    val target = if (light) lastDarkBg else 4
                    bgId = target
                    Settings.setBackground(context, target)
                },
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .statusBarsPadding()
                    .padding(top = 16.dp, end = 16.dp)
            )

            // 底栏固定成白色玻璃：不管页面是深色底还是浅色底，这里都按浅色玻璃渲染
            androidx.compose.runtime.CompositionLocalProvider(LocalGlassLight provides true) {
            if (!subPage) LiquidBottomTabs(
                selectedTabIndex = { tabTarget },
                // 拖到哪一页，蓝色高亮和页面内容一起跟过去，不能只切内容
                onTabSelected = {
                    tabTarget = it
                    tab = it
                },
                backdrop = rememberCombinedBackdrop(backdrop, pageBackdrop),
                tabsCount = 4,
                tapTick = tabTick,
                // 白色白膜 50%：按你要的“百分之五十就够了”，再高就发死
                containerColorOverride = Color.White.copy(0.5f),
                // 拖拽流畅度：模糊半径跟随“模糊”滑块（拉到 0 就完全不糊）
                // 色散折射要留着，气泡才会把背后的颜色拆出来；折射半径折中在 20dp
                blurRadiusDp = glassBlur,
                lensRadiusDp = 20f,
                chromaticAberration = true,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .navigationBarsPadding()
                    .padding(horizontal = 18.dp, vertical = 16.dp)
            ) {
                TabItem(0, tabTarget, S("s100")) { tabTarget = it; tabTick++ }
                TabItem(1, tabTarget, S("s065")) { tabTarget = it; tabTick++ }
                TabItem(2, tabTarget, S("s101")) { tabTarget = it; tabTick++ }
                TabItem(3, tabTarget, S("s102")) { tabTarget = it; tabTick++ }
            }
            }

            AddAccountDialog(
                backdrop = backdrop,
                visible = showAdd,
                seed = addSeed,
                onRequestCamera = {
                    showAdd = false
                    showScanner = true
                },
                onDismiss = { showAdd = false; addSeed = null },
                onConfirm = { account ->
                    accounts = accounts + account
                    AuthStore.save(context, accounts)
                    showAdd = false
                    addSeed = null
                }
            )

            CameraScannerDialog(
                backdrop = backdrop,
                visible = showScanner,
                onDismiss = { showScanner = false },
                onResult = { text ->
                    val parsed = parseOtpAuth(text, System.currentTimeMillis())
                    showScanner = false
                    if (parsed == null) {
                        scanError = S("s103")
                    } else {
                        addSeed = parsed
                        showAdd = true
                    }
                }
            )

            scanError?.let { text ->
                GlassDialogFrame(backdrop, true, onDismiss = { scanError = null }) {
                    val p = LocalPalette.current
                    BasicText(
                        S("s104"),
                        style = TextStyle(color = p.title, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
                    )
                    Spacer(Modifier.height(8.dp))
                    BasicText(text, style = TextStyle(color = p.body, fontSize = 14.sp, lineHeight = 21.sp))
                    Spacer(Modifier.height(14.dp))
                    LiquidButton(
                        onClick = { scanError = null },
                        backdrop = backdrop,
                        tint = Color(0xFF0A84FF),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        BasicText(S("s087"), style = TextStyle(color = Color.White, fontSize = 14.sp))
                    }
                }
            }

            DeleteDialog(
                backdrop = backdrop,
                account = pendingDelete,
                onDismiss = { pendingDelete = null },
                onConfirm = {
                    val target = pendingDelete
                    if (target != null) {
                        accounts = accounts.filterNot { it.id == target.id }
                        AuthStore.save(context, accounts)
                    }
                    pendingDelete = null
                }
            )

            // 锁在最上层，盖住所有页面和弹窗
            if (locked) {
                LockGate(
                    backdrop = backdrop,
                    error = lockError,
                    authAvailable = authAvailable,
                    onVerify = { requestUnlock() },
                    onSkip = { locked = false },
                    onQuit = { mainActivity?.finish() }
                )
            }
        }
    }
}

@Composable
private fun RowScope.TabItem(
    index: Int,
    selected: Int,
    label: String,
    onSelect: (Int) -> Unit
) {
    val p = LocalPalette.current
    LiquidBottomTab({ onSelect(index) }) {
        val icon = when (index) {
            0 -> TabIcons.Person
            1 -> TabIcons.Shield
            2 -> TabIcons.Gear
            else -> TabIcons.Info
        }
        Image(
            painter = androidx.compose.ui.graphics.vector.rememberVectorPainter(icon),
            contentDescription = label,
            colorFilter = androidx.compose.ui.graphics.ColorFilter.tint(
                // 底栏现在是白玻璃，未选中也必须是深色，否则白底白字看不见
                if (selected == index) Color(0xFF0A84FF) else Color(0xFF41464F)
            ),
            modifier = Modifier.size(23.dp)
        )
        BasicText(
            label,
            style = TextStyle(
                color = if (selected == index) Color(0xFF0A84FF) else Color(0xFF41464F),
                fontSize = 11.sp
            )
        )
    }
}