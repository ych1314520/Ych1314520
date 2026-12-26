package com.db.glassauth

import android.content.Context
import android.content.pm.PackageManager
import android.content.res.Configuration
import javax.crypto.Mac
import javax.crypto.spec.SecretKeySpec

internal data class Account(
    val id: Long,
    val issuer: String,
    val account: String,
    val secret: String,
    val digits: Int = 6,
    val period: Int = 30,
    /** totp / steam / hotp / yandex / motp，见下面的 TYPE_ 常量 */
    val type: String = TYPE_TOTP,
    /** SHA1 / SHA256 / SHA512，对 totp、hotp 有效；Steam 固定 SHA1，Yandex 固定 SHA256，MOTP 用 MD5 */
    val algorithm: String = ALG_SHA1,
    /** 只有 HOTP 用：计数器，每点一次「下一个」加一 */
    val counter: Long = 0,
    /** 只有 Yandex / MOTP 用：算码时必须掺进去的 PIN */
    val pin: String = ""
) {
    val isSteam: Boolean get() = type == TYPE_STEAM
    val isHotp: Boolean get() = type == TYPE_HOTP
    val isYandex: Boolean get() = type == TYPE_YANDEX
    val isMotp: Boolean get() = type == TYPE_MOTP
    /** 自研的「字符」类型：0-9 + A-Z + a-z + 特殊符号 */
    val isChars: Boolean get() = type == TYPE_CHARS
    /** 有没有倒计时（HOTP 没有，靠计数器推进） */
    val isTimed: Boolean get() = !isHotp
}

internal const val TYPE_TOTP = "totp"
internal const val TYPE_STEAM = "steam"
internal const val TYPE_HOTP = "hotp"
internal const val TYPE_YANDEX = "yandex"
internal const val TYPE_MOTP = "motp"
internal const val TYPE_CHARS = "chars"

internal const val ALG_SHA1 = "SHA1"
internal const val ALG_SHA256 = "SHA256"
internal const val ALG_SHA512 = "SHA512"

internal val KNOWN_TYPES = setOf(TYPE_TOTP, TYPE_STEAM, TYPE_HOTP, TYPE_YANDEX, TYPE_MOTP, TYPE_CHARS)

/** 添加 / 切换类型时的顺序，跟 Aegis 的类型下拉一致 */
internal val ALL_TYPES =
    listOf(TYPE_TOTP, TYPE_HOTP, TYPE_STEAM, TYPE_YANDEX, TYPE_MOTP, TYPE_CHARS)

/** 每种类型固定下来的参数：切换类型时按这个归位 */
internal fun defaultsOf(type: String): Triple<Int, Int, String> = when (type) {
    TYPE_STEAM -> Triple(5, 30, ALG_SHA1)
    TYPE_YANDEX -> Triple(8, 30, ALG_SHA256)
    TYPE_MOTP -> Triple(6, 10, ALG_SHA1)
    TYPE_CHARS -> Triple(8, 30, ALG_SHA1)
    else -> Triple(6, 30, ALG_SHA1)
}

/** 类型徽标上的字（不翻译，都是专有名词） */
internal fun typeTag(type: String): String = when (type) {
    TYPE_STEAM -> "STEAM"
    TYPE_HOTP -> "HOTP"
    TYPE_YANDEX -> "YANDEX"
    TYPE_MOTP -> "MOTP"
    TYPE_CHARS -> "CHARS"
    else -> ""
}

internal fun macOf(algorithm: String): String = when (algorithm) {
    ALG_SHA256 -> "HmacSHA256"
    ALG_SHA512 -> "HmacSHA512"
    else -> "HmacSHA1"
}

/** 给界面和导出用：SHA1 / SHA-256 这种写法 */
internal fun algLabel(algorithm: String): String = when (algorithm) {
    ALG_SHA256 -> "SHA-256"
    ALG_SHA512 -> "SHA-512"
    else -> "SHA-1"
}

/* ---------------------------------- TOTP (RFC 6238) ---------------------------------- */

private const val BASE32 = "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567"

