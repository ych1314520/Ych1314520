package com.kyant.backdrop.catalog.utils

import androidx.compose.runtime.compositionLocalOf

/**
 * 应用级浅色 / 深色开关。
 *
 * 上游组件原本用 `!isSystemInDarkTheme()` 决定配色，系统主题由 Android 决定，
 * App 内切不了。这里换成一个可被覆盖的 CompositionLocal：默认按深色渲染，
 * 由 App 根部统一 provide，组件就跟着 App 的开关走。
 */
val LocalGlassLight = compositionLocalOf { false }