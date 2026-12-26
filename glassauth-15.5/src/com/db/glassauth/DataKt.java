package com.db.glassauth;

import android.content.Context;
import android.content.pm.PackageManager;
import androidx.compose.animation.core.AnimationKt;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.UByte;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* compiled from: Data.kt */
@Metadata(m338d1 = {"\u0000T\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\"\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00010\u00132\u0006\u0010\u0015\u001a\u00020\u0001H\u0000\u001a\u0010\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u0001H\u0000\u001a\u0010\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u0001H\u0000\u001a\u0010\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u0001H\u0000\u001a\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0001H\u0000\u001a\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u001d\u001a\u00020\u0001H\u0000\u001a\u0010\u0010 \u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\"H\u0002\u001a \u0010#\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u0018\u001a\u00020\u0001H\u0002\u001a\u0010\u0010%\u001a\u00020\u00142\u0006\u0010&\u001a\u00020\u001cH\u0002\u001a\u0010\u0010'\u001a\u00020\"2\u0006\u0010&\u001a\u00020\u001cH\u0002\u001a6\u0010(\u001a\u00020\u00012\u0006\u0010)\u001a\u00020\u00012\u0006\u0010*\u001a\u00020\"2\b\b\u0002\u0010+\u001a\u00020\u00142\b\b\u0002\u0010,\u001a\u00020\u00142\b\b\u0002\u0010\u0018\u001a\u00020\u0001H\u0000\u001a,\u0010-\u001a\u00020\u00012\u0006\u0010)\u001a\u00020\u00012\u0006\u0010!\u001a\u00020\"2\b\b\u0002\u0010+\u001a\u00020\u00142\b\b\u0002\u0010\u0018\u001a\u00020\u0001H\u0000\u001a\u0018\u0010.\u001a\u00020\u00012\u0006\u0010/\u001a\u00020\u00142\u0006\u0010+\u001a\u00020\u0014H\u0002\u001a\"\u00101\u001a\u00020\u00012\u0006\u0010)\u001a\u00020\u00012\u0006\u0010*\u001a\u00020\"2\b\b\u0002\u0010,\u001a\u00020\u0014H\u0000\u001a \u00102\u001a\u00020\u00012\u0006\u0010)\u001a\u00020\u00012\u0006\u00103\u001a\u00020\u00012\u0006\u0010*\u001a\u00020\"H\u0000\u001a \u00104\u001a\u00020\u00012\u0006\u0010)\u001a\u00020\u00012\u0006\u00103\u001a\u00020\u00012\u0006\u0010*\u001a\u00020\"H\u0000\u001a6\u00106\u001a\u00020\u00012\u0006\u0010)\u001a\u00020\u00012\u0006\u0010*\u001a\u00020\"2\b\b\u0002\u00107\u001a\u00020\u00142\b\b\u0002\u0010,\u001a\u00020\u00142\b\b\u0002\u0010\u0018\u001a\u00020\u0001H\u0000\u001a\u0018\u00108\u001a\u00020\u00012\u0006\u00109\u001a\u00020:2\u0006\u0010*\u001a\u00020\"H\u0000\u001a\u001a\u0010>\u001a\u0004\u0018\u00010:2\u0006\u0010?\u001a\u00020\u00012\u0006\u0010@\u001a\u00020\"H\u0000\u001a\u0010\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020DH\u0000\u001a\u0010\u0010E\u001a\u00020\u00012\u0006\u00107\u001a\u00020\u0014H\u0002\u001a\u0010\u0010F\u001a\u00020\u001f2\u0006\u0010C\u001a\u00020DH\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\"\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u000fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u000e\u0010\u001a\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00100\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00105\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0018\u0010;\u001a\u00020\u0014*\u00020:8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=¨\u0006G"}, m339d2 = {"TYPE_TOTP", "", "TYPE_STEAM", "TYPE_HOTP", "TYPE_YANDEX", "TYPE_MOTP", "TYPE_CHARS", "ALG_SHA1", "ALG_SHA256", "ALG_SHA512", "KNOWN_TYPES", "", "getKNOWN_TYPES", "()Ljava/util/Set;", "ALL_TYPES", "", "getALL_TYPES", "()Ljava/util/List;", "defaultsOf", "Lkotlin/Triple;", "", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "typeTag", "macOf", "algorithm", "algLabel", "BASE32", "base32Decode", "", "input", "isBase32", "", "counterBytes", "counter", "", "hmacDigest", "key", "truncate", "hash", "truncate64", "totpCode", "secret", "timeMillis", "digits", "period", "hotpCode", "digitsCode", "binary", "STEAM_ALPHABET", "steamCode", "yandexCode", "pin", "motpCode", "CHARSET", "charsCode", "length", "codeFor", "account", "Lcom/db/glassauth/Account;", "codeLength", "getCodeLength", "(Lcom/db/glassauth/Account;)I", "parseOtpAuth", "uri", "id", "seedDemoAccount", "", "context", "Landroid/content/Context;", "randomBase32", "isTelevision", "GlassAuth:app_debug"}, m340k = 2, m341mv = {2, 4, 0}, m343xi = 48)
/* loaded from: classes3.dex */
public final class DataKt {
    public static final String ALG_SHA1 = "SHA1";
    public static final String ALG_SHA256 = "SHA256";
    public static final String ALG_SHA512 = "SHA512";
    private static final String BASE32 = "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567";
    private static final String CHARSET = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz!@#$%^&*()-_=+[]{}<>?/~|";
    private static final String STEAM_ALPHABET = "23456789BCDFGHJKMNPQRTVWXY";
    public static final String TYPE_TOTP = "totp";
    public static final String TYPE_STEAM = "steam";
    public static final String TYPE_HOTP = "hotp";
    public static final String TYPE_YANDEX = "yandex";
    public static final String TYPE_MOTP = "motp";
    public static final String TYPE_CHARS = "chars";
    private static final Set<String> KNOWN_TYPES = SetsKt.setOf((Object[]) new String[]{TYPE_TOTP, TYPE_STEAM, TYPE_HOTP, TYPE_YANDEX, TYPE_MOTP, TYPE_CHARS});
    private static final List<String> ALL_TYPES = CollectionsKt.listOf((Object[]) new String[]{TYPE_TOTP, TYPE_HOTP, TYPE_STEAM, TYPE_YANDEX, TYPE_MOTP, TYPE_CHARS});

