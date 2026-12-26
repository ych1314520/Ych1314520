package com.db.glassauth

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import java.io.File
import java.io.FileOutputStream
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/** 自定义背景存在应用私有目录，卸载即删，别的应用读不到。 */
internal fun customBgFile(context: Context): File = File(context.filesDir, "custom_bg.jpg")

internal fun customBgPath(context: Context): String? =
    customBgFile(context).takeIf { it.length() > 0 }?.absolutePath

/**
 * 把相册里选中的图压到长边约 1440px 的 JPEG 再落盘。
 * 原图动辄十几兆，直接铺满全屏既费内存又会让玻璃合成掉帧。
 */
internal suspend fun saveCustomBg(context: Context, uri: Uri): String? = withContext(Dispatchers.IO) {
    runCatching {
        val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        context.contentResolver.openInputStream(uri)?.use {
            BitmapFactory.decodeStream(it, null, bounds)
        }
        var sample = 1
        val longest = maxOf(bounds.outWidth, bounds.outHeight)
        while (longest / (sample * 2) >= 1440) sample *= 2

        val opts = BitmapFactory.Options().apply { inSampleSize = sample }
        val bmp = context.contentResolver.openInputStream(uri)?.use {
            BitmapFactory.decodeStream(it, null, opts)
        } ?: return@runCatching null

        val target = customBgFile(context)
        FileOutputStream(target).use { out ->
            bmp.compress(Bitmap.CompressFormat.JPEG, 90, out)
        }
        bmp.recycle()
        target.absolutePath
    }.getOrNull()
}
