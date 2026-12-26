package com.db.glassauth

import android.content.Context
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager

/**
 * 验证码倒计时的震动提示。
 *
 * - 剩 3、2、1 秒：轻微一下（振幅调得很低，只想让你有感觉，不想吵人）
 * - 刷新那一秒：重重一下
 *
 * 只在界面在前台时震，锁屏/切后台不震。
 */
internal object Haptics {

    /** 应用是否在前台，由 MainActivity 维护 */
    @Volatile
    var foreground: Boolean = false

    private fun vibrator(context: Context): Vibrator? = try {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            val vm = context.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as? VibratorManager
            vm?.defaultVibrator
        } else {
            @Suppress("DEPRECATION")
            context.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
        }
    } catch (t: Throwable) {
        null
    }

    private fun fire(context: Context, ms: Long, amplitude: Int) {
        if (!foreground) return
        val v = vibrator(context) ?: return
        if (!v.hasVibrator()) return
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                v.vibrate(VibrationEffect.createOneShot(ms, amplitude.coerceIn(1, 255)))
            } else {
                @Suppress("DEPRECATION")
                v.vibrate(ms)
            }
        } catch (t: Throwable) {
            // 没有震动马达 / 系统禁用了震动，就静默跳过
        }
    }

    /** 剩 3、2、1 秒：极轻，12ms、振幅 45（约 18%） */
    fun tick(context: Context) = fire(context, 12L, 45)

    /** 刷新那一秒：明显一下，55ms、满振幅 */
    fun refresh(context: Context) = fire(context, 55L, 255)
}