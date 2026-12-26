package com.db.glassauth

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kyant.backdrop.Backdrop
import com.kyant.backdrop.catalog.components.LiquidButton
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Composable
internal fun BackupPage(
    backdrop: Backdrop,
    accounts: List<Account>,
    onImport: (List<Account>) -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val p = LocalPalette.current

    var exportPasswordDialog by remember { mutableStateOf(false) }
    var importPasswordDialog by remember { mutableStateOf(false) }
    var pendingExport by remember { mutableStateOf<String?>(null) }
    // 明文导出：待写入的文本 + 待确认的格式
    var pendingPlain by remember { mutableStateOf<String?>(null) }
    var pendingName by remember { mutableStateOf("") }
    var plainFormat by remember { mutableStateOf("") }
    var plainConfirm by remember { mutableStateOf(false) }
    var pendingImportText by remember { mutableStateOf<String?>(null) }
    var message by remember { mutableStateOf<String?>(null) }

    // 导出：先出加密 JSON，再让用户选保存位置
    val createDocument = rememberLauncherForActivityResult(
        ActivityResultContracts.CreateDocument("application/json")
    ) { uri ->
        val data = pendingExport
        pendingExport = null
        if (uri == null || data == null) return@rememberLauncherForActivityResult
        scope.launch {
            val ok = withContext(Dispatchers.IO) {
                runCatching {
                    context.contentResolver.openOutputStream(uri)?.use {
                        it.write(data.toByteArray(Charsets.UTF_8))
                    } != null
                }.getOrDefault(false)
            }
            message = if (ok) S("s062").format(accounts.size) else S("s063")
        }
    }

    // 明文导出：三种格式各走一个 CreateDocument（各带自己的 MIME，系统文件选择器会给出对应的后缀）
    fun writePlain(uri: android.net.Uri?) {
        val data = pendingPlain
        pendingPlain = null
        if (uri == null || data == null) return
        scope.launch {
            val ok = withContext(Dispatchers.IO) {
                runCatching {
                    context.contentResolver.openOutputStream(uri)?.use {
                        it.write(data.toByteArray(Charsets.UTF_8))
                    } != null
                }.getOrDefault(false)
            }
            message = if (ok) S("s217").format(pendingName) else S("s218")
        }
    }

    val createTxt = rememberLauncherForActivityResult(
        ActivityResultContracts.CreateDocument("text/plain")
    ) { writePlain(it) }
    val createHtml = rememberLauncherForActivityResult(
        ActivityResultContracts.CreateDocument("text/html")
    ) { writePlain(it) }
    val createJava = rememberLauncherForActivityResult(
        ActivityResultContracts.CreateDocument("text/x-java-source")
    ) { writePlain(it) }

    // 生成 HTML 要现场画二维码，别放在主线程上卡界面
    fun startPlain(format: String) {
        scope.launch {
            val text = withContext(Dispatchers.Default) {
                when (format) {
                    "txt" -> Export.txt(accounts)
                    "html" -> Export.html(accounts, Settings.codeGroup(context))
                    else -> Export.java(accounts)
                }
            }
            pendingPlain = text
            pendingName = Export.fileName(format)
            when (format) {
                "txt" -> createTxt.launch(pendingName)
                "html" -> createHtml.launch(pendingName)
                else -> createJava.launch(pendingName)
            }
        }
    }

    // 导入：先选文件，再要密码
    val openDocument = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri == null) return@rememberLauncherForActivityResult
        scope.launch {
            val text = withContext(Dispatchers.IO) {
                runCatching {
                    context.contentResolver.openInputStream(uri)?.use { stream ->
                        stream.bufferedReader(Charsets.UTF_8).readText()
                    }
                }.getOrNull()
            }
            if (text.isNullOrBlank()) {
                message = S("s064")
            } else {
                pendingImportText = text
                importPasswordDialog = true
            }
        }
    }

    PageColumn {
        BasicText(S("s065"), style = titleStyle())
        BasicText(
            S("s066"),
            style = subtitleStyle()
        )

        GlassCard(backdrop) {
            BasicText(
                S("s067"),
                style = TextStyle(color = p.body, fontSize = 15.sp, fontWeight = FontWeight.Medium)
            )
            Spacer(Modifier.height(6.dp))
            BasicText(
                S("s068").format(accounts.size) +
                    S("s069"),
                style = captionStyle()
            )
            Spacer(Modifier.height(14.dp))
            LiquidButton(
                onClick = { exportPasswordDialog = true },
                backdrop = backdrop,
                tint = Color(0xFF0A84FF),
                modifier = Modifier.fillMaxWidth()
            ) {
                BasicText(S("s070"), style = TextStyle(color = Color.White, fontSize = 15.sp))
            }
        }

        GlassCard(backdrop) {
            BasicText(
                S("s209"),
                style = TextStyle(color = p.body, fontSize = 15.sp, fontWeight = FontWeight.Medium)
            )
            Spacer(Modifier.height(6.dp))
            BasicText(
                S("s210"),
                style = TextStyle(color = Color(0xFFFF8A80), fontSize = 12.sp, lineHeight = 18.sp)
            )
            Spacer(Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                LiquidButton(
                    onClick = { plainFormat = "txt"; plainConfirm = true },
                    backdrop = backdrop,
                    modifier = Modifier.weight(1f)
                ) {
                    BasicText(S("s211"), style = TextStyle(color = p.body, fontSize = 13.sp))
                }
                LiquidButton(
                    onClick = { plainFormat = "html"; plainConfirm = true },
                    backdrop = backdrop,
                    modifier = Modifier.weight(1f)
                ) {
                    BasicText(S("s212"), style = TextStyle(color = p.body, fontSize = 13.sp))
                }
                LiquidButton(
                    onClick = { plainFormat = "java"; plainConfirm = true },
                    backdrop = backdrop,
                    modifier = Modifier.weight(1f)
                ) {
                    BasicText(S("s213"), style = TextStyle(color = p.body, fontSize = 13.sp))
                }
            }
            Spacer(Modifier.height(10.dp))
            BasicText(
                S("s219"),
                style = TextStyle(color = p.label, fontSize = 11.sp, lineHeight = 17.sp)
            )
        }

        GlassCard(backdrop) {
            BasicText(
                S("s071"),
                style = TextStyle(color = p.body, fontSize = 15.sp, fontWeight = FontWeight.Medium)
            )
            Spacer(Modifier.height(6.dp))
            BasicText(
                S("s072") +
                    S("s073"),
                style = captionStyle()
            )
            Spacer(Modifier.height(14.dp))
            LiquidButton(
                onClick = { openDocument.launch(arrayOf("application/json", "text/plain", "*/*")) },
                backdrop = backdrop,
                modifier = Modifier.fillMaxWidth()
            ) {
                BasicText(S("s074"), style = TextStyle(color = p.body, fontSize = 15.sp))
            }
        }

        GlassCard(backdrop) {
            BasicText(
                S("s075"),
                style = TextStyle(color = p.body, fontSize = 15.sp, fontWeight = FontWeight.Medium)
            )
            Spacer(Modifier.height(8.dp))
            BasicText(
                "{\n" +
                    "  \"format\": \"glassauth-backup\",\n" +
                    "  \"kdf\": \"PBKDF2-HMAC-SHA256\",\n" +
                    "  \"iterations\": 120000,\n" +
                    "  \"cipher\": \"AES-256-GCM\",\n" +
                    "  \"salt\": \"…\", \"iv\": \"…\", \"data\": \"…\"\n" +
                    "}",
                style = TextStyle(
                    color = p.label,
                    fontSize = 11.sp,
                    lineHeight = 16.sp,
                    fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace
                )
            )
            Spacer(Modifier.height(8.dp))
            BasicText(
                S("s076"),
                style = captionStyle()
            )
            Spacer(Modifier.height(6.dp))
            BasicText(
                "type: totp | steam —— Steam 账户存 type=steam、digits=5，算法和 Steam Guard 一致",
                style = TextStyle(color = p.label, fontSize = 11.sp, lineHeight = 16.sp)
            )
        }
    }

    // 导出：设置密码（两次输入）
    PasswordDialog(
        backdrop = backdrop,
        visible = exportPasswordDialog,
        title = S("s077"),
        hint = S("s078"),
        requireConfirm = true,
        confirmLabel = S("s079"),
        onDismiss = { exportPasswordDialog = false },
        onConfirm = { password ->
            val json = runCatching { Backup.exportJson(accounts, password) }.getOrNull()
            exportPasswordDialog = false
            if (json == null) {
                message = S("s080")
            } else {
                pendingExport = json
                createDocument.launch("glassauth-backup-${System.currentTimeMillis() / 1000}.json")
            }
        }
    )

    // 导入：输入密码
    PasswordDialog(
        backdrop = backdrop,
        visible = importPasswordDialog,
        title = S("s081"),
        hint = S("s082"),
        requireConfirm = false,
        confirmLabel = S("s083"),
        onDismiss = {
            importPasswordDialog = false
            pendingImportText = null
        },
        onConfirm = { password ->
            val text = pendingImportText
            importPasswordDialog = false
            pendingImportText = null
            if (text != null) {
                val result = runCatching { Backup.importJson(text, password) }
                val list = result.getOrNull()
                if (list == null) {
                    message = result.exceptionOrNull()?.message ?: S("s084")
                } else {
                    onImport(list)
                    message = S("s085").format(list.size)
                }
            }
        }
    )

    // 明文导出前必须再点一次：密钥是明写的，不能手滑就飞出去
    GlassDialogFrame(backdrop, plainConfirm, onDismiss = { plainConfirm = false }) {
        BasicText(
            S("s214"),
            style = TextStyle(color = p.title, fontSize = 19.sp, fontWeight = FontWeight.SemiBold)
        )
        Spacer(Modifier.height(8.dp))
        BasicText(S("s215"), style = TextStyle(color = p.body, fontSize = 14.sp, lineHeight = 21.sp))
        Spacer(Modifier.height(16.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            LiquidButton(
                onClick = { plainConfirm = false },
                backdrop = backdrop,
                modifier = Modifier.weight(1f)
            ) {
                BasicText(S("s030"), style = TextStyle(color = p.body, fontSize = 14.sp))
            }
            LiquidButton(
                onClick = {
                    plainConfirm = false
                    startPlain(plainFormat)
                },
                backdrop = backdrop,
                tint = Color(0xFFFF5A5A),
                modifier = Modifier.weight(1f)
            ) {
                BasicText(S("s216"), style = TextStyle(color = Color.White, fontSize = 14.sp))
            }
        }
    }

    message?.let { text ->
        GlassDialogFrame(backdrop, true, onDismiss = { message = null }) {
            BasicText(
                S("s086"),
                style = TextStyle(
                    color = p.title,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold
                )
            )
            Spacer(Modifier.height(10.dp))
            BasicText(text, style = TextStyle(color = p.body, fontSize = 14.sp, lineHeight = 21.sp))
            Spacer(Modifier.height(16.dp))
            LiquidButton(
                onClick = { message = null },
                backdrop = backdrop,
                tint = Color(0xFF0A84FF),
                modifier = Modifier.fillMaxWidth()
            ) {
                BasicText(S("s087"), style = TextStyle(color = Color.White, fontSize = 14.sp))
            }
        }
    }
}