internal fun base32Decode(input: String): ByteArray {
    val cleaned = input.trim().replace(" ", "").replace("=", "").replace("-", "").uppercase()
    var buffer = 0
    var bits = 0
    val out = ArrayList<Byte>(cleaned.length * 5 / 8)
    for (c in cleaned) {
        val value = BASE32.indexOf(c)
        if (value < 0) continue
        buffer = (buffer shl 5) or value
        bits += 5
        if (bits >= 8) {
            out.add(((buffer shr (bits - 8)) and 0xFF).toByte())
            bits -= 8
        }
    }
    return out.toByteArray()
}

internal fun isBase32(input: String): Boolean {
    val cleaned = input.trim().replace(" ", "").replace("=", "").uppercase()
    return cleaned.isNotEmpty() && cleaned.all { BASE32.indexOf(it) >= 0 } && cleaned.length >= 8
}

/** 8 字节大端计数器（RFC 4226 的 C 值） */
private fun counterBytes(counter: Long): ByteArray =
    ByteArray(8) { index -> (counter ushr (56 - 8 * index)).toByte() }

private fun hmacDigest(key: ByteArray, counter: Long, algorithm: String): ByteArray {
    val macName = macOf(algorithm)
    val mac = Mac.getInstance(macName)
    mac.init(SecretKeySpec(key, macName))
    return mac.doFinal(counterBytes(counter))
}

/** RFC 4226 动态截断，取 31 位整数（最多 10 位十进制） */
private fun truncate(hash: ByteArray): Int {
    val offset = hash[hash.size - 1].toInt() and 0x0F
    return ((hash[offset].toInt() and 0x7F) shl 24) or
        ((hash[offset + 1].toInt() and 0xFF) shl 16) or
        ((hash[offset + 2].toInt() and 0xFF) shl 8) or
        (hash[offset + 3].toInt() and 0xFF)
}

/** 取 63 位（Yandex 的 26^8 超出 Int，必须用 Long） */
private fun truncate64(hash: ByteArray): Long {
    val offset = hash[hash.size - 1].toInt() and 0x0F
    var value = 0L
    for (i in 0 until 8) value = (value shl 8) or (hash[offset + i].toLong() and 0xFF)
    return value and Long.MAX_VALUE
}

internal fun totpCode(
    secret: String,
    timeMillis: Long,
    digits: Int = 6,
    period: Int = 30,
    algorithm: String = ALG_SHA1
): String {
    val key = base32Decode(secret)
    if (key.isEmpty()) return "-".repeat(digits)
    return digitsCode(truncate(hmacDigest(key, timeMillis / 1000 / period, algorithm)), digits)
}

/** HOTP（RFC 4226）：同样的截断，只是计数器由用户点「下一个」手动推 */
internal fun hotpCode(
    secret: String,
    counter: Long,
    digits: Int = 6,
    algorithm: String = ALG_SHA1
): String {
    val key = base32Decode(secret)
    if (key.isEmpty()) return "-".repeat(digits)
    return digitsCode(truncate(hmacDigest(key, counter, algorithm)), digits)
}

private fun digitsCode(binary: Int, digits: Int): String {
    val mod = when (digits) {
        8 -> 100_000_000L
        7 -> 10_000_000L
        else -> 1_000_000L
    }
    return (binary % mod).toString().padStart(digits, '0')
}

/* ---------------------------------- Steam Guard ---------------------------------- */

/** Steam 用的字母表，故意去掉了容易看错的 0/1/A/E/I/L/O/S/Z */
private const val STEAM_ALPHABET = "23456789BCDFGHJKMNPQRTVWXY"

/**
 * Steam Guard 验证码：和 TOTP 同一套 HMAC-SHA1，但只取 5 位、按 26 进制映射到字母表。
 * 同样是 30 秒一换。算法来自 Steam 客户端的公开实现（SteamKit / steamguard-cli）。
 */
