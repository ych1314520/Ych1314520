package com.db.glassauth

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

/**
 * 语言。中文是原文，其余语言靠下面的对照表把界面文字替换掉。
 * 表里没有的句子会原样回退成中文，不会变成空白或乱码。
 */
internal enum class Lang(val code: String, val label: String) {
    ZH("zh", "简体中文"),
    EN("en", "English"),
    RU("ru", "Русский"),
    JA("ja", "日本語"),
    KO("ko", "한국어"),
    ES("es", "Español"),
    FR("fr", "Français");

    companion object {
        fun of(code: String): Lang = entries.firstOrNull { it.code == code } ?: ZH
    }
}

internal object Loc {
    var current by mutableStateOf(Lang.ZH)
}

private fun parse(text: String): Map<String, String> {
    val map = HashMap<String, String>(256)
    text.lines().forEach { line ->
        val at = line.indexOf('=')
        if (at > 0) map[line.substring(0, at).trim()] = line.substring(at + 1)
    }
    return map
}

/** 全部界面文案的唯一来源：assets/fonts/fonts.js 里的 strings 段。 */
internal object Res {
    private var tables: Map<String, Map<String, String>> = emptyMap()
    private var zhById: Map<String, String> = emptyMap()
    private var idByZh: Map<String, String> = emptyMap()

    @Synchronized
    fun load(context: Context) {
        runCatching {
            val js = context.assets.open("fonts/fonts.js").bufferedReader().use { it.readText() }
            val re = Regex("(?s)(" + Lang.entries.joinToString("|") { it.code } + ")\\s*:\\s*`(.*?)`")
            val t = HashMap<String, Map<String, String>>()
            re.findAll(js).forEach { m -> t[m.groupValues[1]] = parse(m.groupValues[2]) }
            tables = t
            zhById = t["zh"] ?: emptyMap()
            idByZh = zhById.entries.associate { it.value to it.key }
        }
    }

    fun text(lang: String, id: String): String? = tables[lang]?.get(id)

    fun zh(id: String): String? = zhById[id]

    fun idOf(zh: String): String? = idByZh[zh]
}

/** 按 id 取当前语言的文案；文件缺了就把 id 原样露出来，一眼能看出问题。 */
internal fun S(id: String): String {
    val zh = Res.zh(id) ?: return id
    if (Loc.current == Lang.ZH) return zh
    return Res.text(Loc.current.code, id) ?: zh
}

/** 传进来的是中文原文（动态值，如预设名），查得到 id 就翻译，查不到原样返回。 */
internal fun TR(zh: String): String {
    if (Loc.current == Lang.ZH) return zh
    val id = Res.idOf(zh) ?: return zh
    return Res.text(Loc.current.code, id) ?: zh
}
