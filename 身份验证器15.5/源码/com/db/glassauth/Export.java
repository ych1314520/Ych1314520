package com.db.glassauth;

import android.graphics.Bitmap;
import android.util.Base64;
import java.io.ByteArrayOutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlin.text.Typography;

/* compiled from: Export.kt */
@Metadata(m338d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\u000e\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005J\u0014\u0010\t\u001a\u00020\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u0014\u0010\r\u001a\u00020\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0002J\u001e\u0010\u0010\u001a\u00020\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\u0012J\u0010\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0002J\u0010\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0016H\u0002Ê\u0001\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0017"}, m339d2 = {"Lcom/db/glassauth/Export;", "", "<init>", "()V", "stamp", "", "fileStamp", "fileName", "ext", "txt", "accounts", "", "Lcom/db/glassauth/Account;", "java", "javaStr", "s", "html", "group", "", "esc", "dataUri", "bitmap", "Landroid/graphics/Bitmap;", "GlassAuth:app_debug", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m340k = 1, m341mv = {2, 4, 0}, m343xi = 48)
/* loaded from: classes3.dex */
public final class Export {
    public static final int $stable = 0;
    public static final Export INSTANCE = new Export();

    private Export() {
    }

    private final String stamp() {
        String format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date(System.currentTimeMillis()));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    private final String fileStamp() {
        String format = new SimpleDateFormat("yyyyMMdd-HHmm", Locale.getDefault()).format(new Date(System.currentTimeMillis()));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    public final String fileName(String ext) {
        Intrinsics.checkNotNullParameter(ext, "ext");
        return "glassauth-明文-" + fileStamp() + "." + ext;
    }

    public final String txt(List<Account> accounts) {
        String algorithm;
        Intrinsics.checkNotNullParameter(accounts, "accounts");
        StringBuilder sb = new StringBuilder();
        sb.append("# 玻璃身份验证器 · 明文导出").append('\n');
        sb.append("# 导出时间：" + INSTANCE.stamp()).append('\n');
        sb.append("# 注意：下面是未加密的密钥（Yandex / mOTP 还有 PIN），谁拿到这个文件谁就能生成你的验证码。").append('\n');
        sb.append("# 类型：totp = 数字码（6/8 位，SHA-1/256/512）；steam = Steam Guard 5 位字母；").append('\n');
        sb.append("#       hotp = 计数器式（每次用一次要 +1）；yandex = 8 位字母（PIN 参与运算）；").append('\n');
        sb.append("#       motp = mOTP 6 位（PIN 参与运算，10 秒一换）").append('\n');
        sb.append('\n');
        sb.append("# ---------- 表格 ----------").append('\n');
        sb.append("# 类型\t发行方\t账号\t密钥\t位数\t周期\t哈希\t计数器\tPIN").append('\n');
        for (Account account : accounts) {
            sb.append(account.getType());
            sb.append('\t');
            sb.append(StringsKt.replace$default(account.getIssuer(), "\t", " ", false, 4, (Object) null));
            sb.append('\t');
            sb.append(StringsKt.replace$default(account.getAccount(), "\t", " ", false, 4, (Object) null));
            sb.append('\t');
            sb.append(account.getSecret());
            sb.append('\t');
            sb.append(DataKt.getCodeLength(account));
            sb.append('\t');
            sb.append(account.isHotp() ? 0 : account.getPeriod());
            sb.append('\t');
            if (account.isSteam()) {
                algorithm = DataKt.ALG_SHA1;
            } else if (account.isYandex()) {
                algorithm = DataKt.ALG_SHA256;
            } else {
                algorithm = account.isMotp() ? "MD5" : account.getAlgorithm();
            }
            sb.append(algorithm);
            sb.append('\t');
            sb.append(account.isHotp() ? Long.valueOf(account.getCounter()) : "");
            sb.append('\t');
            sb.append(account.getPin());
            sb.append('\n');
        }
        sb.append('\n');
        sb.append("# ---------- otpauth 链接（能直接再导入本应用；TOTP / HOTP 也能进 Aegis、Google Authenticator） ----------").append('\n');
        Iterator it = accounts.iterator();
        while (it.hasNext()) {
            sb.append(QrKt.otpAuthUri((Account) it.next())).append('\n');
        }
        sb.append('\n');
        sb.append("# Steam 的密钥也能导入 Steam 客户端吗？不能。").append('\n');
        sb.append("# Steam Guard 只在 Steam 客户端 / 手机 Steam App 里能加，导出的密钥只能在本应用或支持 Steam 的验证器里用。").append('\n');
        sb.append("# Yandex / mOTP 的 PIN 一起写在表格里了；别的验证器多数不认这两种类型，只能在本应用里用。").append('\n');
        return sb.toString();
    }

    public final String java(List<Account> accounts) {
        Intrinsics.checkNotNullParameter(accounts, "accounts");
        StringBuilder sb = new StringBuilder();
        sb.append("// 玻璃身份验证器 · 明文导出（Java 单文件，可直接 javac 编译运行）").append('\n');
        sb.append("// 导出时间：" + INSTANCE.stamp()).append('\n');
        sb.append("// 用法：javac GlassAuthAccounts.java && java GlassAuthAccounts").append('\n');
        sb.append("// 打印所有账户当前的验证码；TOTP/Steam/HOTP/Yandex/mOTP 五种都支持。").append('\n');
        sb.append("// 注意：文件里是未加密密钥（Yandex / mOTP 还带 PIN）。").append('\n');
        sb.append('\n');
        sb.append("import javax.crypto.Mac;").append('\n');
        sb.append("import javax.crypto.spec.SecretKeySpec;").append('\n');
        sb.append("import java.security.MessageDigest;").append('\n');
        sb.append("import java.util.Arrays;").append('\n');
        sb.append('\n');
        sb.append("public class GlassAuthAccounts {").append('\n');
        sb.append('\n');
        sb.append("    static final class Account {").append('\n');
        sb.append("        final String issuer, account, secret, type, alg, pin;").append('\n');
        sb.append("        final int digits, period;").append('\n');
        sb.append("        final long counter;").append('\n');
        sb.append("        Account(String issuer, String account, String secret, String type,").append('\n');
        sb.append("                int digits, int period, String alg, long counter, String pin) {").append('\n');
        sb.append("            this.issuer = issuer; this.account = account; this.secret = secret;").append('\n');
        sb.append("            this.type = type; this.digits = digits; this.period = period;").append('\n');
        sb.append("            this.alg = alg; this.counter = counter; this.pin = pin;").append('\n');
        sb.append("        }").append('\n');
        sb.append("    }").append('\n');
        sb.append('\n');
        sb.append("    static final Account[] ACCOUNTS = {").append('\n');
        for (Account account : accounts) {
            sb.append("        new Account(");
            sb.append(INSTANCE.javaStr(account.getIssuer()));
            sb.append(", ");
            sb.append(INSTANCE.javaStr(account.getAccount()));
            sb.append(", ");
            sb.append(INSTANCE.javaStr(account.getSecret()));
            sb.append(", ");
            sb.append(INSTANCE.javaStr(account.getType()));
            sb.append(", ");
            sb.append(account.getDigits());
            sb.append(", ");
            sb.append(account.getPeriod());
            sb.append(", ");
            sb.append(INSTANCE.javaStr(account.getAlgorithm()));
            sb.append(", ");
            sb.append(account.getCounter());
            sb.append("L, ");
            sb.append(INSTANCE.javaStr(account.getPin()));
            sb.append("),").append('\n');
        }
        sb.append("    };").append('\n');
        sb.append('\n');
        sb.append("    static final String BASE32 = \"ABCDEFGHIJKLMNOPQRSTUVWXYZ234567\";").append('\n');
        sb.append("    static final String STEAM = \"23456789BCDFGHJKMNPQRTVWXY\";").append('\n');
        sb.append('\n');
        sb.append("    public static void main(String[] args) throws Exception {").append('\n');
        sb.append("        long now = System.currentTimeMillis();").append('\n');
        sb.append("        for (Account a : ACCOUNTS) {").append('\n');
        sb.append("            System.out.printf(\"%-18s %-26s %-6s %s%n\", a.issuer, a.account, a.type, code(a, now));").append('\n');
        sb.append("        }").append('\n');
        sb.append("    }").append('\n');
        sb.append('\n');
        sb.append("    static String code(Account a, long now) throws Exception {").append('\n');
        sb.append("        switch (a.type) {").append('\n');
        sb.append("            case \"steam\": return steam(a.secret, now, a.period);").append('\n');
        sb.append("            case \"hotp\": return hotp(a.secret, a.counter, a.digits, a.alg);").append('\n');
        sb.append("            case \"yandex\": return yandex(a.secret, a.pin, now);").append('\n');
        sb.append("            case \"motp\": return motp(a.secret, a.pin, now);").append('\n');
        sb.append("            default: return totp(a.secret, now, a.digits, a.period, a.alg);").append('\n');
        sb.append("        }").append('\n');
        sb.append("    }").append('\n');
        sb.append('\n');
        sb.append("    static byte[] b32(String s) {").append('\n');
        sb.append("        s = s.replace(\" \", \"\").replace(\"=\", \"\").toUpperCase();").append('\n');
        sb.append("        java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream();").append('\n');
        sb.append("        int buffer = 0, bits = 0;").append('\n');
        sb.append("        for (char c : s.toCharArray()) {").append('\n');
        sb.append("            int v = BASE32.indexOf(c);").append('\n');
        sb.append("            if (v < 0) continue;").append('\n');
        sb.append("            buffer = (buffer << 5) | v; bits += 5;").append('\n');
        sb.append("            if (bits >= 8) { out.write((buffer >> (bits - 8)) & 0xFF); bits -= 8; }").append('\n');
        sb.append("        }").append('\n');
        sb.append("        return out.toByteArray();").append('\n');
        sb.append("    }").append('\n');
        sb.append('\n');
        sb.append("    static byte[] hmac(byte[] key, long counter, String alg) throws Exception {").append('\n');
        sb.append("        byte[] data = new byte[8];").append('\n');
        sb.append("        for (int i = 0; i < 8; i++) data[i] = (byte) (counter >>> (56 - 8 * i));").append('\n');
        sb.append("        String name = alg.equals(\"SHA256\") ? \"HmacSHA256\" : alg.equals(\"SHA512\") ? \"HmacSHA512\" : \"HmacSHA1\";").append('\n');
        sb.append("        Mac mac = Mac.getInstance(name);").append('\n');
        sb.append("        mac.init(new SecretKeySpec(key, name));").append('\n');
        sb.append("        return mac.doFinal(data);").append('\n');
        sb.append("    }").append('\n');
        sb.append('\n');
        sb.append("    static int truncate(byte[] hash) {").append('\n');
        sb.append("        int off = hash[hash.length - 1] & 0x0F;").append('\n');
        sb.append("        return ((hash[off] & 0x7F) << 24) | ((hash[off + 1] & 0xFF) << 16)").append('\n');
        sb.append("             | ((hash[off + 2] & 0xFF) << 8) | (hash[off + 3] & 0xFF);").append('\n');
        sb.append("    }").append('\n');
        sb.append('\n');
        sb.append("    static String pad(int code, int digits) {").append('\n');
        sb.append("        long mod = (long) Math.pow(10, digits);").append('\n');
        sb.append("        return String.format(\"%0\" + digits + \"d\", code % mod);").append('\n');
        sb.append("    }").append('\n');
        sb.append('\n');
        sb.append("    static String totp(String secret, long now, int digits, int period, String alg) throws Exception {").append('\n');
        sb.append("        byte[] key = b32(secret);").append('\n');
        sb.append("        if (key.length == 0) return \"-\".repeat(digits);").append('\n');
        sb.append("        return pad(truncate(hmac(key, now / 1000 / period, alg)), digits);").append('\n');
        sb.append("    }").append('\n');
        sb.append('\n');
        sb.append("    static String hotp(String secret, long counter, int digits, String alg) throws Exception {").append('\n');
        sb.append("        byte[] key = b32(secret);").append('\n');
        sb.append("        if (key.length == 0) return \"-\".repeat(digits);").append('\n');
        sb.append("        return pad(truncate(hmac(key, counter, alg)), digits);").append('\n');
        sb.append("    }").append('\n');
        sb.append('\n');
        sb.append("    static String steam(String secret, long now, int period) throws Exception {").append('\n');
        sb.append("        byte[] key = b32(secret);").append('\n');
        sb.append("        if (key.length == 0) return \"-----\";").append('\n');
        sb.append("        long value = truncate(hmac(key, now / 1000 / period, \"SHA1\")) & 0x7FFFFFFFL;").append('\n');
        sb.append("        StringBuilder sb = new StringBuilder(5);").append('\n');
        sb.append("        for (int i = 0; i < 5; i++) { sb.append(STEAM.charAt((int) (value % STEAM.length()))); value /= STEAM.length(); }").append('\n');
        sb.append("        return sb.toString();").append('\n');
        sb.append("    }").append('\n');
        sb.append('\n');
        sb.append("    // Yandex：key = SHA-256(PIN ‖ 密钥前 16 字节)，首字节为 0 就去掉；").append('\n');
        sb.append("    // 再 HMAC-SHA256（C = 秒/30），63 位截断取模 26^8，映射成 8 个小写字母。").append('\n');
        sb.append("    static String yandex(String secret, String pin, long now) throws Exception {").append('\n');
        sb.append("        byte[] base = b32(secret);").append('\n');
        sb.append("        if (base.length == 0) return \"--------\";").append('\n');
        sb.append("        int n = Math.min(16, base.length);").append('\n');
        sb.append("        byte[] body = Arrays.copyOfRange(base, 0, n);").append('\n');
        sb.append("        byte[] pinBytes = pin.getBytes(\"UTF-8\");").append('\n');
        sb.append("        byte[] combined = new byte[pinBytes.length + n];").append('\n');
        sb.append("        System.arraycopy(pinBytes, 0, combined, 0, pinBytes.length);").append('\n');
        sb.append("        System.arraycopy(body, 0, combined, pinBytes.length, n);").append('\n');
        sb.append("        byte[] key = MessageDigest.getInstance(\"SHA-256\").digest(combined);").append('\n');
        sb.append("        if (key[0] == 0) key = Arrays.copyOfRange(key, 1, key.length);").append('\n');
        sb.append("        byte[] hash = hmac(key, now / 1000 / 30, \"SHA256\");").append('\n');
        sb.append("        int off = hash[hash.length - 1] & 0x0F;").append('\n');
        sb.append("        long v = 0;").append('\n');
        sb.append("        for (int i = 0; i < 8; i++) v = (v << 8) | (hash[off + i] & 0xFFL);").append('\n');
        sb.append("        v &= Long.MAX_VALUE;").append('\n');
        sb.append("        long m = v % 208827064576L; // 26^8").append('\n');
        sb.append("        char[] out = new char[8];").append('\n');
        sb.append("        for (int i = 7; i >= 0; i--) { out[i] = (char) ('a' + (m % 26)); m /= 26; }").append('\n');
        sb.append("        return new String(out);").append('\n');
        sb.append("    }").append('\n');
        sb.append('\n');
        sb.append("    // mOTP：MD5(十进制计数 ‖ 密钥 ‖ PIN) 的十六进制前 6 位，计数 = 秒 / 10。").append('\n');
        sb.append("    static String motp(String secret, String pin, long now) throws Exception {").append('\n');
        sb.append("        long counter = now / 1000 / 10;").append('\n');
        sb.append("        byte[] d = MessageDigest.getInstance(\"MD5\")").append('\n');
        sb.append("                .digest((counter + secret + pin).getBytes(\"UTF-8\"));").append('\n');
        sb.append("        StringBuilder sb = new StringBuilder();").append('\n');
        sb.append("        for (byte b : d) sb.append(String.format(\"%02x\", b));").append('\n');
        sb.append("        return sb.substring(0, 6).toUpperCase();").append('\n');
        sb.append("    }").append('\n');
        sb.append("}").append('\n');
        return sb.toString();
    }

    private final String javaStr(String s) {
        StringBuilder sb = new StringBuilder();
        sb.append(Typography.quote);
        int length = s.length();
        for (int i = 0; i < length; i++) {
            char c = s.charAt(i);
            switch (c) {
                case '\t':
                    sb.append("\\t");
                    break;
                case '\n':
                    sb.append("\\n");
                    break;
                case '\r':
                    sb.append("\\r");
                    break;
                case '\"':
                    sb.append("\\\"");
                    break;
                case '\\':
                    sb.append("\\\\");
                    break;
                default:
                    sb.append(c);
                    break;
            }
        }
        sb.append(Typography.quote);
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    public static /* synthetic */ String html$default(Export export, List list, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 3;
        }
        return export.html(list, i);
    }

    public final String html(List<Account> accounts, int group) {
        Object m6506constructorimpl;
        String str;
        Iterable iterable;
        int i;
        Iterable iterable2;
        int i2;
        Iterator it;
        String str2;
        int i3;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        StringBuilder append;
        String str12;
        Intrinsics.checkNotNullParameter(accounts, "accounts");
        List<Account> list = accounts;
        int i4 = 0;
        Iterable iterable3 = list;
        Collection arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i5 = 0;
        int i6 = 0;
        Iterator it2 = iterable3.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            int i7 = i6 + 1;
            if (i6 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Account account = (Account) next;
            Export export = INSTANCE;
            try {
                Result.Companion companion = Result.INSTANCE;
                m6506constructorimpl = Result.m6506constructorimpl(QrKt.encodeQrBitmap(QrKt.otpAuthUri(account), 420));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                m6506constructorimpl = Result.m6506constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m6512isFailureimpl(m6506constructorimpl)) {
                m6506constructorimpl = null;
            }
            Bitmap bitmap = (Bitmap) m6506constructorimpl;
            if (bitmap == null || (str = INSTANCE.dataUri(bitmap)) == null) {
                str = "";
            }
            String typeTag = DataKt.typeTag(account.getType());
            if (account.isSteam()) {
                str2 = "Steam Guard（5 位字母 · SHA-1）";
                iterable = list;
                i = i4;
                iterable2 = iterable3;
                i2 = i5;
                it = it2;
            } else if (account.isHotp()) {
                iterable = list;
                i = i4;
                iterable2 = iterable3;
                i2 = i5;
                it = it2;
                str2 = "HOTP（" + account.getDigits() + " 位数字 · " + DataKt.algLabel(account.getAlgorithm()) + " · 从计数器 " + account.getCounter() + " 开始）";
            } else {
                iterable = list;
                i = i4;
                iterable2 = iterable3;
                i2 = i5;
                it = it2;
                if (account.isYandex()) {
                    str2 = "Yandex（8 位字母 · SHA-256 · 30 秒）";
                } else if (account.isMotp()) {
                    str2 = "mOTP（6 位 · MD5 · 10 秒）";
                } else {
                    str2 = account.isChars() ? "字符（本应用自研 · 数字+大小写字母+符号 · " + DataKt.getCodeLength(account) + " 位）" : "TOTP（" + DataKt.getCodeLength(account) + " 位数字 · " + DataKt.algLabel(account.getAlgorithm()) + "）";
                }
            }
            if (account.isChars()) {
                i3 = 0;
            } else {
                if (!account.isSteam() && !account.isHotp()) {
                    i3 = RangesKt.coerceIn(group, 2, 4);
                }
                i3 = 3;
            }
            int period = account.isHotp() ? 0 : account.getPeriod();
            String esc = INSTANCE.esc(account.getSecret());
            String type = account.getType();
            int codeLength = DataKt.getCodeLength(account);
            String algorithm = (account.isSteam() || account.isMotp()) ? DataKt.ALG_SHA1 : account.getAlgorithm();
            String esc2 = INSTANCE.esc(account.getPin());
            long counter = account.getCounter();
            String esc3 = INSTANCE.esc(account.getIssuer());
            String esc4 = INSTANCE.esc(account.getAccount());
            Collection collection = arrayList;
            String esc5 = INSTANCE.esc(account.getIssuer());
            if (typeTag.length() > 0) {
                str4 = str2;
                str3 = esc5;
                str5 = "<span class='tag'>" + typeTag + "</span>";
            } else {
                str3 = esc5;
                str4 = str2;
                str5 = "";
            }
            String esc6 = INSTANCE.esc(account.getAccount());
            if (account.isHotp()) {
                str8 = esc6;
                str6 = str5;
                str7 = esc4;
                str9 = "<span class='cnt'>计数 " + account.getCounter() + "</span>";
            } else {
                str6 = str5;
                str7 = esc4;
                str8 = esc6;
                str9 = "<span class='sec'>--</span><small>秒</small>";
            }
            String esc7 = INSTANCE.esc(account.getIssuer());
            String str13 = account.isHotp() ? "<div class='hotpbar'><button class='next' onclick='nextHotp(this)'>下一个</button><span class='hint'>点一次计数器加一，服务端也是用一次算一次</span></div>" : "<div class='bar'><i></i></div>";
            String str14 = str.length() > 0 ? "<img alt='二维码' src='" + str + "'>" : "";
            if (account.isHotp()) {
                str11 = str14;
                str10 = str13;
                append = new StringBuilder().append("计数器：").append(account.getCounter());
                str12 = " · ";
            } else {
                str10 = str13;
                str11 = str14;
                append = new StringBuilder().append("周期：").append(account.getPeriod());
                str12 = " 秒 · ";
            }
            collection.add(StringsKt.trimIndent("\n            <section class=\"card\" data-secret=\"" + esc + "\" data-type=\"" + type + "\" data-digits=\"" + codeLength + "\" data-period=\"" + period + "\" data-alg=\"" + algorithm + "\" data-group=\"" + i3 + "\" data-pin=\"" + esc2 + "\" data-counter=\"" + counter + "\" data-name=\"" + esc3 + "：" + str7 + "\">\n              <div class=\"head\">\n                <div class=\"who\">\n                  <div class=\"issuer\">" + str3 + str6 + "</div>\n                  <div class=\"account\">" + str8 + "</div>\n                </div>\n                <div class=\"left\">" + str9 + "</div>\n              </div>\n              <div class=\"code\" onclick=\"copyCode(this)\" data-name=\"" + esc7 + "\" title=\"点一下复制\">------</div>\n              " + str10 + "\n              <details>\n                <summary>密钥与二维码</summary>\n                <div class=\"qr\">\n                  " + str11 + "\n                  <div class=\"meta\">\n                    <div>类型：" + str4 + "</div>\n                    <div>" + append.append(str12).toString() + "分组：" + i3 + " 位一组</div>\n                    " + (account.getPin().length() > 0 ? "<div>PIN：" + INSTANCE.esc(account.getPin()) + "</div>" : "") + "\n                    <div class=\"secret\">" + INSTANCE.esc(account.getSecret()) + "</div>\n                  </div>\n                </div>\n              </details>\n            </section>\n            "));
            arrayList = collection;
            i4 = i;
            list = iterable;
            iterable3 = iterable2;
            i5 = i2;
            it2 = it;
            i6 = i7;
        }
        String cards = CollectionsKt.joinToString$default((List) arrayList, "\n", null, null, 0, null, null, 62, null);
        return StringsKt.trimIndent("\n<!DOCTYPE html>\n<html lang=\"zh-CN\">\n<head>\n<meta charset=\"utf-8\">\n<meta name=\"viewport\" content=\"width=device-width,initial-scale=1,viewport-fit=cover\">\n<title>玻璃身份验证器 · 明文导出</title>\n<style>\n  :root{color-scheme:dark}\n  *{box-sizing:border-box;-webkit-tap-highlight-color:transparent}\n  body{margin:0;padding:18px 14px 40px;font-family:-apple-system,BlinkMacSystemFont,\"Segoe UI\",\"PingFang SC\",\"Microsoft YaHei\",sans-serif;\n       background:radial-gradient(1200px 600px at 10% -10%,#1b2a5e 0%,#0a0d18 45%,#05070d 100%);color:#fff;min-height:100vh}\n  h1{font-size:20px;margin:6px 0 4px}\n  .sub{color:#9aa3b8;font-size:12px;line-height:1.6;margin-bottom:16px}\n  .warn{border:1px solid #ff5a5a55;background:#ff5a5a14;color:#ffb3b3;border-radius:14px;padding:10px 12px;font-size:12px;line-height:1.6;margin-bottom:16px}\n  .grid{display:grid;gap:12px;grid-template-columns:1fr}\n  @media(min-width:720px){.grid{grid-template-columns:1fr 1fr}}\n  .card{background:rgba(255,255,255,.07);border:1px solid rgba(255,255,255,.12);border-radius:20px;padding:14px 16px;\n        backdrop-filter:blur(18px);-webkit-backdrop-filter:blur(18px);box-shadow:0 10px 30px rgba(0,0,0,.35)}\n  .head{display:flex;align-items:center;gap:10px}\n  .who{flex:1;min-width:0}\n  .issuer{font-size:15px;font-weight:600;display:flex;align-items:center;gap:6px}\n  .tag{font-size:9px;letter-spacing:.5px;padding:1px 5px;border-radius:5px;background:rgba(255,255,255,.12);color:#cfd6e6;font-weight:500}\n  .account{font-size:12px;color:#9aa3b8;margin-top:2px;overflow:hidden;text-overflow:ellipsis;white-space:nowrap}\n  .left{color:#9aa3b8;font-size:12px}\n  .left .sec{font-variant-numeric:tabular-nums;font-size:14px;color:#cfd6e6}\n  .code{margin:12px 0 8px;font-size:34px;font-weight:700;letter-spacing:.18em;font-variant-numeric:tabular-nums;cursor:pointer;user-select:all}\n  .code.hot{color:#ff453a}\n  .bar{height:3px;border-radius:2px;background:rgba(255,255,255,.13);overflow:hidden}\n  .bar i{display:block;height:100%;width:100%;background:#4c9aff;border-radius:2px}\n  .bar i.hot{background:#ff6b6b}\n  .hotpbar{display:flex;align-items:center;gap:10px;margin-top:2px}\n  .hotpbar .next{font:inherit;font-size:13px;padding:6px 14px;border-radius:999px;border:0;cursor:pointer;\n                 background:#0a84ff;color:#fff}\n  .hotpbar .hint{font-size:11px;color:#9aa3b8;line-height:1.5}\n  .left .cnt{font-size:12px;color:#cfd6e6}\n  details{margin-top:10px}\n  summary{cursor:pointer;color:#9aa3b8;font-size:12px;outline:none}\n  .qr{display:flex;gap:12px;align-items:center;margin-top:10px}\n  .qr img{width:120px;height:120px;border-radius:10px;background:#fff;padding:6px}\n  .meta{font-size:12px;color:#9aa3b8;line-height:1.8;min-width:0}\n  .secret{word-break:break-all;color:#cfd6e6;font-family:ui-monospace,Menlo,Consolas,monospace}\n  .toast{position:fixed;left:50%;bottom:26px;transform:translateX(-50%) translateY(20px);opacity:0;transition:.25s;\n         background:#0a84ff;color:#fff;font-size:13px;padding:8px 16px;border-radius:999px;pointer-events:none}\n  .toast.on{opacity:1;transform:translateX(-50%) translateY(0)}\n</style>\n</head>\n<body>\n<h1>玻璃身份验证器</h1>\n<div class=\"sub\">明文导出 · " + stamp() + " · 共 " + accounts.size() + " 个账户<br>这个页面自己算验证码，不联网、不上传任何东西。</div>\n<div class=\"warn\">⚠️ 文件里是未加密的密钥。用完请删掉，别放到网盘或聊天记录里。</div>\n<div class=\"grid\">\n" + cards + "\n</div>\n<div class=\"toast\" id=\"toast\">已复制</div>\n<script>\nvar A=\"ABCDEFGHIJKLMNOPQRSTUVWXYZ234567\", S=\"23456789BCDFGHJKMNPQRTVWXY\";\nfunction b32(str){\n  str=str.replace(/[\\s=]/g,\"\").toUpperCase();\n  var out=[],buf=0,bits=0;\n  for(var i=0;i<str.length;i++){\n    var v=A.indexOf(str.charAt(i)); if(v<0) continue;\n    buf=(buf<<5)|v; bits+=5;\n    if(bits>=8){ out.push((buf>>(bits-8))&255); bits-=8; }\n  }\n  return out;\n}\n/* 纯 JS SHA-1：没有 WebCrypto 的环境（老的 WebView、http 页面）靠它兜底 */\nfunction sha1(bytes){\n  var ml=bytes.length*8;\n  var b=bytes.slice(0);\n  b.push(0x80);\n  while(b.length%64!=56) b.push(0);\n  var hi=Math.floor(ml/4294967296), lo=ml>>>0;\n  b.push((hi>>>24)&255,(hi>>>16)&255,(hi>>>8)&255,hi&255);\n  b.push((lo>>>24)&255,(lo>>>16)&255,(lo>>>8)&255,lo&255);\n  var h0=0x67452301,h1=0xEFCDAB89,h2=0x98BADCFE,h3=0x10325476,h4=0xC3D2E1F0;\n  var w=new Array(80);\n  for(var i=0;i<b.length;i+=64){\n    for(var j=0;j<16;j++) w[j]=(b[i+j*4]<<24)|(b[i+j*4+1]<<16)|(b[i+j*4+2]<<8)|b[i+j*4+3];\n    for(var j=16;j<80;j++){ var x=w[j-3]^w[j-8]^w[j-14]^w[j-16]; w[j]=(x<<1)|(x>>>31); }\n    var a=h0,bb=h1,c=h2,d=h3,e=h4;\n    for(var j=0;j<80;j++){\n      var f,k;\n      if(j<20){ f=(bb&c)|((~bb)&d); k=0x5A827999; }\n      else if(j<40){ f=bb^c^d; k=0x6ED9EBA1; }\n      else if(j<60){ f=(bb&c)|(bb&d)|(c&d); k=0x8F1BBCDC; }\n      else { f=bb^c^d; k=0xCA62C1D6; }\n      var t=((a<<5)|(a>>>27))+f+e+k+w[j];\n      e=d; d=c; c=((bb<<30)|(bb>>>2)); bb=a; a=t;\n    }\n    h0=(h0+a)|0; h1=(h1+bb)|0; h2=(h2+c)|0; h3=(h3+d)|0; h4=(h4+e)|0;\n  }\n  var out=[];\n  [h0,h1,h2,h3,h4].forEach(function(x){\n    out.push((x>>>24)&255,(x>>>16)&255,(x>>>8)&255,x&255);\n  });\n  return out;\n}\nfunction hmacSha1Pure(key,msg){\n  var block=64;\n  if(key.length>block) key=sha1(key);\n  var k=new Array(block); for(var i=0;i<block;i++) k[i]=key[i]||0;\n  var o=new Array(block), n=new Array(block);\n  for(var i=0;i<block;i++){ o[i]=k[i]^0x5c; n[i]=k[i]^0x36; }\n  return sha1(o.concat(sha1(n.concat(msg))));\n}\n/* 摘要统一走 WebCrypto；它不支持时只有 SHA-1 还能用纯 JS 算 */\nasync function macOf(card, msg, keyOverride, algOverride){\n  var alg=algOverride||card.getAttribute(\"data-alg\")||\"SHA1\";\n  var key=keyOverride||b32(card.getAttribute(\"data-secret\"));\n  var subtle=window.crypto&&window.crypto.subtle;\n  if(subtle){\n    var name=alg==\"SHA256\"?\"SHA-256\":alg==\"SHA512\"?\"SHA-512\":\"SHA-1\";\n    try{\n      var k=await subtle.importKey(\"raw\",new Uint8Array(key),{name:\"HMAC\",hash:{name:name}},false,[\"sign\"]);\n      return new Uint8Array(await subtle.sign(\"HMAC\",k,new Uint8Array(msg)));\n    }catch(e){}\n  }\n  if(alg!=\"SHA1\") throw new Error(\"unsupported\");\n  return new Uint8Array(hmacSha1Pure(key,msg));\n}\n/* 纯 JS MD5：mOTP 要用，而 WebCrypto 压根没有 MD5 */\nvar MD5K=null,MD5S=[7,12,17,22,5,9,14,20,4,11,16,23,6,10,15,21];\nfunction md5bytes(bytes){\n  if(!MD5K){ MD5K=[]; for(var i=0;i<64;i++) MD5K.push(Math.floor(Math.abs(Math.sin(i+1))*4294967296)|0); }\n  var ml=bytes.length*8, b=bytes.slice(0);\n  b.push(0x80);\n  while(b.length%64!=56) b.push(0);\n  var hi=Math.floor(ml/4294967296), lo=ml>>>0;\n  b.push(lo&255,(lo>>>8)&255,(lo>>>16)&255,(lo>>>24)&255);\n  b.push(hi&255,(hi>>>8)&255,(hi>>>16)&255,(hi>>>24)&255);\n  var a0=0x67452301,b0=0xefcdab89,c0=0x98badcfe,d0=0x10325476;\n  for(var i=0;i<b.length;i+=64){\n    var M=[];\n    for(var j=0;j<16;j++) M[j]=b[i+j*4]|(b[i+j*4+1]<<8)|(b[i+j*4+2]<<16)|(b[i+j*4+3]<<24);\n    var A=a0,B=b0,C=c0,D=d0;\n    for(var j=0;j<64;j++){\n      var F,g;\n      if(j<16){ F=(B&C)|(~B&D); g=j; }\n      else if(j<32){ F=(D&B)|(~D&C); g=(5*j+1)%16; }\n      else if(j<48){ F=B^C^D; g=(3*j+5)%16; }\n      else { F=C^(B|~D); g=(7*j)%16; }\n      var t=D; D=C; C=B;\n      var sum=(A+F+MD5K[j]+M[g])|0;\n      var sh=MD5S[(j>>4)*4+(j&3)];\n      B=(B+((sum<<sh)|(sum>>>(32-sh))))|0;\n      A=t;\n    }\n    a0=(a0+A)|0; b0=(b0+B)|0; c0=(c0+C)|0; d0=(d0+D)|0;\n  }\n  var out=[];\n  [a0,b0,c0,d0].forEach(function(x){ out.push(x&255,(x>>>8)&255,(x>>>16)&255,(x>>>24)&255); });\n  return out;\n}\nfunction md5hex(str){\n  var bytes=[];\n  for(var i=0;i<str.length;i++) bytes.push(str.charCodeAt(i)&255);\n  var out=md5bytes(bytes), s=\"\";\n  for(var i=0;i<out.length;i++) s+=(\"0\"+out[i].toString(16)).slice(-2);\n  return s;\n}\nfunction truncate(hash){\n  var off=hash[hash.length-1]&0x0f;\n  return ((hash[off]&0x7f)<<24)|((hash[off+1]&255)<<16)|((hash[off+2]&255)<<8)|(hash[off+3]&255);\n}\n/* Yandex 要 63 位，超出 JS 双精度，必须 BigInt */\nfunction truncateBig(hash){\n  var off=hash[hash.length-1]&0x0f, v=0n;\n  for(var i=0;i<8;i++) v=(v<<8n)|BigInt(hash[off+i]);\n  return v&0x7fffffffffffffffn;\n}\nfunction counterMsg(counter){\n  return [0,0,0,0,(counter/16777216)&255,(counter>>16)&255,(counter>>8)&255,counter&255];\n}\nfunction padCode(n,digits){\n  var s=n.toString();\n  while(s.length<digits) s=\"0\"+s;\n  return s;\n}\nasync function codeFor(card, now){\n  var type=card.getAttribute(\"data-type\"),\n      digits=parseInt(card.getAttribute(\"data-digits\")),\n      period=parseInt(card.getAttribute(\"data-period\"))||30,\n      pin=card.getAttribute(\"data-pin\")||\"\",\n      secret=card.getAttribute(\"data-secret\");\n  if(type==\"motp\"){\n    return md5hex(String(Math.floor(now/1000/10))+secret+pin).slice(0,6).toUpperCase();\n  }\n  if(type==\"yandex\"){\n    var subtle=window.crypto&&window.crypto.subtle;\n    if(!subtle) throw new Error(\"unsupported\");\n    var base=b32(secret), body=base.slice(0,16), p=[];\n    for(var i=0;i<pin.length;i++) p.push(pin.charCodeAt(i)&255);\n    var key=new Uint8Array(await subtle.digest(\"SHA-256\", new Uint8Array(p.concat(body))));\n    if(key[0]===0) key=key.slice(1);\n    var hash=await macOf(card, counterMsg(Math.floor(now/1000/30)), Array.from(key), \"SHA256\");\n    var m=truncateBig(hash)%208827064576n, out=\"\";\n    for(var i=7;i>=0;i--){ out=String.fromCharCode(97+Number(m%26n))+out; m/=26n; }\n    return out;\n  }\n  if(type==\"chars\"){\n    var hash=await macOf(card, counterMsg(Math.floor(now/1000/period)));\n    var T=\"0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz!@#$%^&*()-_=+[]{}<>?/~|\";\n    var size=T.length, limit=256-(256%size), out=\"\", idx=0, blk=hash;\n    while(out.length<digits){\n      if(idx>=blk.length){\n        var subtle=window.crypto&&window.crypto.subtle;\n        if(!subtle) throw new Error(\"unsupported\");\n        blk=new Uint8Array(await subtle.digest(\"SHA-256\", new Uint8Array(blk)));\n        idx=0;\n      }\n      var bt=blk[idx++]&255;\n      if(bt<limit) out+=T.charAt(bt%size);\n    }\n    return out;\n  }\n  var counter=type==\"hotp\"\n    ? parseInt(card.getAttribute(\"data-counter\")||\"0\")\n    : Math.floor(now/1000/period);\n  var bin=truncate(await macOf(card, counterMsg(counter)));\n  if(type==\"steam\"){\n    var v=bin&0x7fffffff, s=\"\";\n    for(var i=0;i<5;i++){ s+=S.charAt(v%S.length); v=Math.floor(v/S.length); }\n    return s;\n  }\n  return padCode(bin%Math.pow(10,digits), digits);\n}\nfunction group(code, card){\n  var n=parseInt(card.getAttribute(\"data-group\")||\"3\");\n  if(!n) return code;\n  var out=[];\n  for(var i=0;i<code.length;i+=n) out.push(code.slice(i,i+n));\n  return out.join(\" \");\n}\nasync function renderCard(card, now){\n  var codeEl=card.querySelector(\".code\");\n  try{\n    var code=await codeFor(card,now);\n    codeEl.textContent=group(code,card);\n    codeEl.setAttribute(\"data-code\",code);\n  }catch(e){\n    codeEl.textContent=\"浏览器不支持该算法\";\n  }\n}\nvar ticking=false;\nasync function tick(){\n  if(ticking) return;\n  ticking=true;\n  var now=Date.now();\n  var cards=document.querySelectorAll(\".card\");\n  for(var i=0;i<cards.length;i++){\n    var card=cards[i];\n    if(card.getAttribute(\"data-type\")==\"hotp\"){\n      var c=card.getAttribute(\"data-counter\")||\"0\";\n      if(card.getAttribute(\"data-step\")!==c){\n        card.setAttribute(\"data-step\",c);\n        await renderCard(card,now);\n      }\n      continue;\n    }\n    var period=parseInt(card.getAttribute(\"data-period\"));\n    var remain=period-Math.floor(now/1000)%period;\n    var step=Math.floor(now/1000/period);\n    var codeEl=card.querySelector(\".code\");\n    var hot=remain<=5;\n    codeEl.classList.toggle(\"hot\",hot);\n    var sec=card.querySelector(\".sec\");\n    if(sec) sec.textContent=remain;\n    var bar=card.querySelector(\".bar i\");\n    if(bar){\n      bar.classList.toggle(\"hot\",hot);\n      var leftMs=period*1000-(now%(period*1000));\n      bar.style.width=(leftMs/(period*1000)*100)+\"%\";\n    }\n    if(card.getAttribute(\"data-step\")!==String(step)){\n      card.setAttribute(\"data-step\",String(step));\n      await renderCard(card,now);\n    }\n  }\n  ticking=false;\n}\nfunction nextHotp(btn){\n  var card=btn.closest(\".card\");\n  var c=parseInt(card.getAttribute(\"data-counter\")||\"0\")+1;\n  card.setAttribute(\"data-counter\",String(c));\n  var cnt=card.querySelector(\".cnt\");\n  if(cnt) cnt.textContent=\"计数 \"+c;\n  card.setAttribute(\"data-step\",\"\");\n  tick();\n}\nfunction copyCode(el){\n  var text=el.getAttribute(\"data-code\");\n  if(!text){ return; }\n  copyOrPrompt(text,el);\n}\nfunction copyOrPrompt(text,el){\n  if(!text){ return; }\n  var done=function(){\n    var t=document.getElementById(\"toast\");\n    t.textContent=\"已复制 \"+(el.getAttribute(\"data-name\")||\"\");\n    t.classList.add(\"on\");\n    setTimeout(function(){ t.classList.remove(\"on\"); },1200);\n  };\n  if(navigator.clipboard&&navigator.clipboard.writeText){\n    navigator.clipboard.writeText(text).then(done,function(){ fallback(text,done); });\n  } else fallback(text,done);\n}\nfunction fallback(text,done){\n  var ta=document.createElement(\"textarea\");\n  ta.value=text; ta.style.position=\"fixed\"; ta.style.opacity=\"0\";\n  document.body.appendChild(ta); ta.select();\n  try{ document.execCommand(\"copy\"); done(); }catch(e){ prompt(\"手动复制\",text); }\n  document.body.removeChild(ta);\n}\ntick(); setInterval(tick,250);\n</script>\n</body>\n</html>\n");
    }

    private final String esc(String s) {
        return StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(s, "&", "&amp;", false, 4, (Object) null), "<", "&lt;", false, 4, (Object) null), ">", "&gt;", false, 4, (Object) null), "\"", "&quot;", false, 4, (Object) null);
    }

    private final String dataUri(Bitmap bitmap) {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, bytes);
        return "data:image/png;base64," + Base64.encodeToString(bytes.toByteArray(), 2);
    }
}
