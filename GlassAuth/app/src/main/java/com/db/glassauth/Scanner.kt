package com.db.glassauth

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.ImageProxy
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.compose.foundation.Canvas
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Shadow as TextShadow
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.lifecycle.LifecycleOwner
import com.google.zxing.BarcodeFormat
import com.google.zxing.BinaryBitmap
import com.google.zxing.DecodeHintType
import com.google.zxing.MultiFormatReader
import com.google.zxing.PlanarYUVLuminanceSource
import com.google.zxing.common.HybridBinarizer
import com.kyant.backdrop.Backdrop
import com.kyant.backdrop.catalog.components.LiquidButton
import com.kyant.backdrop.drawBackdrop
import com.kyant.backdrop.effects.lens
import com.kyant.backdrop.effects.vibrancy
import com.kyant.backdrop.highlight.Highlight
import com.kyant.backdrop.shadow.InnerShadow
import com.kyant.backdrop.shadow.Shadow
import java.util.concurrent.Executors

/**
 * 摄像头扫码页：预览铺满，中间开一个玻璃取景框，底部是玻璃提示条。
 * 解码走 CameraX 的 ImageAnalysis + zxing 的 Y 平面（不转 Bitmap，省内存）。
 */
@Composable
internal fun CameraScannerDialog(
    backdrop: Backdrop,
    visible: Boolean,
    onDismiss: () -> Unit,
    onResult: (String) -> Unit
) {
    if (!visible) return
    val context = LocalContext.current
    val p = LocalPalette.current

    var granted by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) ==
                PackageManager.PERMISSION_GRANTED
        )
    }
    var asked by remember { mutableStateOf(false) }
    var lastResult by remember { mutableStateOf<String?>(null) }

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { ok ->
        granted = ok
        asked = true
    }

    LaunchedEffect(visible) {
        if (!granted) permissionLauncher.launch(Manifest.permission.CAMERA)
    }

    BoxWithConstraints(Modifier.fillMaxSize().background(Color.Black)) {
        val scanSize = minOf(maxWidth, maxHeight) * 0.66f

        if (granted) {
            CameraPreview(
                modifier = Modifier.fillMaxSize(),
                onDecoded = { text ->
                    if (lastResult == null) {
                        lastResult = text
                        onResult(text)
                    }
                }
            )
        }

        // 四周压暗，中间留一个取景窗
        Column(Modifier.fillMaxSize()) {
            Box(Modifier.weight(1f).fillMaxWidth().background(Color.Black.copy(alpha = 0.55f)))
            Row(Modifier.fillMaxWidth().height(scanSize)) {
                Box(Modifier.weight(1f).fillMaxSize().background(Color.Black.copy(alpha = 0.55f)))
                // 经典取景框：四个白色直角，不再描玻璃边
                Box(Modifier.size(scanSize)) {
                    Canvas(Modifier.fillMaxSize()) {
                        val arm = 30.dp.toPx()
                        val stroke = 3.dp.toPx()
                        val inset = stroke / 2f
                        val w = size.width
                        val h = size.height
                        fun corner(x: Float, y: Float, dx: Float, dy: Float) {
                            drawLine(
                                Color.White,
                                Offset(x, y),
                                Offset(x + dx * arm, y),
                                strokeWidth = stroke
                            )
                            drawLine(
                                Color.White,
                                Offset(x, y),
                                Offset(x, y + dy * arm),
                                strokeWidth = stroke
                            )
                        }
                        corner(inset, inset, 1f, 1f)
                        corner(w - inset, inset, -1f, 1f)
                        corner(inset, h - inset, 1f, -1f)
                        corner(w - inset, h - inset, -1f, -1f)
                    }
                }
                Box(Modifier.weight(1f).fillMaxSize().background(Color.Black.copy(alpha = 0.55f)))
            }
            Box(Modifier.weight(1f).fillMaxWidth().background(Color.Black.copy(alpha = 0.55f)))
        }

        // 顶部提示：普通白字 + 阴影，经典扫码页的做法
        BasicText(
            S("s106"),
            modifier = Modifier
                .align(Alignment.TopCenter)
                .statusBarsPadding()
                .padding(top = 24.dp),
            style = TextStyle(
                color = Color.White,
                fontSize = 14.sp,
                shadow = TextShadow(
                    color = Color.Black.copy(alpha = 0.6f),
                    offset = Offset(0f, 1f),
                    blurRadius = 6f
                )
            )
        )

        // 底部玻璃说明 + 关闭
        Column(
            Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(horizontal = 20.dp, vertical = 22.dp)
                .fillMaxWidth()
                .drawBackdrop(
                    backdrop = backdrop,
                    shape = { RoundedCornerShape(26.dp) },
                    effects = {
                        vibrancy()
                        lens(10f.dp.toPx(), 18f.dp.toPx())
                    },
                    highlight = { Highlight.Default },
                    shadow = { Shadow(radius = 22.dp) },
                    innerShadow = { InnerShadow(radius = 12f.dp) },
                    onDrawSurface = { drawRect(Color(0x33FFFFFF)) }
                )
                .padding(18.dp)
        ) {
            if (!granted) {
                BasicText(
                    S("s107"),
                    style = TextStyle(color = p.title, fontSize = 16.sp, fontWeight = FontWeight.Medium)
                )
                Spacer(Modifier.height(6.dp))
                BasicText(
                    if (asked) S("s108")
                    else S("s109"),
                    style = captionStyle()
                )
                Spacer(Modifier.height(12.dp))
                LiquidButton(
                    onClick = { permissionLauncher.launch(Manifest.permission.CAMERA) },
                    backdrop = backdrop,
                    tint = Color(0xFF0A84FF),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    BasicText(S("s110"), style = TextStyle(color = Color.White, fontSize = 15.sp))
                }
            } else {
                BasicText(
                    S("s111"),
                    style = captionStyle()
                )
            }
            Spacer(Modifier.height(12.dp))
            LiquidButton(onClick = onDismiss, backdrop = backdrop, modifier = Modifier.fillMaxWidth()) {
                BasicText(S("s112"), style = TextStyle(color = p.body, fontSize = 15.sp))
            }
        }
    }
}

