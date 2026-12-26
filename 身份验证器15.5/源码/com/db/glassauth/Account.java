package com.db.glassauth;

import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Data.kt */
@Metadata(m338d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\tHÆ\u0003J\t\u0010+\u001a\u00020\tHÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003Jm\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u0005HÆ\u0001J\u0014\u00101\u001a\u00020\u001f2\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00103\u001a\u00020\tHÖ\u0081\u0004J\n\u00104\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0011\u0010\u001e\u001a\u00020\u001f8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010 R\u0011\u0010!\u001a\u00020\u001f8F¢\u0006\u0006\u001a\u0004\b!\u0010 R\u0011\u0010\"\u001a\u00020\u001f8F¢\u0006\u0006\u001a\u0004\b\"\u0010 R\u0011\u0010#\u001a\u00020\u001f8F¢\u0006\u0006\u001a\u0004\b#\u0010 R\u0011\u0010$\u001a\u00020\u001f8F¢\u0006\u0006\u001a\u0004\b$\u0010 R\u0011\u0010%\u001a\u00020\u001f8F¢\u0006\u0006\u001a\u0004\b%\u0010 Ê\u0001\f\b6\u0012\b\b7\u0012\u0004\b\u0003\u0010\u0002¨\u00065"}, m339d2 = {"Lcom/db/glassauth/Account;", "", "id", "", "issuer", "", "account", "secret", "digits", "", "period", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "algorithm", "counter", "pin", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", "getId", "()J", "getIssuer", "()Ljava/lang/String;", "getAccount", "getSecret", "getDigits", "()I", "getPeriod", "getType", "getAlgorithm", "getCounter", "getPin", "isSteam", "", "()Z", "isHotp", "isYandex", "isMotp", "isChars", "isTimed", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "toString", "GlassAuth:app_debug", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m340k = 1, m341mv = {2, 4, 0}, m343xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class Account {
    public static final int $stable = 0;
    private final String account;
    private final String algorithm;
    private final long counter;
    private final int digits;
    private final long id;
    private final String issuer;
    private final int period;
    private final String pin;
    private final String secret;
    private final String type;

    public static /* synthetic */ Account copy$default(Account account, long j, String str, String str2, String str3, int i, int i2, String str4, String str5, long j2, String str6, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            j = account.id;
        }
        return account.copy(j, (i3 & 2) != 0 ? account.issuer : str, (i3 & 4) != 0 ? account.account : str2, (i3 & 8) != 0 ? account.secret : str3, (i3 & 16) != 0 ? account.digits : i, (i3 & 32) != 0 ? account.period : i2, (i3 & 64) != 0 ? account.type : str4, (i3 & 128) != 0 ? account.algorithm : str5, (i3 & 256) != 0 ? account.counter : j2, (i3 & 512) != 0 ? account.pin : str6);
    }

    /* renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final String getPin() {
        return this.pin;
    }

    /* renamed from: component2, reason: from getter */
    public final String getIssuer() {
        return this.issuer;
    }

    /* renamed from: component3, reason: from getter */
    public final String getAccount() {
        return this.account;
    }

    /* renamed from: component4, reason: from getter */
    public final String getSecret() {
        return this.secret;
    }

    /* renamed from: component5, reason: from getter */
    public final int getDigits() {
        return this.digits;
    }

    /* renamed from: component6, reason: from getter */
    public final int getPeriod() {
        return this.period;
    }

    /* renamed from: component7, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* renamed from: component8, reason: from getter */
    public final String getAlgorithm() {
        return this.algorithm;
    }

    /* renamed from: component9, reason: from getter */
    public final long getCounter() {
        return this.counter;
    }

    public final Account copy(long id, String issuer, String account, String secret, int digits, int period, String type, String algorithm, long counter, String pin) {
        Intrinsics.checkNotNullParameter(issuer, "issuer");
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(secret, "secret");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        Intrinsics.checkNotNullParameter(pin, "pin");
        return new Account(id, issuer, account, secret, digits, period, type, algorithm, counter, pin);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Account)) {
            return false;
        }
        Account account = (Account) other;
        return this.id == account.id && Intrinsics.areEqual(this.issuer, account.issuer) && Intrinsics.areEqual(this.account, account.account) && Intrinsics.areEqual(this.secret, account.secret) && this.digits == account.digits && this.period == account.period && Intrinsics.areEqual(this.type, account.type) && Intrinsics.areEqual(this.algorithm, account.algorithm) && this.counter == account.counter && Intrinsics.areEqual(this.pin, account.pin);
    }

    public int hashCode() {
        return (((((((((((((((((Long.hashCode(this.id) * 31) + this.issuer.hashCode()) * 31) + this.account.hashCode()) * 31) + this.secret.hashCode()) * 31) + Integer.hashCode(this.digits)) * 31) + Integer.hashCode(this.period)) * 31) + this.type.hashCode()) * 31) + this.algorithm.hashCode()) * 31) + Long.hashCode(this.counter)) * 31) + this.pin.hashCode();
    }

    public String toString() {
        return "Account(id=" + this.id + ", issuer=" + this.issuer + ", account=" + this.account + ", secret=" + this.secret + ", digits=" + this.digits + ", period=" + this.period + ", type=" + this.type + ", algorithm=" + this.algorithm + ", counter=" + this.counter + ", pin=" + this.pin + ")";
    }

    public Account(long id, String issuer, String account, String secret, int digits, int period, String type, String algorithm, long counter, String pin) {
        Intrinsics.checkNotNullParameter(issuer, "issuer");
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(secret, "secret");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        Intrinsics.checkNotNullParameter(pin, "pin");
        this.id = id;
        this.issuer = issuer;
        this.account = account;
        this.secret = secret;
        this.digits = digits;
        this.period = period;
        this.type = type;
        this.algorithm = algorithm;
        this.counter = counter;
        this.pin = pin;
    }

    public /* synthetic */ Account(long j, String str, String str2, String str3, int i, int i2, String str4, String str5, long j2, String str6, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, str, str2, str3, (i3 & 16) != 0 ? 6 : i, (i3 & 32) != 0 ? 30 : i2, (i3 & 64) != 0 ? DataKt.TYPE_TOTP : str4, (i3 & 128) != 0 ? DataKt.ALG_SHA1 : str5, (i3 & 256) != 0 ? 0L : j2, (i3 & 512) != 0 ? "" : str6);
    }

    public final long getId() {
        return this.id;
    }

    public final String getIssuer() {
        return this.issuer;
    }

    public final String getAccount() {
        return this.account;
    }

    public final String getSecret() {
        return this.secret;
    }

    public final int getDigits() {
        return this.digits;
    }

    public final int getPeriod() {
        return this.period;
    }

    public final String getType() {
        return this.type;
    }

    public final String getAlgorithm() {
        return this.algorithm;
    }

    public final long getCounter() {
        return this.counter;
    }

    public final String getPin() {
        return this.pin;
    }

    public final boolean isSteam() {
        return Intrinsics.areEqual(this.type, DataKt.TYPE_STEAM);
    }

    public final boolean isHotp() {
        return Intrinsics.areEqual(this.type, DataKt.TYPE_HOTP);
    }

    public final boolean isYandex() {
        return Intrinsics.areEqual(this.type, DataKt.TYPE_YANDEX);
    }

    public final boolean isMotp() {
        return Intrinsics.areEqual(this.type, DataKt.TYPE_MOTP);
    }

    public final boolean isChars() {
        return Intrinsics.areEqual(this.type, DataKt.TYPE_CHARS);
    }

    public final boolean isTimed() {
        return !isHotp();
    }
}
