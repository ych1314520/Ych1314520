package com.db.glassauth

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Matrix
import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import com.google.zxing.BarcodeFormat
import com.google.zxing.BinaryBitmap
import com.google.zxing.DecodeHintType
import com.google.zxing.EncodeHintType
import com.google.zxing.MultiFormatReader
import com.google.zxing.MultiFormatWriter
import com.google.zxing.RGBLuminanceSource
import com.google.zxing.common.GlobalHistogramBinarizer
import com.google.zxing.common.HybridBinarizer
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel
import java.net.URLEncoder

/* ---------------------------------- 生成 ---------------------------------- */

internal fun encodeQrBitmap(text: String, size: Int = 720): Bitmap? {
    return runCatching {
        val hints = mapOf(
            EncodeHintType.MARGIN to 1,
            EncodeHintType.CHARACTER_SET to "UTF-8",
            EncodeHintType.ERROR_CORRECTION to ErrorCorrectionLevel.M
        )
        val matrix = MultiFormatWriter().encode(text, BarcodeFormat.QR_CODE, size, size, hints)
        val pixels = IntArray(matrix.width * matrix.height)
        for (y in 0 until matrix.height) {
            for (x in 0 until matrix.width) {
                pixels[y * matrix.width + x] = if (matrix.get(x, y)) 0xFF000000.toInt() else 0xFFFFFFFF.toInt()
            }
        }
        Bitmap.createBitmap(pixels, matrix.width, matrix.height, Bitmap.Config.ARGB_8888)
    }.getOrNull()
}

/**
 * 普通账户出 otpauth://totp/...（Google / Microsoft / 1Password 都认）；
 * Steam 账户出 otpauth://steam/...——这是本应用自己的写法，
 * 因为 Steam 码本来就不是 6 位数字，写成 totp 会被别的验证器当成数字码扫进去。
 */
internal fun otpAuthUri(account: Account): String {
    fun enc(s: String) = URLEncoder.encode(s, "UTF-8").replace("+", "%20")
    val label = "${enc(account.issuer)}:${enc(account.account)}"
    return buildString {
        append(
            when (account.type) {
                TYPE_STEAM -> "otpauth://steam/"
                TYPE_HOTP -> "otpauth://hotp/"
                TYPE_YANDEX -> "otpauth://yandex/"
                TYPE_MOTP -> "otpauth://motp/"
                TYPE_CHARS -> "otpauth://chars/"
                else -> "otpauth://totp/"
            }
        )
        append(label)
        append("?secret=")
        append(account.secret)
        append("&issuer=")
        append(enc(account.issuer))
        if (account.isTimed) {
            append("&period=")
            append(account.period)
        }
        // Steam 只认自己的 5 位算法，位数和哈希都不用写
        if (!account.isSteam) {
            if (account.isHotp) {
                append("&counter=")
                append(account.counter)
            }
            append("&digits=")
            append(account.digits)
            append("&algorithm=")
            append(account.algorithm)
        }
        // Yandex / MOTP 没 PIN 就算不出码，链接里带上才能在本应用之间自洽地来回倒
        if (account.pin.isNotEmpty()) {
            append("&pin=")
            append(enc(account.pin))
        }
    }
}

@Composable
internal fun QrImage(content: String, sizeDp: Int = 210) {
    val bitmap = remember(content) { encodeQrBitmap(content) }
    // 二维码必须有纯白底，否则很多扫码器识别不了
    Box(
        Modifier
            .size(sizeDp.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(Color.White)
            .padding(10.dp)
    ) {
        if (bitmap != null) {
            Image(
                bitmap = bitmap.asImageBitmap(),
                contentDescription = S("s105"),
                contentScale = ContentScale.Fit,
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}

/* ---------------------------------- 识别 ---------------------------------- */

private fun loadSampledBitmap(context: Context, uri: Uri, maxSide: Int = 1800): Bitmap? {
    val resolver = context.contentResolver
    val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
    runCatching { resolver.openInputStream(uri)?.use { BitmapFactory.decodeStream(it, null, bounds) } }
    var sample = 1
    while (maxOf(bounds.outWidth, bounds.outHeight) / sample > maxSide) sample *= 2
    val opts = BitmapFactory.Options().apply { inSampleSize = sample }
    return runCatching {
        resolver.openInputStream(uri)?.use { BitmapFactory.decodeStream(it, null, opts) }
    }.getOrNull()
}

private fun rotate(bitmap: Bitmap, degrees: Int): Bitmap {
    if (degrees == 0) return bitmap
    val matrix = Matrix().apply { postRotate(degrees.toFloat()) }
    return Bitmap.createBitmap(bitmap, 0, 0, bitmap.width, bitmap.height, matrix, true)
}

private fun decodeBitmap(bitmap: Bitmap): String? {
    val width = bitmap.width
    val height = bitmap.height
    if (width <= 0 || height <= 0) return null
    val pixels = IntArray(width * height)
    bitmap.getPixels(pixels, 0, width, 0, 0, width, height)

    val reader = MultiFormatReader().apply {
        setHints(
            mapOf(
                DecodeHintType.POSSIBLE_FORMATS to listOf(BarcodeFormat.QR_CODE),
                DecodeHintType.TRY_HARDER to true,
                DecodeHintType.CHARACTER_SET to "UTF-8"
            )
        )
    }

    val source = RGBLuminanceSource(width, height, pixels)
    val candidates = listOf(
        runCatching { BinaryBitmap(HybridBinarizer(source)) }.getOrNull(),
        runCatching { BinaryBitmap(GlobalHistogramBinarizer(source)) }.getOrNull()
    )
    for (candidate in candidates) {
        if (candidate == null) continue
        runCatching { reader.decodeWithState(candidate) }.getOrNull()?.let { return it.text }
    }
    // 深色底白色码：反相再试一次
    val inverted = IntArray(pixels.size) { i -> pixels[i] xor 0x00FFFFFF }
    runCatching {
        BinaryBitmap(HybridBinarizer(RGBLuminanceSource(width, height, inverted)))
    }.getOrNull()?.let { candidate ->
        runCatching { reader.decodeWithState(candidate) }.getOrNull()?.let { return it.text }
    }
    return null
}

/** 从相册图片里识别二维码，自动试 0/90/180/270 四个方向（相册里的照片 EXIF 常被抹掉） */
internal fun decodeQrFromUri(context: Context, uri: Uri): String? {
    val bitmap = loadSampledBitmap(context, uri) ?: return null
    for (degrees in listOf(0, 90, 180, 270)) {
        val rotated = runCatching { rotate(bitmap, degrees) }.getOrNull() ?: continue
        decodeBitmap(rotated)?.let { return it }
    }
    return null
}