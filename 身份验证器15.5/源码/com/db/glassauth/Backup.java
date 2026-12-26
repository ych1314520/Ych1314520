package com.db.glassauth;

import android.util.Base64;
import androidx.autofill.HintConstants;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Backup.kt */
@Metadata(m338d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\b\u001a\u00020\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\u0007J\u001c\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007J \u0010\u000f\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0013"}, m339d2 = {"Lcom/db/glassauth/Backup;", "", "<init>", "()V", "ITERATIONS", "", "FORMAT", "", "exportJson", "accounts", "", "Lcom/db/glassauth/Account;", HintConstants.AUTOFILL_HINT_PASSWORD, "importJson", "text", "deriveKey", "", "salt", "iterations", "GlassAuth:app_debug", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m340k = 1, m341mv = {2, 4, 0}, m343xi = 48)
/* loaded from: classes3.dex */
public final class Backup {
    public static final int $stable = 0;
    private static final String FORMAT = "glassauth-backup";
    public static final Backup INSTANCE = new Backup();
    private static final int ITERATIONS = 120000;

    private Backup() {
    }

    public final String exportJson(List<Account> accounts, String password) {
        Intrinsics.checkNotNullParameter(accounts, "accounts");
        Intrinsics.checkNotNullParameter(password, "password");
        JSONArray array = new JSONArray();
        for (Account account : accounts) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("issuer", account.getIssuer());
            jSONObject.put("account", account.getAccount());
            jSONObject.put("secret", account.getSecret());
            jSONObject.put("digits", account.getDigits());
            jSONObject.put("period", account.getPeriod());
            jSONObject.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, account.getType());
            jSONObject.put("algorithm", account.getAlgorithm());
            jSONObject.put("counter", account.getCounter());
            jSONObject.put("pin", account.getPin());
            array.put(jSONObject);
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("format", "glassauth-accounts");
        jSONObject2.put("version", 1);
        jSONObject2.put("exportedAt", System.currentTimeMillis());
        jSONObject2.put("accounts", array);
        String payload = jSONObject2.toString(2);
        byte[] salt = new byte[16];
        new SecureRandom().nextBytes(salt);
        byte[] iv = new byte[12];
        new SecureRandom().nextBytes(iv);
        byte[] key = deriveKey(password, salt, ITERATIONS);
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, new SecretKeySpec(key, "AES"), new GCMParameterSpec(128, iv));
        Intrinsics.checkNotNull(payload);
        byte[] bytes = payload.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] encrypted = cipher.doFinal(bytes);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("format", FORMAT);
        jSONObject3.put("version", 1);
        jSONObject3.put("kdf", "PBKDF2-HMAC-SHA256");
        jSONObject3.put("iterations", ITERATIONS);
        jSONObject3.put("cipher", "AES-256-GCM");
        jSONObject3.put("salt", Base64.encodeToString(salt, 2));
        jSONObject3.put("iv", Base64.encodeToString(iv, 2));
        jSONObject3.put("data", Base64.encodeToString(encrypted, 2));
        String jSONObject4 = jSONObject3.toString(2);
        Intrinsics.checkNotNullExpressionValue(jSONObject4, "toString(...)");
        return jSONObject4;
    }

    public final List<Account> importJson(String text, String password) {
        Object m6506constructorimpl;
        Object m6506constructorimpl2;
        JSONObject payload;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(password, "password");
        try {
            Result.Companion companion = Result.INSTANCE;
            Backup backup = this;
            m6506constructorimpl = Result.m6506constructorimpl(new JSONObject(text));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            m6506constructorimpl = Result.m6506constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m6509exceptionOrNullimpl(m6506constructorimpl) != null) {
            throw new BackupException(LocKt.m334S("s056"));
        }
        JSONObject envelope = (JSONObject) m6506constructorimpl;
        if (!Intrinsics.areEqual(envelope.optString("format"), FORMAT)) {
            throw new BackupException(LocKt.m334S("s057"));
        }
        byte[] salt = Base64.decode(envelope.getString("salt"), 2);
        byte[] iv = Base64.decode(envelope.getString("iv"), 2);
        byte[] data = Base64.decode(envelope.getString("data"), 2);
        int iterations = envelope.optInt("iterations", ITERATIONS);
        Intrinsics.checkNotNull(salt);
        byte[] key = deriveKey(password, salt, iterations);
        try {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(2, new SecretKeySpec(key, "AES"), new GCMParameterSpec(128, iv));
            byte[] plain = cipher.doFinal(data);
            try {
                Result.Companion companion3 = Result.INSTANCE;
                Backup backup2 = this;
                Intrinsics.checkNotNull(plain);
                m6506constructorimpl2 = Result.m6506constructorimpl(new JSONObject(new String(plain, Charsets.UTF_8)));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                m6506constructorimpl2 = Result.m6506constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m6509exceptionOrNullimpl(m6506constructorimpl2) != null) {
                throw new BackupException(LocKt.m334S("s059"));
            }
            JSONObject payload2 = (JSONObject) m6506constructorimpl2;
            JSONArray array = payload2.optJSONArray("accounts");
            if (array == null) {
                throw new BackupException(LocKt.m334S("s060"));
            }
            ArrayList result = new ArrayList(array.length());
            int i = 0;
            int length = array.length();
            while (i < length) {
                JSONObject item = array.optJSONObject(i);
                if (item == null) {
                    payload = payload2;
                } else {
                    payload = payload2;
                    String secret = item.optString("secret");
                    String optString = item.optString(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY);
                    String type = DataKt.getKNOWN_TYPES().contains(optString) ? optString : null;
                    if (type == null) {
                        type = DataKt.TYPE_TOTP;
                    }
                    if (!Intrinsics.areEqual(type, DataKt.TYPE_MOTP)) {
                        Intrinsics.checkNotNull(secret);
                        if (!DataKt.isBase32(secret)) {
                        }
                    }
                    Intrinsics.checkNotNull(secret);
                    if (!StringsKt.isBlank(secret)) {
                        String type2 = type;
                        long currentTimeMillis = System.currentTimeMillis() + i;
                        String optString2 = item.optString("issuer");
                        if (StringsKt.isBlank(optString2)) {
                            optString2 = LocKt.m334S("s010");
                        }
                        Intrinsics.checkNotNullExpressionValue(optString2, "ifBlank(...)");
                        String str = optString2;
                        String optString3 = item.optString("account");
                        if (StringsKt.isBlank(optString3)) {
                            optString3 = LocKt.m334S("s011");
                        }
                        Intrinsics.checkNotNullExpressionValue(optString3, "ifBlank(...)");
                        String str2 = optString3;
                        String upperCase = secret.toUpperCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                        int optInt = item.optInt("digits", 6);
                        int optInt2 = item.optInt("period", 30);
                        String optString4 = item.optString("algorithm");
                        Intrinsics.checkNotNullExpressionValue(optString4, "optString(...)");
                        String upperCase2 = optString4.toUpperCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                        String str3 = Intrinsics.areEqual(upperCase2, DataKt.ALG_SHA256) ? DataKt.ALG_SHA256 : Intrinsics.areEqual(upperCase2, DataKt.ALG_SHA512) ? DataKt.ALG_SHA512 : DataKt.ALG_SHA1;
                        long optLong = item.optLong("counter", 0L);
                        String optString5 = item.optString("pin");
                        Intrinsics.checkNotNullExpressionValue(optString5, "optString(...)");
                        result.add(new Account(currentTimeMillis, str, str2, upperCase, optInt, optInt2, type2, str3, optLong, optString5));
                    }
                }
                i++;
                payload2 = payload;
            }
            if (result.isEmpty()) {
                throw new BackupException(LocKt.m334S("s061"));
            }
            return result;
        } catch (Exception e) {
            throw new BackupException(LocKt.m334S("s058"));
        }
    }

    private final byte[] deriveKey(String password, byte[] salt, int iterations) {
        char[] charArray = password.toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        PBEKeySpec spec = new PBEKeySpec(charArray, salt, iterations, 256);
        SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
        byte[] encoded = factory.generateSecret(spec).getEncoded();
        Intrinsics.checkNotNullExpressionValue(encoded, "getEncoded(...)");
        return encoded;
    }
}
