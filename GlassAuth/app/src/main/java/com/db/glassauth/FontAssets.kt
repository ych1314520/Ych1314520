package com.db.glassauth

import android.content.Context
import android.graphics.Typeface
import android.util.Base64
import androidx.compose.ui.text.font.FontFamily
import java.io.File

/**
 * 字体全部来自 assets/fonts/fonts.js（base64 文本容器），运行时解码成 Typeface。
 * 失败一律回落到系统等宽字体，不让页面崩。
 */
object FontAssets {

    private val cache = HashMap<String, FontFamily>()

    private val entry = Regex(
        """name:"([^"]+)",weight:(\d+),style:"([^"]+)",license:"([^"]*)",sha256:"([0-9a-f]*)",bytes:(\d+),data:"([A-Za-z0-9+/=]+)""""
    )

    @Synchronized
    fun family(context: Context, name: String = "roboto_mono"): FontFamily {
        cache[name]?.let { return it }
        val loaded = runCatching { load(context, name) }.getOrNull()
            ?: return FontFamily.Monospace
        cache[name] = loaded
        return loaded
    }

    private fun load(context: Context, name: String): FontFamily {
        val js = context.assets.open("fonts/fonts.js").bufferedReader().use { it.readText() }
        val match = entry.findAll(js).firstOrNull { it.groupValues[1] == name }
            ?: error("font not found in fonts.js: $name")
        val bytes = Base64.decode(match.groupValues[7], Base64.DEFAULT)

        val dir = File(context.cacheDir, "fonts").apply { mkdirs() }
        val ttf = File(dir, "$name.ttf")
        if (!ttf.exists() || ttf.length() != bytes.size.toLong()) {
            ttf.writeBytes(bytes)
        }
        return FontFamily(Typeface.createFromFile(ttf))
    }
}