internal fun steamCode(secret: String, timeMillis: Long, period: Int = 30): String {
    val key = base32Decode(secret)
    if (key.isEmpty()) return "-----"
    var binary = truncate(hmacDigest(key, timeMillis / 1000 / period, ALG_SHA1))
    val sb = StringBuilder(5)
    repeat(5) {
        sb.append(STEAM_ALPHABET[binary % STEAM_ALPHABET.length])
        binary /= STEAM_ALPHABET.length
    }
    return sb.toString()
}

/* ---------------------------------- Yandex ---------------------------------- */

/**
 * Yandex 二次验证（Yandex.Key / yaotp）：不是普通 TOTP。
 * 1) 密钥取 base32 解出来的前 16 字节（不足则用现有的）；
 * 2) key = SHA-256(PIN 的 UTF-8 字节 ‖ 这 16 字节)，若首字节为 0 则去掉这一字节；
 * 3) 用这个 key 做 HMAC-SHA256，C 值 = 当前时间 / 30；
 * 4) 动态截断后取 63 位，对 26^8 取模，按 26 进制映射成 8 个小写字母（a..z）。
 * 依据：randomroot/yandexotp 与 Stratum 两个独立实现完全一致，30 秒一换、固定 8 位。
 */
internal fun yandexCode(secret: String, pin: String, timeMillis: Long): String {
    val base = base32Decode(secret)
    if (base.isEmpty()) return "-".repeat(8)
    val body = if (base.size >= 16) base.copyOf(16) else base
    val combined = pin.toByteArray(Charsets.UTF_8) + body
    var key = java.security.MessageDigest.getInstance("SHA-256").digest(combined)
    // 首字节为 0 时丢掉：两个参考实现里都这么写（key 少一字节不影响 HMAC 结果长度）
    if (key.isNotEmpty() && key[0] == 0.toByte()) key = key.copyOfRange(1, key.size)
    val material = truncate64(hmacDigest(key, timeMillis / 1000 / 30, ALG_SHA256))
    var value = material % 208_827_064_576L // 26^8
    val chars = CharArray(8)
    for (i in 7 downTo 0) {
        chars[i] = ('a' + (value % 26).toInt())
        value /= 26
    }
    return String(chars)
}

/* ---------------------------------- mOTP ---------------------------------- */

/**
 * mOTP（Mobile-OTP）：code = MD5(十进制计数 ‖ 密钥 ‖ PIN) 的十六进制前 6 位，
 * 计数 = Unix 秒 / 10，也就是 10 秒一换。密钥与 PIN 都按原样拼字符串。
 * 依据：python-mOTP 与 motp.sourceforge.net 的 otpverify 脚本。
 */
internal fun motpCode(secret: String, pin: String, timeMillis: Long): String {
    val counter = timeMillis / 1000 / 10
    val md = java.security.MessageDigest.getInstance("MD5")
    val digest = md.digest((counter.toString() + secret + pin).toByteArray(Charsets.UTF_8))
    return digest.joinToString("") { "%02x".format(it) }.take(6).uppercase()
}

/* ---------------------------------- 字符（自研） ---------------------------------- */

/**
 * 自研的「字符」类型：和 TOTP 同一套 HMAC + 周期，但结果不是十进制数字，
 * 而是把哈希按下面这张表映射成大小写字母、数字和特殊符号。
 * —— 这是本 App 自己定的规则，不是任何标准 OTP，跟别的验证器不通用。
 */
private const val CHARSET =
    "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz" +
        "!@#$%^&*()-_=+[]{}<>?/~|"

internal fun charsCode(
    secret: String,
    timeMillis: Long,
    length: Int = 8,
    period: Int = 30,
    algorithm: String = ALG_SHA1
): String {
    val key = base32Decode(secret)
    if (key.isEmpty()) return "-".repeat(length)
    var block = hmacDigest(key, timeMillis / 1000 / period, algorithm)
    val size = CHARSET.length
    // 拒绝采样：只收 b < limit 的字节，免得取模把前面几个字符的概率放大
    val limit = 256 - (256 % size)
    val sb = StringBuilder(length)
    var index = 0
    var guard = 0
    while (sb.length < length && guard < 16) {
        if (index >= block.size) {
            // 一块哈希不够用就再压一层，保证一定能凑满
            block = java.security.MessageDigest.getInstance("SHA-256").digest(block)
            index = 0
            guard++
        }
        val b = block[index++].toInt() and 0xFF
        if (b < limit) sb.append(CHARSET[b % size])
    }
    while (sb.length < length) sb.append(CHARSET[0])
    return sb.toString()
}