@Composable
private fun CameraPreview(
    modifier: Modifier,
    onDecoded: (String) -> Unit
) {
    val context = LocalContext.current
    val lifecycleOwner = context.findActivity() as? LifecycleOwner
    val previewView = remember {
        PreviewView(context).apply {
            scaleType = PreviewView.ScaleType.FILL_CENTER
            implementationMode = PreviewView.ImplementationMode.COMPATIBLE
        }
    }
    val executor = remember { Executors.newSingleThreadExecutor() }
    val reader = remember {
        MultiFormatReader().apply {
            setHints(
                mapOf(
                    DecodeHintType.POSSIBLE_FORMATS to listOf(BarcodeFormat.QR_CODE),
                    DecodeHintType.TRY_HARDER to true,
                    DecodeHintType.CHARACTER_SET to "UTF-8"
                )
            )
        }
    }
    var reported by remember { mutableStateOf(false) }

    DisposableEffect(lifecycleOwner) {
        var provider: ProcessCameraProvider? = null
        if (lifecycleOwner != null) {
            val future = ProcessCameraProvider.getInstance(context)
            future.addListener({
                runCatching {
                    val cameraProvider = future.get()
                    provider = cameraProvider
                    val preview = Preview.Builder().build().also {
                        it.setSurfaceProvider(previewView.surfaceProvider)
                    }
                    val analysis = ImageAnalysis.Builder()
                        .setBackpressureStrategy(ImageAnalysis.STRATEGY_KEEP_ONLY_LATEST)
                        .build()
                    analysis.setAnalyzer(executor) { image ->
                        analyzeFrame(image, reader) { text ->
                            if (!reported) {
                                reported = true
                                onDecoded(text)
                            }
                        }
                    }
                    cameraProvider.unbindAll()
                    cameraProvider.bindToLifecycle(
                        lifecycleOwner,
                        CameraSelector.DEFAULT_BACK_CAMERA,
                        preview,
                        analysis
                    )
                }
            }, ContextCompat.getMainExecutor(context))
        }

        onDispose {
            runCatching { provider?.unbindAll() }
            runCatching { executor.shutdown() }
        }
    }

    AndroidView(factory = { previewView }, modifier = modifier)
}

/** 从 YUV 的 Y 平面直接解码，不建 Bitmap。每 250ms 最多试一次。 */
private var lastAnalyzeAt = 0L

private fun analyzeFrame(
    image: ImageProxy,
    reader: MultiFormatReader,
    onDecoded: (String) -> Unit
) {
    val now = System.currentTimeMillis()
    if (now - lastAnalyzeAt < 250) {
        image.close()
        return
    }
    lastAnalyzeAt = now
    try {
        val media = image.image ?: return
        val plane = media.planes.getOrNull(0) ?: return
        val buffer = plane.buffer
        buffer.rewind()
        val width = media.width
        val height = media.height
        val rowStride = plane.rowStride
        val pixelStride = plane.pixelStride
        val data = ByteArray(width * height)

        if (pixelStride == 1 && rowStride == width) {
            buffer.get(data, 0, minOf(buffer.remaining(), data.size))
        } else {
            val rowBuffer = ByteArray(rowStride)
            for (row in 0 until height) {
                val len = minOf(rowStride, buffer.remaining())
                if (len <= 0) break
                buffer.get(rowBuffer, 0, len)
                if (pixelStride == 1) {
                    System.arraycopy(rowBuffer, 0, data, row * width, minOf(width, len))
                } else {
                    for (col in 0 until width) {
                        val index = col * pixelStride
                        data[row * width + col] = if (index < len) rowBuffer[index] else 0
                    }
                }
            }
        }

        val source = PlanarYUVLuminanceSource(data, width, height, 0, 0, width, height, false)
        val bitmap = BinaryBitmap(HybridBinarizer(source))
        val result = runCatching { reader.decodeWithState(bitmap) }.getOrNull()
        if (result != null) {
            onDecoded(result.text)
        } else {
            reader.reset()
        }
    } finally {
        image.close()
    }
}

/* 取景框上那颗tr("点击对焦")的玻璃圆点可以在这里扩展，先留个空实现避免误触 */
@Suppress("unused")
private fun Modifier.tapNoop(): Modifier = this.pointerInput(Unit) {
    detectTapGestures { }
}