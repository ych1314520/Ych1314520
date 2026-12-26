package com.db.glassauth

import android.graphics.Bitmap
import android.util.Base64
import java.io.ByteArrayOutputStream
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * 明文导出：TXT / HTML / Java。
 *
 * 这三种都是**不加密**的——里面直接写着 Base32 密钥，拿到文件就能生成验证码。
 * 所以界面上必须先跟用户说清楚（见 BackupPage 的红字提醒），导出时也要再提示一次。
 */
internal object Export {

    private fun stamp(): String =
        SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(Date(System.currentTimeMillis()))

    private fun fileStamp(): String =
        SimpleDateFormat("yyyyMMdd-HHmm", Locale.getDefault()).format(Date(System.currentTimeMillis()))

    fun fileName(ext: String): String = "glassauth-明文-${fileStamp()}.$ext"

    /* ---------------------------------- TXT ---------------------------------- */

    fun txt(accounts: List<Account>): String = buildString {
        appendLine("# 玻璃身份验证器 · 明文导出")
        appendLine("# 导出时间：${stamp()}")
        appendLine("# 注意：下面是未加密的密钥（Yandex / mOTP 还有 PIN），谁拿到这个文件谁就能生成你的验证码。")
        appendLine("# 类型：totp = 数字码（6/8 位，SHA-1/256/512）；steam = Steam Guard 5 位字母；")
        appendLine("#       hotp = 计数器式（每次用一次要 +1）；yandex = 8 位字母（PIN 参与运算）；")
        appendLine("#       motp = mOTP 6 位（PIN 参与运算，10 秒一换）")
        appendLine()
        appendLine("# ---------- 表格 ----------")
        appendLine("# 类型\t发行方\t账号\t密钥\t位数\t周期\t哈希\t计数器\tPIN")
        accounts.forEach { a ->
            append(a.type)
            append('\t'); append(a.issuer.replace("\t", " "))
            append('\t'); append(a.account.replace("\t", " "))
            append('\t'); append(a.secret)
            append('\t'); append(a.codeLength)
            append('\t'); append(if (a.isHotp) 0 else a.period)
            append('\t'); append(
                when {
                    a.isSteam -> "SHA1"
                    a.isYandex -> "SHA256"
                    a.isMotp -> "MD5"
                    else -> a.algorithm
                }
            )
            append('\t'); append(if (a.isHotp) a.counter else "")
            append('\t'); append(a.pin)
            appendLine()
        }
        appendLine()
        appendLine("# ---------- otpauth 链接（能直接再导入本应用；TOTP / HOTP 也能进 Aegis、Google Authenticator） ----------")
        accounts.forEach { a ->
            appendLine(otpAuthUri(a))
        }
        appendLine()
        appendLine("# Steam 的密钥也能导入 Steam 客户端吗？不能。")
        appendLine("# Steam Guard 只在 Steam 客户端 / 手机 Steam App 里能加，导出的密钥只能在本应用或支持 Steam 的验证器里用。")
        appendLine("# Yandex / mOTP 的 PIN 一起写在表格里了；别的验证器多数不认这两种类型，只能在本应用里用。")
    }

    /* ---------------------------------- Java ---------------------------------- */

