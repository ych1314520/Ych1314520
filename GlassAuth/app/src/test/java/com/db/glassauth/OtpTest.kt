package com.db.glassauth

import org.junit.Assert.assertEquals
import org.junit.Test

/**
 * 出码算法的固定测试集：期望值由独立的 Python 参考实现算出
 * （HOTP 用 RFC 4226 官方向量，Yandex 按 randomroot/yandexotp + Stratum 两套实现复算，
 *  mOTP 按 python-mOTP / motp.sourceforge.net 的 otpverify 公式）。
 * 只测纯函数，不碰 Android Context。
 */
class OtpTest {

    private val rfcSecret = "GEZDGNBVGY3TQOJQGEZDGNBVGY3TQOJQ" // "12345678901234567890"
    private val secret = "JBSWY3DPEHPK3PXPJBSWY3DP"
    private val t = 1_700_000_000_000L // 2023-11-15T06:13:20Z

    @Test
    fun hotpRfc4226() {
        val expect = listOf("755224", "287082", "359152", "969429", "338314", "254676")
        expect.forEachIndexed { counter, code ->
            assertEquals(code, hotpCode(rfcSecret, counter.toLong(), 6, ALG_SHA1))
        }
    }

    @Test
    fun totpRfc6238() {
        // RFC 6238 官方向量：T=59s，8 位，SHA-1
        assertEquals("94287082", totpCode(rfcSecret, 59_000L, 8, 30, ALG_SHA1))
        assertEquals("287082", totpCode(rfcSecret, 59_000L, 6, 30, ALG_SHA1))
    }

    @Test
    fun steamGuard() {
        assertEquals("VJCVF", steamCode(secret, t, 30))
    }

    @Test
    fun yandex() {
        assertEquals("kziywunh", yandexCode(secret, "1234", t))
    }

    @Test
    fun motp() {
        assertEquals("05AAE5", motpCode("0123456789abcdef", "1234", t))
    }

    @Test
    fun dispatchByType() {
        assertEquals("287082", codeFor(Account(1, "a", "b", rfcSecret, 6, 30), 59_000L))
        assertEquals(
            "755224",
            codeFor(Account(2, "a", "b", rfcSecret, 6, 30, TYPE_HOTP), t)
        )
        assertEquals(
            "kziywunh",
            codeFor(Account(3, "a", "b", secret, 8, 30, TYPE_YANDEX, ALG_SHA256, 0, "1234"), t)
        )
        assertEquals(
            "05AAE5",
            codeFor(Account(4, "a", "b", "0123456789abcdef", 6, 10, TYPE_MOTP, ALG_SHA1, 0, "1234"), t)
        )
    }
}
