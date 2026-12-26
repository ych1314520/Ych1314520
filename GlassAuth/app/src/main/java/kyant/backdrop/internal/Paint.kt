package com.kyant.backdrop.internal

import android.graphics.BlurMaskFilter
import androidx.compose.ui.graphics.AndroidPaint
import androidx.compose.ui.graphics.Paint
import com.kyant.backdrop.RuntimeShader
import com.kyant.backdrop.asAndroidRuntimeShader

internal fun Paint.blur(radius: Float) {
    if (this !is AndroidPaint) return
    val paint = this as AndroidPaint
    paint.asFrameworkPaint().maskFilter =
        if (radius > 0f) BlurMaskFilter(radius, BlurMaskFilter.Blur.NORMAL) else null
}

internal fun Paint.setRuntimeShader(runtimeShader: RuntimeShader?) {
    if (this !is AndroidPaint) return
    val paint = this as AndroidPaint
    paint.asFrameworkPaint().shader = runtimeShader?.asAndroidRuntimeShader()
}