    fun java(accounts: List<Account>): String = buildString {
        appendLine("// 玻璃身份验证器 · 明文导出（Java 单文件，可直接 javac 编译运行）")
        appendLine("// 导出时间：${stamp()}")
        appendLine("// 用法：javac GlassAuthAccounts.java && java GlassAuthAccounts")
        appendLine("// 打印所有账户当前的验证码；TOTP/Steam/HOTP/Yandex/mOTP 五种都支持。")
        appendLine("// 注意：文件里是未加密密钥（Yandex / mOTP 还带 PIN）。")
        appendLine()
        appendLine("import javax.crypto.Mac;")
        appendLine("import javax.crypto.spec.SecretKeySpec;")
        appendLine("import java.security.MessageDigest;")
        appendLine("import java.util.Arrays;")
        appendLine()
        appendLine("public class GlassAuthAccounts {")
        appendLine()
        appendLine("    static final class Account {")
        appendLine("        final String issuer, account, secret, type, alg, pin;")
        appendLine("        final int digits, period;")
        appendLine("        final long counter;")
        appendLine("        Account(String issuer, String account, String secret, String type,")
        appendLine("                int digits, int period, String alg, long counter, String pin) {")
        appendLine("            this.issuer = issuer; this.account = account; this.secret = secret;")
        appendLine("            this.type = type; this.digits = digits; this.period = period;")
        appendLine("            this.alg = alg; this.counter = counter; this.pin = pin;")
        appendLine("        }")
        appendLine("    }")
        appendLine()
        appendLine("    static final Account[] ACCOUNTS = {")
        accounts.forEach { a ->
            append("        new Account(")
            append(javaStr(a.issuer)); append(", ")
            append(javaStr(a.account)); append(", ")
            append(javaStr(a.secret)); append(", ")
            append(javaStr(a.type)); append(", ")
            append(a.digits); append(", ")
            append(a.period); append(", ")
            append(javaStr(a.algorithm)); append(", ")
            append(a.counter); append("L, ")
            append(javaStr(a.pin)); appendLine("),")
        }
        appendLine("    };")
        appendLine()
        appendLine("    static final String BASE32 = \"ABCDEFGHIJKLMNOPQRSTUVWXYZ234567\";")
        appendLine("    static final String STEAM = \"23456789BCDFGHJKMNPQRTVWXY\";")
        appendLine()
        appendLine("    public static void main(String[] args) throws Exception {")
        appendLine("        long now = System.currentTimeMillis();")
        appendLine("        for (Account a : ACCOUNTS) {")
        appendLine("            System.out.printf(\"%-18s %-26s %-6s %s%n\", a.issuer, a.account, a.type, code(a, now));")
        appendLine("        }")
        appendLine("    }")
        appendLine()
        appendLine("    static String code(Account a, long now) throws Exception {")
        appendLine("        switch (a.type) {")
        appendLine("            case \"steam\": return steam(a.secret, now, a.period);")
        appendLine("            case \"hotp\": return hotp(a.secret, a.counter, a.digits, a.alg);")
        appendLine("            case \"yandex\": return yandex(a.secret, a.pin, now);")
        appendLine("            case \"motp\": return motp(a.secret, a.pin, now);")
        appendLine("            default: return totp(a.secret, now, a.digits, a.period, a.alg);")
        appendLine("        }")
        appendLine("    }")
        appendLine()
        appendLine("    static byte[] b32(String s) {")
        appendLine("        s = s.replace(\" \", \"\").replace(\"=\", \"\").toUpperCase();")
        appendLine("        java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream();")
        appendLine("        int buffer = 0, bits = 0;")
        appendLine("        for (char c : s.toCharArray()) {")
        appendLine("            int v = BASE32.indexOf(c);")
        appendLine("            if (v < 0) continue;")
        appendLine("            buffer = (buffer << 5) | v; bits += 5;")
        appendLine("            if (bits >= 8) { out.write((buffer >> (bits - 8)) & 0xFF); bits -= 8; }")
        appendLine("        }")
        appendLine("        return out.toByteArray();")
        appendLine("    }")
        appendLine()
        appendLine("    static byte[] hmac(byte[] key, long counter, String alg) throws Exception {")
        appendLine("        byte[] data = new byte[8];")
        appendLine("        for (int i = 0; i < 8; i++) data[i] = (byte) (counter >>> (56 - 8 * i));")
        appendLine("        String name = alg.equals(\"SHA256\") ? \"HmacSHA256\" : alg.equals(\"SHA512\") ? \"HmacSHA512\" : \"HmacSHA1\";")
        appendLine("        Mac mac = Mac.getInstance(name);")
        appendLine("        mac.init(new SecretKeySpec(key, name));")
        appendLine("        return mac.doFinal(data);")
        appendLine("    }")
        appendLine()
        appendLine("    static int truncate(byte[] hash) {")
        appendLine("        int off = hash[hash.length - 1] & 0x0F;")
        appendLine("        return ((hash[off] & 0x7F) << 24) | ((hash[off + 1] & 0xFF) << 16)")
        appendLine("             | ((hash[off + 2] & 0xFF) << 8) | (hash[off + 3] & 0xFF);")
        appendLine("    }")
        appendLine()
        appendLine("    static String pad(int code, int digits) {")
        appendLine("        long mod = (long) Math.pow(10, digits);")
        appendLine("        return String.format(\"%0\" + digits + \"d\", code % mod);")
        appendLine("    }")
        appendLine()
        appendLine("    static String totp(String secret, long now, int digits, int period, String alg) throws Exception {")
        appendLine("        byte[] key = b32(secret);")
        appendLine("        if (key.length == 0) return \"-\".repeat(digits);")
        appendLine("        return pad(truncate(hmac(key, now / 1000 / period, alg)), digits);")
        appendLine("    }")
        appendLine()
        appendLine("    static String hotp(String secret, long counter, int digits, String alg) throws Exception {")
        appendLine("        byte[] key = b32(secret);")
        appendLine("        if (key.length == 0) return \"-\".repeat(digits);")
        appendLine("        return pad(truncate(hmac(key, counter, alg)), digits);")
        appendLine("    }")
        appendLine()
        appendLine("    static String steam(String secret, long now, int period) throws Exception {")
        appendLine("        byte[] key = b32(secret);")
        appendLine("        if (key.length == 0) return \"-----\";")
        appendLine("        long value = truncate(hmac(key, now / 1000 / period, \"SHA1\")) & 0x7FFFFFFFL;")
        appendLine("        StringBuilder sb = new StringBuilder(5);")
        appendLine("        for (int i = 0; i < 5; i++) { sb.append(STEAM.charAt((int) (value % STEAM.length()))); value /= STEAM.length(); }")
        appendLine("        return sb.toString();")
        appendLine("    }")
        appendLine()
        appendLine("    // Yandex：key = SHA-256(PIN ‖ 密钥前 16 字节)，首字节为 0 就去掉；")
        appendLine("    // 再 HMAC-SHA256（C = 秒/30），63 位截断取模 26^8，映射成 8 个小写字母。")
        appendLine("    static String yandex(String secret, String pin, long now) throws Exception {")
        appendLine("        byte[] base = b32(secret);")
        appendLine("        if (base.length == 0) return \"--------\";")
        appendLine("        int n = Math.min(16, base.length);")
        appendLine("        byte[] body = Arrays.copyOfRange(base, 0, n);")
        appendLine("        byte[] pinBytes = pin.getBytes(\"UTF-8\");")
        appendLine("        byte[] combined = new byte[pinBytes.length + n];")
        appendLine("        System.arraycopy(pinBytes, 0, combined, 0, pinBytes.length);")
        appendLine("        System.arraycopy(body, 0, combined, pinBytes.length, n);")
        appendLine("        byte[] key = MessageDigest.getInstance(\"SHA-256\").digest(combined);")
        appendLine("        if (key[0] == 0) key = Arrays.copyOfRange(key, 1, key.length);")
        appendLine("        byte[] hash = hmac(key, now / 1000 / 30, \"SHA256\");")
        appendLine("        int off = hash[hash.length - 1] & 0x0F;")
        appendLine("        long v = 0;")
        appendLine("        for (int i = 0; i < 8; i++) v = (v << 8) | (hash[off + i] & 0xFFL);")
        appendLine("        v &= Long.MAX_VALUE;")
        appendLine("        long m = v % 208827064576L; // 26^8")
        appendLine("        char[] out = new char[8];")
        appendLine("        for (int i = 7; i >= 0; i--) { out[i] = (char) ('a' + (m % 26)); m /= 26; }")
        appendLine("        return new String(out);")
        appendLine("    }")
        appendLine()
        appendLine("    // mOTP：MD5(十进制计数 ‖ 密钥 ‖ PIN) 的十六进制前 6 位，计数 = 秒 / 10。")
        appendLine("    static String motp(String secret, String pin, long now) throws Exception {")
        appendLine("        long counter = now / 1000 / 10;")
        appendLine("        byte[] d = MessageDigest.getInstance(\"MD5\")")
        appendLine("                .digest((counter + secret + pin).getBytes(\"UTF-8\"));")
        appendLine("        StringBuilder sb = new StringBuilder();")
        appendLine("        for (byte b : d) sb.append(String.format(\"%02x\", b));")
        appendLine("        return sb.substring(0, 6).toUpperCase();")
        appendLine("    }")
        appendLine("}")
    }