@Composable
internal fun PasswordDialog(
    backdrop: Backdrop,
    visible: Boolean,
    title: String,
    hint: String,
    requireConfirm: Boolean,
    confirmLabel: String,
    onDismiss: () -> Unit,
    onConfirm: (String) -> Unit
) {
    val p = LocalPalette.current
    var password by remember { mutableStateOf("") }
    var confirm by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }

    androidx.compose.runtime.LaunchedEffect(visible) {
        if (visible) {
            password = ""
            confirm = ""
            error = ""
        }
    }

    GlassDialogFrame(backdrop, visible, onDismiss) {
        BasicText(
            title,
            style = TextStyle(color = p.title, fontSize = 19.sp, fontWeight = FontWeight.SemiBold)
        )
        Spacer(Modifier.height(6.dp))
        BasicText(hint, style = captionStyle())
        Spacer(Modifier.height(14.dp))
        GlassField(S("s088"), password, { password = it }, S("s089"), backdrop, password = true)
        if (requireConfirm) {
            Spacer(Modifier.height(10.dp))
            GlassField(S("s090"), confirm, { confirm = it }, S("s091"), backdrop, password = true)
        }
        if (error.isNotEmpty()) {
            Spacer(Modifier.height(8.dp))
            BasicText(error, style = TextStyle(color = Color(0xFFFF6B6B), fontSize = 12.sp))
        }
        Spacer(Modifier.height(16.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            LiquidButton(onClick = onDismiss, backdrop = backdrop, modifier = Modifier.weight(1f)) {
                BasicText(S("s030"), style = TextStyle(color = p.body, fontSize = 14.sp))
            }
            LiquidButton(
                onClick = {
                    when {
                        password.length < 6 -> error = S("s092")
                        requireConfirm && password != confirm -> error = S("s093")
                        else -> onConfirm(password)
                    }
                },
                backdrop = backdrop,
                tint = Color(0xFF0A84FF),
                modifier = Modifier.weight(1f)
            ) {
                BasicText(confirmLabel, style = TextStyle(color = Color.White, fontSize = 14.sp))
            }
        }
    }
}