/** 统一入口：按账户类型出码，避免各处各写一遍 if */
internal fun codeFor(account: Account, timeMillis: Long): String = when (account.type) {
    TYPE_STEAM -> steamCode(account.secret, timeMillis, account.period)
    TYPE_HOTP -> hotpCode(account.secret, account.counter, account.digits, account.algorithm)
    TYPE_YANDEX -> yandexCode(account.secret, account.pin, timeMillis)
    TYPE_MOTP -> motpCode(account.secret, account.pin, timeMillis)
    TYPE_CHARS -> charsCode(
        account.secret, timeMillis, account.digits, account.period, account.algorithm
    )
    else -> totpCode(account.secret, timeMillis, account.digits, account.period, account.algorithm)
}

/** 卡片上显示几位 */
internal val Account.codeLength: Int get() = when (type) {
    TYPE_STEAM -> 5
    TYPE_YANDEX -> 8
    else -> digits
}

/* ---------------------------------- otpauth:// 解析 ---------------------------------- */

internal fun parseOtpAuth(uri: String, id: Long): Account? {
    val trimmed = uri.trim()
    val isSteam = trimmed.startsWith("otpauth://steam/", ignoreCase = true)
    val isTotp = trimmed.startsWith("otpauth://totp/", ignoreCase = true)
    val isHotp = trimmed.startsWith("otpauth://hotp/", ignoreCase = true)
    val isYandex = trimmed.startsWith("otpauth://yandex/", ignoreCase = true) ||
        trimmed.startsWith("otpauth://yaotp/", ignoreCase = true)
    val isMotp = trimmed.startsWith("otpauth://motp/", ignoreCase = true)
    val isChars = trimmed.startsWith("otpauth://chars/", ignoreCase = true)
    if (!isTotp && !isSteam && !isHotp && !isYandex && !isMotp && !isChars) return null
    val body = when {
        isSteam -> trimmed.substringAfter("otpauth://steam/", "")
        isHotp -> trimmed.substringAfter("otpauth://hotp/", "")
        isYandex -> trimmed.substringAfter("otpauth://", "").substringAfter("/", "")
        isMotp -> trimmed.substringAfter("otpauth://motp/", "")
        isChars -> trimmed.substringAfter("otpauth://chars/", "")
        else -> trimmed.substringAfter("otpauth://totp/", "")
    }
    val label = body.substringBefore("?").let {
        runCatching { java.net.URLDecoder.decode(it, "UTF-8") }.getOrDefault(it)
    }
    val query = body.substringAfter("?", "")
        .split("&")
        .mapNotNull { part ->
            val k = part.substringBefore("=", "")
            val v = part.substringAfter("=", "")
            if (k.isEmpty()) null else k to runCatching {
                java.net.URLDecoder.decode(v, "UTF-8")
            }.getOrDefault(v)
        }
        .toMap()

    val secret = query["secret"]?.replace(" ", "") ?: return null
    // MOTP 的密钥是 16 位十六进制，不在 base32 字母表里（0/1/8/9 都不是），所以单独放行
    if (!isMotp && !isBase32(secret)) return null
    val issuerFromQuery = query["issuer"]?.takeIf { it.isNotBlank() }
    val labelIssuer = label.substringBefore(":").takeIf { label.contains(":") && it.isNotBlank() }
    val labelAccount = if (label.contains(":")) label.substringAfter(":") else label
    val issuer = issuerFromQuery ?: labelIssuer ?: S("s010")
    val algorithm = when (query["algorithm"]?.uppercase()) {
        "SHA256" -> ALG_SHA256
        "SHA512" -> ALG_SHA512
        else -> ALG_SHA1
    }
    // 位数只认 6 和 8（RFC 4226 允许 6-8，但实际服务端几乎只用这两种）
    val digits = (query["digits"]?.toIntOrNull() ?: 6).let {
        if (it == 8) 8 else if (it in 6..7) 6 else 6
    }
    val period = query["period"]?.toIntOrNull() ?: 30
    val counter = query["counter"]?.toLongOrNull() ?: 0L
    // Steam 导出的链接常写成 otpauth://totp/Steam:xxx?secret=..&issuer=Steam，
    // 所以 issuer 里带 Steam 或 label 前缀是 Steam，也按 Steam 处理
    val steamish = isSteam ||
        issuer.contains("steam", ignoreCase = true) ||
        labelIssuer?.contains("steam", ignoreCase = true) == true
    return Account(
        id = id,
        issuer = issuer,
        account = labelAccount.ifBlank { S("s011") },
        secret = if (isMotp) secret.uppercase() else secret.uppercase(),
        digits = when {
            steamish -> 5
            isYandex -> 8
            isMotp -> 6
            isChars -> if (digits == 6) 6 else 8
            else -> digits
        },
        period = when {
            isYandex -> 30
            isMotp -> 10
            else -> period
        },
        type = when {
            steamish -> TYPE_STEAM
            isHotp -> TYPE_HOTP
            isYandex -> TYPE_YANDEX
            isMotp -> TYPE_MOTP
            isChars -> TYPE_CHARS
            else -> TYPE_TOTP
        },
        algorithm = when {
            steamish -> ALG_SHA1
            isYandex -> ALG_SHA256
            else -> algorithm
        },
        counter = if (isHotp) counter else 0L,
        pin = query["pin"].orEmpty()
    )
}