    private fun javaStr(s: String): String {
        val sb = StringBuilder()
        sb.append('"')
        for (c in s) {
            when (c) {
                '\\' -> sb.append("\\\\")
                '"' -> sb.append("\\\"")
                '\n' -> sb.append("\\n")
                '\r' -> sb.append("\\r")
                '\t' -> sb.append("\\t")
                else -> sb.append(c)
            }
        }
        sb.append('"')
        return sb.toString()
    }

    /* ---------------------------------- HTML ---------------------------------- */

    /**
     * 单文件 HTML：无外链、无 CDN、断网也能跑。
     * 验证码由内嵌的纯 JS SHA-1 现场算（不依赖 WebCrypto，file:// 下 Safari 也能用），
     * 二维码是导出时用 zxing 画好、以 base64 PNG 塞进去的。
     */
    fun html(accounts: List<Account>, group: Int = 3): String {
        val cards = accounts.mapIndexed { index, a ->
            val qr = runCatching { encodeQrBitmap(otpAuthUri(a), 420) }.getOrNull()?.let { dataUri(it) } ?: ""
            val tag = typeTag(a.type)
            val desc = when {
                a.isSteam -> "Steam Guard（5 位字母 · SHA-1）"
                a.isHotp -> "HOTP（${a.digits} 位数字 · ${algLabel(a.algorithm)} · 从计数器 ${a.counter} 开始）"
                a.isYandex -> "Yandex（8 位字母 · SHA-256 · 30 秒）"
                a.isMotp -> "mOTP（6 位 · MD5 · 10 秒）"
                a.isChars -> "字符（本应用自研 · 数字+大小写字母+符号 · ${a.codeLength} 位）"
                else -> "TOTP（${a.codeLength} 位数字 · ${algLabel(a.algorithm)}）"
            }
            val groupSize = when {
                a.isChars -> 0
                a.isSteam || a.isHotp -> 3
                else -> group.coerceIn(2, 4)
            }
            val periodForJs = if (a.isHotp) 0 else a.period
            """
            <section class="card" data-secret="${esc(a.secret)}" data-type="${a.type}" data-digits="${a.codeLength}" data-period="$periodForJs" data-alg="${if (a.isSteam || a.isMotp) "SHA1" else a.algorithm}" data-group="$groupSize" data-pin="${esc(a.pin)}" data-counter="${a.counter}" data-name="${esc(a.issuer)}：${esc(a.account)}">
              <div class="head">
                <div class="who">
                  <div class="issuer">${esc(a.issuer)}${if (tag.isNotEmpty()) "<span class='tag'>$tag</span>" else ""}</div>
                  <div class="account">${esc(a.account)}</div>
                </div>
                <div class="left">${if (a.isHotp) "<span class='cnt'>计数 ${a.counter}</span>" else "<span class='sec'>--</span><small>秒</small>"}</div>
              </div>
              <div class="code" onclick="copyCode(this)" data-name="${esc(a.issuer)}" title="点一下复制">------</div>
              ${if (a.isHotp) "<div class='hotpbar'><button class='next' onclick='nextHotp(this)'>下一个</button><span class='hint'>点一次计数器加一，服务端也是用一次算一次</span></div>" else "<div class='bar'><i></i></div>"}
              <details>
                <summary>密钥与二维码</summary>
                <div class="qr">
                  ${if (qr.isNotEmpty()) "<img alt='二维码' src='$qr'>" else ""}
                  <div class="meta">
                    <div>类型：$desc</div>
                    <div>${if (a.isHotp) "计数器：${a.counter} · " else "周期：${a.period} 秒 · "}分组：$groupSize 位一组</div>
                    ${if (a.pin.isNotEmpty()) "<div>PIN：${esc(a.pin)}</div>" else ""}
                    <div class="secret">${esc(a.secret)}</div>
                  </div>
                </div>
              </details>
            </section>
            """.trimIndent()
        }.joinToString("\n")

        return """
<!DOCTYPE html>
<html lang="zh-CN">
<head>
<meta charset="utf-8">
<meta name="viewport" content="width=device-width,initial-scale=1,viewport-fit=cover">
<title>玻璃身份验证器 · 明文导出</title>
<style>
  :root{color-scheme:dark}
  *{box-sizing:border-box;-webkit-tap-highlight-color:transparent}
  body{margin:0;padding:18px 14px 40px;font-family:-apple-system,BlinkMacSystemFont,"Segoe UI","PingFang SC","Microsoft YaHei",sans-serif;
       background:radial-gradient(1200px 600px at 10% -10%,#1b2a5e 0%,#0a0d18 45%,#05070d 100%);color:#fff;min-height:100vh}
  h1{font-size:20px;margin:6px 0 4px}
  .sub{color:#9aa3b8;font-size:12px;line-height:1.6;margin-bottom:16px}
  .warn{border:1px solid #ff5a5a55;background:#ff5a5a14;color:#ffb3b3;border-radius:14px;padding:10px 12px;font-size:12px;line-height:1.6;margin-bottom:16px}
  .grid{display:grid;gap:12px;grid-template-columns:1fr}
  @media(min-width:720px){.grid{grid-template-columns:1fr 1fr}}
  .card{background:rgba(255,255,255,.07);border:1px solid rgba(255,255,255,.12);border-radius:20px;padding:14px 16px;
        backdrop-filter:blur(18px);-webkit-backdrop-filter:blur(18px);box-shadow:0 10px 30px rgba(0,0,0,.35)}
  .head{display:flex;align-items:center;gap:10px}
  .who{flex:1;min-width:0}
  .issuer{font-size:15px;font-weight:600;display:flex;align-items:center;gap:6px}
  .tag{font-size:9px;letter-spacing:.5px;padding:1px 5px;border-radius:5px;background:rgba(255,255,255,.12);color:#cfd6e6;font-weight:500}
  .account{font-size:12px;color:#9aa3b8;margin-top:2px;overflow:hidden;text-overflow:ellipsis;white-space:nowrap}
  .left{color:#9aa3b8;font-size:12px}
  .left .sec{font-variant-numeric:tabular-nums;font-size:14px;color:#cfd6e6}
  .code{margin:12px 0 8px;font-size:34px;font-weight:700;letter-spacing:.18em;font-variant-numeric:tabular-nums;cursor:pointer;user-select:all}
  .code.hot{color:#ff453a}
  .bar{height:3px;border-radius:2px;background:rgba(255,255,255,.13);overflow:hidden}
  .bar i{display:block;height:100%;width:100%;background:#4c9aff;border-radius:2px}
  .bar i.hot{background:#ff6b6b}
  .hotpbar{display:flex;align-items:center;gap:10px;margin-top:2px}
  .hotpbar .next{font:inherit;font-size:13px;padding:6px 14px;border-radius:999px;border:0;cursor:pointer;
                 background:#0a84ff;color:#fff}
  .hotpbar .hint{font-size:11px;color:#9aa3b8;line-height:1.5}
  .left .cnt{font-size:12px;color:#cfd6e6}
  details{margin-top:10px}
  summary{cursor:pointer;color:#9aa3b8;font-size:12px;outline:none}
  .qr{display:flex;gap:12px;align-items:center;margin-top:10px}
  .qr img{width:120px;height:120px;border-radius:10px;background:#fff;padding:6px}
  .meta{font-size:12px;color:#9aa3b8;line-height:1.8;min-width:0}
  .secret{word-break:break-all;color:#cfd6e6;font-family:ui-monospace,Menlo,Consolas,monospace}
  .toast{position:fixed;left:50%;bottom:26px;transform:translateX(-50%) translateY(20px);opacity:0;transition:.25s;
         background:#0a84ff;color:#fff;font-size:13px;padding:8px 16px;border-radius:999px;pointer-events:none}
  .toast.on{opacity:1;transform:translateX(-50%) translateY(0)}
</style>
</head>
<body>
<h1>玻璃身份验证器</h1>
<div class="sub">明文导出 · ${stamp()} · 共 ${accounts.size} 个账户<br>这个页面自己算验证码，不联网、不上传任何东西。</div>
<div class="warn">⚠️ 文件里是未加密的密钥。用完请删掉，别放到网盘或聊天记录里。</div>
<div class="grid">
$cards
</div>
<div class="toast" id="toast">已复制</div>
<script>
var A="ABCDEFGHIJKLMNOPQRSTUVWXYZ234567", S="23456789BCDFGHJKMNPQRTVWXY";
function b32(str){
  str=str.replace(/[\s=]/g,"").toUpperCase();
  var out=[],buf=0,bits=0;
  for(var i=0;i<str.length;i++){
    var v=A.indexOf(str.charAt(i)); if(v<0) continue;
    buf=(buf<<5)|v; bits+=5;
    if(bits>=8){ out.push((buf>>(bits-8))&255); bits-=8; }
  }
  return out;
}
/* 纯 JS SHA-1：没有 WebCrypto 的环境（老的 WebView、http 页面）靠它兜底 */
function sha1(bytes){
  var ml=bytes.length*8;
  var b=bytes.slice(0);
  b.push(0x80);
  while(b.length%64!=56) b.push(0);
  var hi=Math.floor(ml/4294967296), lo=ml>>>0;
  b.push((hi>>>24)&255,(hi>>>16)&255,(hi>>>8)&255,hi&255);
  b.push((lo>>>24)&255,(lo>>>16)&255,(lo>>>8)&255,lo&255);
  var h0=0x67452301,h1=0xEFCDAB89,h2=0x98BADCFE,h3=0x10325476,h4=0xC3D2E1F0;
  var w=new Array(80);
  for(var i=0;i<b.length;i+=64){
    for(var j=0;j<16;j++) w[j]=(b[i+j*4]<<24)|(b[i+j*4+1]<<16)|(b[i+j*4+2]<<8)|b[i+j*4+3];
    for(var j=16;j<80;j++){ var x=w[j-3]^w[j-8]^w[j-14]^w[j-16]; w[j]=(x<<1)|(x>>>31); }
    var a=h0,bb=h1,c=h2,d=h3,e=h4;
    for(var j=0;j<80;j++){
      var f,k;
      if(j<20){ f=(bb&c)|((~bb)&d); k=0x5A827999; }
      else if(j<40){ f=bb^c^d; k=0x6ED9EBA1; }
      else if(j<60){ f=(bb&c)|(bb&d)|(c&d); k=0x8F1BBCDC; }
      else { f=bb^c^d; k=0xCA62C1D6; }
      var t=((a<<5)|(a>>>27))+f+e+k+w[j];
      e=d; d=c; c=((bb<<30)|(bb>>>2)); bb=a; a=t;
    }
    h0=(h0+a)|0; h1=(h1+bb)|0; h2=(h2+c)|0; h3=(h3+d)|0; h4=(h4+e)|0;
  }
  var out=[];
  [h0,h1,h2,h3,h4].forEach(function(x){
    out.push((x>>>24)&255,(x>>>16)&255,(x>>>8)&255,x&255);
  });
  return out;
}
function hmacSha1Pure(key,msg){
  var block=64;
  if(key.length>block) key=sha1(key);
  var k=new Array(block); for(var i=0;i<block;i++) k[i]=key[i]||0;
  var o=new Array(block), n=new Array(block);
  for(var i=0;i<block;i++){ o[i]=k[i]^0x5c; n[i]=k[i]^0x36; }
  return sha1(o.concat(sha1(n.concat(msg))));
}
/* 摘要统一走 WebCrypto；它不支持时只有 SHA-1 还能用纯 JS 算 */
async function macOf(card, msg, keyOverride, algOverride){
  var alg=algOverride||card.getAttribute("data-alg")||"SHA1";
  var key=keyOverride||b32(card.getAttribute("data-secret"));
  var subtle=window.crypto&&window.crypto.subtle;
  if(subtle){
    var name=alg=="SHA256"?"SHA-256":alg=="SHA512"?"SHA-512":"SHA-1";
    try{
      var k=await subtle.importKey("raw",new Uint8Array(key),{name:"HMAC",hash:{name:name}},false,["sign"]);
      return new Uint8Array(await subtle.sign("HMAC",k,new Uint8Array(msg)));
    }catch(e){}
  }
  if(alg!="SHA1") throw new Error("unsupported");
  return new Uint8Array(hmacSha1Pure(key,msg));
}
/* 纯 JS MD5：mOTP 要用，而 WebCrypto 压根没有 MD5 */
var MD5K=null,MD5S=[7,12,17,22,5,9,14,20,4,11,16,23,6,10,15,21];
function md5bytes(bytes){
  if(!MD5K){ MD5K=[]; for(var i=0;i<64;i++) MD5K.push(Math.floor(Math.abs(Math.sin(i+1))*4294967296)|0); }
  var ml=bytes.length*8, b=bytes.slice(0);
  b.push(0x80);
  while(b.length%64!=56) b.push(0);
  var hi=Math.floor(ml/4294967296), lo=ml>>>0;
  b.push(lo&255,(lo>>>8)&255,(lo>>>16)&255,(lo>>>24)&255);
  b.push(hi&255,(hi>>>8)&255,(hi>>>16)&255,(hi>>>24)&255);
  var a0=0x67452301,b0=0xefcdab89,c0=0x98badcfe,d0=0x10325476;
  for(var i=0;i<b.length;i+=64){
    var M=[];
    for(var j=0;j<16;j++) M[j]=b[i+j*4]|(b[i+j*4+1]<<8)|(b[i+j*4+2]<<16)|(b[i+j*4+3]<<24);
    var A=a0,B=b0,C=c0,D=d0;
    for(var j=0;j<64;j++){
      var F,g;
      if(j<16){ F=(B&C)|(~B&D); g=j; }
      else if(j<32){ F=(D&B)|(~D&C); g=(5*j+1)%16; }
      else if(j<48){ F=B^C^D; g=(3*j+5)%16; }
      else { F=C^(B|~D); g=(7*j)%16; }
      var t=D; D=C; C=B;
      var sum=(A+F+MD5K[j]+M[g])|0;
      var sh=MD5S[(j>>4)*4+(j&3)];
      B=(B+((sum<<sh)|(sum>>>(32-sh))))|0;
      A=t;
    }
    a0=(a0+A)|0; b0=(b0+B)|0; c0=(c0+C)|0; d0=(d0+D)|0;
  }
  var out=[];
  [a0,b0,c0,d0].forEach(function(x){ out.push(x&255,(x>>>8)&255,(x>>>16)&255,(x>>>24)&255); });
  return out;
}
function md5hex(str){
  var bytes=[];
  for(var i=0;i<str.length;i++) bytes.push(str.charCodeAt(i)&255);
  var out=md5bytes(bytes), s="";
  for(var i=0;i<out.length;i++) s+=("0"+out[i].toString(16)).slice(-2);
  return s;
}
function truncate(hash){
  var off=hash[hash.length-1]&0x0f;
  return ((hash[off]&0x7f)<<24)|((hash[off+1]&255)<<16)|((hash[off+2]&255)<<8)|(hash[off+3]&255);
}
/* Yandex 要 63 位，超出 JS 双精度，必须 BigInt */
function truncateBig(hash){
  var off=hash[hash.length-1]&0x0f, v=0n;
  for(var i=0;i<8;i++) v=(v<<8n)|BigInt(hash[off+i]);
  return v&0x7fffffffffffffffn;
}
function counterMsg(counter){
  return [0,0,0,0,(counter/16777216)&255,(counter>>16)&255,(counter>>8)&255,counter&255];
}
function padCode(n,digits){
  var s=n.toString();
  while(s.length<digits) s="0"+s;
  return s;
}
async function codeFor(card, now){
  var type=card.getAttribute("data-type"),
      digits=parseInt(card.getAttribute("data-digits")),
      period=parseInt(card.getAttribute("data-period"))||30,
      pin=card.getAttribute("data-pin")||"",
      secret=card.getAttribute("data-secret");
  if(type=="motp"){
    return md5hex(String(Math.floor(now/1000/10))+secret+pin).slice(0,6).toUpperCase();
  }
  if(type=="yandex"){
    var subtle=window.crypto&&window.crypto.subtle;
    if(!subtle) throw new Error("unsupported");
    var base=b32(secret), body=base.slice(0,16), p=[];
    for(var i=0;i<pin.length;i++) p.push(pin.charCodeAt(i)&255);
    var key=new Uint8Array(await subtle.digest("SHA-256", new Uint8Array(p.concat(body))));
    if(key[0]===0) key=key.slice(1);
    var hash=await macOf(card, counterMsg(Math.floor(now/1000/30)), Array.from(key), "SHA256");
    var m=truncateBig(hash)%208827064576n, out="";
    for(var i=7;i>=0;i--){ out=String.fromCharCode(97+Number(m%26n))+out; m/=26n; }
    return out;
  }
  if(type=="chars"){
    var hash=await macOf(card, counterMsg(Math.floor(now/1000/period)));
    var T="0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz!@#$%^&*()-_=+[]{}<>?/~|";
    var size=T.length, limit=256-(256%size), out="", idx=0, blk=hash;
    while(out.length<digits){
      if(idx>=blk.length){
        var subtle=window.crypto&&window.crypto.subtle;
        if(!subtle) throw new Error("unsupported");
        blk=new Uint8Array(await subtle.digest("SHA-256", new Uint8Array(blk)));
        idx=0;
      }
      var bt=blk[idx++]&255;
      if(bt<limit) out+=T.charAt(bt%size);
    }
    return out;
  }
  var counter=type=="hotp"
    ? parseInt(card.getAttribute("data-counter")||"0")
    : Math.floor(now/1000/period);
  var bin=truncate(await macOf(card, counterMsg(counter)));
  if(type=="steam"){
    var v=bin&0x7fffffff, s="";
    for(var i=0;i<5;i++){ s+=S.charAt(v%S.length); v=Math.floor(v/S.length); }
    return s;
  }
  return padCode(bin%Math.pow(10,digits), digits);
}
function group(code, card){
  var n=parseInt(card.getAttribute("data-group")||"3");
  if(!n) return code;
  var out=[];
  for(var i=0;i<code.length;i+=n) out.push(code.slice(i,i+n));
  return out.join(" ");
}
async function renderCard(card, now){
  var codeEl=card.querySelector(".code");
  try{
    var code=await codeFor(card,now);
    codeEl.textContent=group(code,card);
    codeEl.setAttribute("data-code",code);
  }catch(e){
    codeEl.textContent="浏览器不支持该算法";
  }
}
var ticking=false;
async function tick(){
  if(ticking) return;
  ticking=true;
  var now=Date.now();
  var cards=document.querySelectorAll(".card");
  for(var i=0;i<cards.length;i++){
    var card=cards[i];
    if(card.getAttribute("data-type")=="hotp"){
      var c=card.getAttribute("data-counter")||"0";
      if(card.getAttribute("data-step")!==c){
        card.setAttribute("data-step",c);
        await renderCard(card,now);
      }
      continue;
    }
    var period=parseInt(card.getAttribute("data-period"));
    var remain=period-Math.floor(now/1000)%period;
    var step=Math.floor(now/1000/period);
    var codeEl=card.querySelector(".code");
    var hot=remain<=5;
    codeEl.classList.toggle("hot",hot);
    var sec=card.querySelector(".sec");
    if(sec) sec.textContent=remain;
    var bar=card.querySelector(".bar i");
    if(bar){
      bar.classList.toggle("hot",hot);
      var leftMs=period*1000-(now%(period*1000));
      bar.style.width=(leftMs/(period*1000)*100)+"%";
    }
    if(card.getAttribute("data-step")!==String(step)){
      card.setAttribute("data-step",String(step));
      await renderCard(card,now);
    }
  }
  ticking=false;
}
function nextHotp(btn){
  var card=btn.closest(".card");
  var c=parseInt(card.getAttribute("data-counter")||"0")+1;
  card.setAttribute("data-counter",String(c));
  var cnt=card.querySelector(".cnt");
  if(cnt) cnt.textContent="计数 "+c;
  card.setAttribute("data-step","");
  tick();
}
function copyCode(el){
  var text=el.getAttribute("data-code");
  if(!text){ return; }
  copyOrPrompt(text,el);
}
function copyOrPrompt(text,el){
  if(!text){ return; }
  var done=function(){
    var t=document.getElementById("toast");
    t.textContent="已复制 "+(el.getAttribute("data-name")||"");
    t.classList.add("on");
    setTimeout(function(){ t.classList.remove("on"); },1200);
  };
  if(navigator.clipboard&&navigator.clipboard.writeText){
    navigator.clipboard.writeText(text).then(done,function(){ fallback(text,done); });
  } else fallback(text,done);
}
function fallback(text,done){
  var ta=document.createElement("textarea");
  ta.value=text; ta.style.position="fixed"; ta.style.opacity="0";
  document.body.appendChild(ta); ta.select();
  try{ document.execCommand("copy"); done(); }catch(e){ prompt("手动复制",text); }
  document.body.removeChild(ta);
}
tick(); setInterval(tick,250);
</script>
</body>
</html>
""".trimIndent()
    }

    private fun esc(s: String): String = s
        .replace("&", "&amp;")
        .replace("<", "&lt;")
        .replace(">", "&gt;")
        .replace("\"", "&quot;")

    private fun dataUri(bitmap: Bitmap): String {
        val bytes = ByteArrayOutputStream()
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, bytes)
        return "data:image/png;base64," +
            Base64.encodeToString(bytes.toByteArray(), Base64.NO_WRAP)
    }
}