    public static final Set<String> getKNOWN_TYPES() {
        return KNOWN_TYPES;
    }

    public static final List<String> getALL_TYPES() {
        return ALL_TYPES;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public static final Triple<Integer, Integer, String> defaultsOf(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        switch (type.hashCode()) {
            case -737882127:
                if (type.equals(TYPE_YANDEX)) {
                    return new Triple<>(8, 30, ALG_SHA256);
                }
                break;
            case 3357598:
                if (type.equals(TYPE_MOTP)) {
                    return new Triple<>(6, 10, ALG_SHA1);
                }
                break;
            case 94623709:
                if (type.equals(TYPE_CHARS)) {
                    return new Triple<>(8, 30, ALG_SHA1);
                }
                break;
            case 109760848:
                if (type.equals(TYPE_STEAM)) {
                    return new Triple<>(5, 30, ALG_SHA1);
                }
                break;
        }
        return new Triple<>(6, 30, ALG_SHA1);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0049 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String typeTag(java.lang.String r1) {
        /*
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            int r0 = r1.hashCode()
            switch(r0) {
                case -737882127: goto L3d;
                case 3208643: goto L31;
                case 3357598: goto L25;
                case 94623709: goto L19;
                case 109760848: goto Ld;
                default: goto Lc;
            }
        Lc:
            goto L49
        Ld:
            java.lang.String r0 = "steam"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L16
            goto Lc
        L16:
            java.lang.String r0 = "STEAM"
            goto L4b
        L19:
            java.lang.String r0 = "chars"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L22
            goto Lc
        L22:
            java.lang.String r0 = "CHARS"
            goto L4b
        L25:
            java.lang.String r0 = "motp"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L2e
            goto Lc
        L2e:
            java.lang.String r0 = "MOTP"
            goto L4b
        L31:
            java.lang.String r0 = "hotp"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L3a
            goto Lc
        L3a:
            java.lang.String r0 = "HOTP"
            goto L4b
        L3d:
            java.lang.String r0 = "yandex"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L46
            goto Lc
        L46:
            java.lang.String r0 = "YANDEX"
            goto L4b
        L49:
            java.lang.String r0 = ""
        L4b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.db.glassauth.DataKt.typeTag(java.lang.String):java.lang.String");
    }

    public static final String macOf(String algorithm) {
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        return Intrinsics.areEqual(algorithm, ALG_SHA256) ? "HmacSHA256" : Intrinsics.areEqual(algorithm, ALG_SHA512) ? "HmacSHA512" : "HmacSHA1";
    }

    public static final String algLabel(String algorithm) {
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        return Intrinsics.areEqual(algorithm, ALG_SHA256) ? "SHA-256" : Intrinsics.areEqual(algorithm, ALG_SHA512) ? "SHA-512" : "SHA-1";
    }

    public static final byte[] base32Decode(String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        String cleaned = StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.trim((CharSequence) input).toString(), " ", "", false, 4, (Object) null), "=", "", false, 4, (Object) null), "-", "", false, 4, (Object) null).toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(cleaned, "toUpperCase(...)");
        int buffer = 0;
        int bits = 0;
        ArrayList out = new ArrayList((cleaned.length() * 5) / 8);
        int length = cleaned.length();
        for (int i = 0; i < length; i++) {
            char c = cleaned.charAt(i);
            int value = StringsKt.indexOf$default((CharSequence) BASE32, c, 0, false, 6, (Object) null);
            if (value >= 0) {
                buffer = (buffer << 5) | value;
                bits += 5;
                if (bits >= 8) {
                    out.add(Byte.valueOf((byte) ((buffer >> (bits - 8)) & 255)));
                    bits -= 8;
                }
            }
        }
        return CollectionsKt.toByteArray(out);
    }

    public static final boolean isBase32(String input) {
        CharSequence charSequence;
        Intrinsics.checkNotNullParameter(input, "input");
        String cleaned = StringsKt.replace$default(StringsKt.replace$default(StringsKt.trim((CharSequence) input).toString(), " ", "", false, 4, (Object) null), "=", "", false, 4, (Object) null).toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(cleaned, "toUpperCase(...)");
        if (cleaned.length() > 0) {
            String str = cleaned;
            int i = 0;
            while (true) {
                if (i < str.length()) {
                    if (!(StringsKt.indexOf$default((CharSequence) BASE32, str.charAt(i), 0, false, 6, (Object) null) >= 0)) {
                        charSequence = null;
                        break;
                    }
                    i++;
                } else {
                    charSequence = 1;
                    break;
                }
            }
            if (charSequence != null && cleaned.length() >= 8) {
                return true;
            }
        }
        return false;
    }

    private static final byte[] counterBytes(long counter) {
        byte[] bArr = new byte[8];
        for (int i = 0; i < 8; i++) {
            bArr[i] = (byte) (counter >>> (56 - (i * 8)));
        }
        return bArr;
    }

    private static final byte[] hmacDigest(byte[] key, long counter, String algorithm) {
        String macName = macOf(algorithm);
        Mac mac = Mac.getInstance(macName);
        mac.init(new SecretKeySpec(key, macName));
        byte[] doFinal = mac.doFinal(counterBytes(counter));
        Intrinsics.checkNotNullExpressionValue(doFinal, "doFinal(...)");
        return doFinal;
    }

    private static final int truncate(byte[] hash) {
        int offset = hash[hash.length - 1] & 15;
        return ((hash[offset] & ByteCompanionObject.MAX_VALUE) << 24) | ((hash[offset + 1] & UByte.MAX_VALUE) << 16) | ((hash[offset + 2] & UByte.MAX_VALUE) << 8) | (hash[offset + 3] & UByte.MAX_VALUE);
    }

    private static final long truncate64(byte[] hash) {
        int offset = hash[hash.length - 1] & 15;
        long value = 0;
        for (int i = 0; i < 8; i++) {
            value = (value << 8) | (hash[offset + i] & 255);
        }
        return Long.MAX_VALUE & value;
    }

    public static final String totpCode(String secret, long timeMillis, int digits, int period, String algorithm) {
        Intrinsics.checkNotNullParameter(secret, "secret");
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        byte[] key = base32Decode(secret);
        return key.length == 0 ? StringsKt.repeat("-", digits) : digitsCode(truncate(hmacDigest(key, (timeMillis / 1000) / period, algorithm)), digits);
    }

    public static /* synthetic */ String hotpCode$default(String str, long j, int i, String str2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 6;
        }
        if ((i2 & 8) != 0) {
            str2 = ALG_SHA1;
        }
        return hotpCode(str, j, i, str2);
    }

    public static final String hotpCode(String secret, long counter, int digits, String algorithm) {
        Intrinsics.checkNotNullParameter(secret, "secret");
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        byte[] key = base32Decode(secret);
        return key.length == 0 ? StringsKt.repeat("-", digits) : digitsCode(truncate(hmacDigest(key, counter, algorithm)), digits);
    }

    private static final String digitsCode(int binary, int digits) {
        long mod;
        switch (digits) {
            case 7:
                mod = 10000000;
                break;
            case 8:
                mod = 100000000;
                break;
            default:
                mod = AnimationKt.MillisToNanos;
                break;
        }
        return StringsKt.padStart(String.valueOf(binary % mod), digits, '0');
    }

    public static /* synthetic */ String steamCode$default(String str, long j, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 30;
        }
        return steamCode(str, j, i);
    }

    public static final String steamCode(String secret, long timeMillis, int period) {
        Intrinsics.checkNotNullParameter(secret, "secret");
        byte[] key = base32Decode(secret);
        if (key.length == 0) {
            return "-----";
        }
        int binary = truncate(hmacDigest(key, (timeMillis / 1000) / period, ALG_SHA1));
        StringBuilder sb = new StringBuilder(5);
        for (int i = 0; i < 5; i++) {
            sb.append(STEAM_ALPHABET.charAt(binary % 26));
            binary /= 26;
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    public static final String yandexCode(String secret, String pin, long timeMillis) {
        byte[] body;
        Intrinsics.checkNotNullParameter(secret, "secret");
        Intrinsics.checkNotNullParameter(pin, "pin");
        byte[] base = base32Decode(secret);
        if (base.length == 0) {
            return StringsKt.repeat("-", 8);
        }
        if (base.length >= 16) {
            body = Arrays.copyOf(base, 16);
            Intrinsics.checkNotNullExpressionValue(body, "copyOf(...)");
        } else {
            body = base;
        }
        byte[] bytes = pin.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] combined = ArraysKt.plus(bytes, body);
        byte[] key = MessageDigest.getInstance("SHA-256").digest(combined);
        Intrinsics.checkNotNull(key);
        if (!(key.length == 0) && key[0] == 0) {
            Intrinsics.checkNotNull(key);
            key = ArraysKt.copyOfRange(key, 1, key.length);
        }
        Intrinsics.checkNotNull(key);
        long material = truncate64(hmacDigest(key, (timeMillis / 1000) / 30, ALG_SHA256));
        long value = material % 208827064576L;
        char[] chars = new char[8];
        for (int i = 7; -1 < i; i--) {
            long j = 26;
            chars[i] = (char) (((int) (value % j)) + 97);
            value /= j;
        }
        return new String(chars);
    }

    public static final String motpCode(String secret, String pin, long timeMillis) {
        Intrinsics.checkNotNullParameter(secret, "secret");
        Intrinsics.checkNotNullParameter(pin, "pin");
        long counter = (timeMillis / 1000) / 10;
        MessageDigest md = MessageDigest.getInstance("MD5");
        byte[] bytes = (counter + secret + pin).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] digest = md.digest(bytes);
        Intrinsics.checkNotNull(digest);
        String upperCase = StringsKt.take(ArraysKt.joinToString$default(digest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.db.glassauth.DataKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                CharSequence motpCode$lambda$0;
                motpCode$lambda$0 = DataKt.motpCode$lambda$0(((Byte) obj).byteValue());
                return motpCode$lambda$0;
            }
        }, 30, (Object) null), 6).toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence motpCode$lambda$0(byte it) {
        String format = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(it)}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    /* JADX WARN: Incorrect condition in loop: B:25:0x0071 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String charsCode(java.lang.String r10, long r11, int r13, int r14, java.lang.String r15) {
        /*
            java.lang.String r0 = "secret"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "algorithm"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            byte[] r0 = base32Decode(r10)
            int r1 = r0.length
            if (r1 != 0) goto L13
            r1 = 1
            goto L14
        L13:
            r1 = 0
        L14:
            if (r1 == 0) goto L1f
            java.lang.String r1 = "-"
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            java.lang.String r1 = kotlin.text.StringsKt.repeat(r1, r13)
            return r1
        L1f:
            r1 = 1000(0x3e8, float:1.401E-42)
            long r1 = (long) r1
            long r1 = r11 / r1
            long r3 = (long) r14
            long r1 = r1 / r3
            byte[] r1 = hmacDigest(r0, r1, r15)
            r2 = 86
            r3 = 256(0x100, float:3.59E-43)
            int r4 = r3 % r2
            int r3 = r3 - r4
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r13)
            r5 = 0
            r6 = 0
        L38:
            int r7 = r4.length()
            if (r7 >= r13) goto L6d
            r7 = 16
            if (r6 >= r7) goto L6d
            int r7 = r1.length
            if (r5 < r7) goto L58
            java.lang.String r7 = "SHA-256"
            java.security.MessageDigest r7 = java.security.MessageDigest.getInstance(r7)
            byte[] r7 = r7.digest(r1)
            java.lang.String r8 = "digest(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r8)
            r5 = 0
            int r6 = r6 + 1
            r1 = r7
        L58:
            int r7 = r5 + 1
            r5 = r1[r5]
            r5 = r5 & 255(0xff, float:3.57E-43)
            if (r5 >= r3) goto L6b
            java.lang.String r8 = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz!@#$%^&*()-_=+[]{}<>?/~|"
            int r9 = r5 % r2
            char r8 = r8.charAt(r9)
            r4.append(r8)
        L6b:
            r5 = r7
            goto L38
        L6d:
            int r7 = r4.length()
            if (r7 >= r13) goto L79
            r7 = 48
            r4.append(r7)
            goto L6d
        L79:
            java.lang.String r7 = r4.toString()
            java.lang.String r8 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r8)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.db.glassauth.DataKt.charsCode(java.lang.String, long, int, int, java.lang.String):java.lang.String");
    }

    public static final String codeFor(Account account, long timeMillis) {
        long timeMillis2;
        Intrinsics.checkNotNullParameter(account, "account");
        String type = account.getType();
        switch (type.hashCode()) {
            case -737882127:
                timeMillis2 = timeMillis;
                if (type.equals(TYPE_YANDEX)) {
                    return yandexCode(account.getSecret(), account.getPin(), timeMillis2);
                }
                return totpCode(account.getSecret(), timeMillis2, account.getDigits(), account.getPeriod(), account.getAlgorithm());
            case 3208643:
                timeMillis2 = timeMillis;
                if (type.equals(TYPE_HOTP)) {
                    return hotpCode(account.getSecret(), account.getCounter(), account.getDigits(), account.getAlgorithm());
                }
                return totpCode(account.getSecret(), timeMillis2, account.getDigits(), account.getPeriod(), account.getAlgorithm());
            case 3357598:
                timeMillis2 = timeMillis;
                if (type.equals(TYPE_MOTP)) {
                    return motpCode(account.getSecret(), account.getPin(), timeMillis2);
                }
                return totpCode(account.getSecret(), timeMillis2, account.getDigits(), account.getPeriod(), account.getAlgorithm());
            case 94623709:
                if (type.equals(TYPE_CHARS)) {
                    return charsCode(account.getSecret(), timeMillis, account.getDigits(), account.getPeriod(), account.getAlgorithm());
                }
                break;
            case 109760848:
                if (type.equals(TYPE_STEAM)) {
                    return steamCode(account.getSecret(), timeMillis, account.getPeriod());
                }
                break;
            default:
                timeMillis2 = timeMillis;
                return totpCode(account.getSecret(), timeMillis2, account.getDigits(), account.getPeriod(), account.getAlgorithm());
        }
        timeMillis2 = timeMillis;
        return totpCode(account.getSecret(), timeMillis2, account.getDigits(), account.getPeriod(), account.getAlgorithm());
    }

    public static final int getCodeLength(Account $this$codeLength) {
        Intrinsics.checkNotNullParameter($this$codeLength, "<this>");
        String type = $this$codeLength.getType();
        if (Intrinsics.areEqual(type, TYPE_STEAM)) {
            return 5;
        }
        if (Intrinsics.areEqual(type, TYPE_YANDEX)) {
            return 8;
        }
        return $this$codeLength.getDigits();
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02f0  */
    /* JADX WARN: Type inference failed for: r27v0, types: [com.db.glassauth.Account, java.lang.Object, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.db.glassauth.Account parseOtpAuth(java.lang.String r42, long r43) {
        /*
            Method dump skipped, instructions count: 880
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.db.glassauth.DataKt.parseOtpAuth(java.lang.String, long):com.db.glassauth.Account");
    }

    public static final void seedDemoAccount(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private static final String randomBase32(int length) {
        byte[] bytes = new byte[length];
        new SecureRandom().nextBytes(bytes);
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            sb.append(BASE32.charAt((b & UByte.MAX_VALUE) % 32));
        }
        return sb.toString();
    }

    public static final boolean isTelevision(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        PackageManager pm = context.getPackageManager();
        if (pm.hasSystemFeature("android.software.leanback")) {
            return true;
        }
        int mode = context.getResources().getConfiguration().uiMode & 15;
        return mode == 4;
    }
}