/* ---------------------------------- 本地存储 ---------------------------------- */

internal object AuthStore {
    private const val PREFS = "glass_auth_accounts"
    private const val KEY = "list"
    private const val SEP = "\u0001"
    fun load(context: Context): List<Account> {
        val raw = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getString(KEY, "") ?: ""
        if (raw.isBlank()) return emptyList()
        return raw.split("\n").mapNotNull { line ->
            val parts = line.split(SEP)
            if (parts.size < 4) return@mapNotNull null
            runCatching {
                Account(
                    id = parts[0].toLong(),
                    issuer = parts[1],
                    account = parts[2],
                    secret = parts[3],
                    digits = parts.getOrNull(4)?.toIntOrNull() ?: 6,
                    period = parts.getOrNull(5)?.toIntOrNull() ?: 30,
                    type = parts.getOrNull(6)?.takeIf { it in KNOWN_TYPES } ?: TYPE_TOTP,
                    algorithm = parts.getOrNull(7)?.takeIf {
                        it == ALG_SHA256 || it == ALG_SHA512
                    } ?: ALG_SHA1,
                    // 老数据没有这两个字段，直接回落成 0 / 空 PIN
                    counter = parts.getOrNull(8)?.toLongOrNull() ?: 0L,
                    pin = parts.getOrNull(9) ?: ""
                )
            }.getOrNull()
        }
    }

    fun save(context: Context, list: List<Account>) {
        val text = list.joinToString("\n") { a ->
            // PIN 里可能会有分隔符，落盘前换成空格（PIN 是数字，本来就碰不到）
            listOf(
                a.id, a.issuer, a.account, a.secret, a.digits, a.period, a.type, a.algorithm,
                a.counter, a.pin.replace(SEP, " ")
            ).joinToString(SEP)
        }
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY, text)
            .apply()
    }
}

/* ---------------------------------- Demo 预置账号 ---------------------------------- */

/**
 * 只有 demo 包（applicationId = com.db.glassdemo）第一次启动时会种一个测试账号。
 * 密钥是随机生成的，谁也用不了，纯粹让界面有东西可点、可改刷新间隔。
 */
internal fun seedDemoAccount(context: Context) {
    if (BuildConfig.APPLICATION_ID != "com.db.glassdemo") return
    val flag = context.getSharedPreferences("glass_auth_demo", Context.MODE_PRIVATE)
    if (flag.getBoolean("seeded", false)) return
    if (AuthStore.load(context).isEmpty()) {
        val secret = randomBase32(32)
        AuthStore.save(
            context,
            listOf(Account(System.currentTimeMillis(), "测试", "demo@local", secret, 6, 30))
        )
    }
    flag.edit().putBoolean("seeded", true).apply()
}

private fun randomBase32(length: Int): String {
    val bytes = ByteArray(length)
    java.security.SecureRandom().nextBytes(bytes)
    return buildString { bytes.forEach { append(BASE32[(it.toInt() and 0xFF) % 32]) } }
}

/* ---------------------------------- 设置项 ---------------------------------- */

internal object Settings {
    private const val PREFS = "glass_auth_settings"

    private fun prefs(context: Context) =
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)

    fun smoothMode(context: Context) = prefs(context).getBoolean("smooth_mode", false)
    fun setSmoothMode(context: Context, v: Boolean) =
        prefs(context).edit().putBoolean("smooth_mode", v).apply()

    fun glassBlur(context: Context) = prefs(context).getFloat("glass_blur", 14f)
    fun setGlassBlur(context: Context, v: Float) =
        prefs(context).edit().putFloat("glass_blur", v).apply()

    fun glassCorner(context: Context) = prefs(context).getInt("glass_corner", 26)
    fun setGlassCorner(context: Context, v: Int) =
        prefs(context).edit().putInt("glass_corner", v).apply()

    fun glassOpacity(context: Context) = prefs(context).getFloat("glass_opacity", 1f)
    fun setGlassOpacity(context: Context, v: Float) =
        prefs(context).edit().putFloat("glass_opacity", v).apply()

    fun background(context: Context): Int {
        val v = prefs(context).getInt("bg", 0)
        // 插进 HarmonyOS 之后，老编号 9/10（雪原 / 纯黑）往后挪了一位
        return if (v == 9 || v == 10) v + 1 else v
    }
    fun setBackground(context: Context, value: Int) =
        prefs(context).edit().putInt("bg", value).apply()

    fun language(context: Context): String = prefs(context).getString("lang", "zh") ?: "zh"
    fun setLanguage(context: Context, code: String) =
        prefs(context).edit().putString("lang", code).apply()

    fun isLight(context: Context) = prefs(context).getBoolean("light", false)
    fun setLight(context: Context, value: Boolean) =
        prefs(context).edit().putBoolean("light", value).apply()

    fun hideCodes(context: Context) = prefs(context).getBoolean("hide_codes", false)
    fun setHideCodes(context: Context, value: Boolean) =
        prefs(context).edit().putBoolean("hide_codes", value).apply()

    fun blockShots(context: Context) = prefs(context).getBoolean("block_shots", false)
    fun setBlockShots(context: Context, value: Boolean) =
        prefs(context).edit().putBoolean("block_shots", value).apply()

    fun unlockOnLaunch(context: Context) = prefs(context).getBoolean("unlock_launch", true)
    fun setUnlockOnLaunch(context: Context, value: Boolean) =
        prefs(context).edit().putBoolean("unlock_launch", value).apply()

    /** 验证码每几位断开一次：2 / 3 / 4，默认 3 */
    fun codeGroup(context: Context): Int = prefs(context).getInt("code_group", 3).let {
        if (it in 2..4) it else 3
    }
    fun setCodeGroup(context: Context, value: Int) =
        prefs(context).edit().putInt("code_group", value.coerceIn(2, 4)).apply()

    fun spacedCodes(context: Context) = prefs(context).getBoolean("spaced_codes", true)
    fun setSpacedCodes(context: Context, value: Boolean) =
        prefs(context).edit().putBoolean("spaced_codes", value).apply()
}

/** 电视（Android TV / 投影盒子）：优先看 leanback 特性，再看 uiMode */
internal fun isTelevision(context: Context): Boolean {
    val pm = context.packageManager
    if (pm.hasSystemFeature(PackageManager.FEATURE_LEANBACK)) return true
    val mode = context.resources.configuration.uiMode and Configuration.UI_MODE_TYPE_MASK
    return mode == Configuration.UI_MODE_TYPE_TELEVISION
}
