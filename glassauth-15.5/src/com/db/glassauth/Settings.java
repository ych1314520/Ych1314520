package com.db.glassauth;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: Data.kt */
@Metadata(m338d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u00072\u0006\u0010\t\u001a\u00020\nH\u0002J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\fJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0011J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0014J\u000e\u0010\u0016\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0011J\u000e\u0010\u0018\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0014J\u000e\u0010\u001b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u0005J\u000e\u0010\u001e\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\fJ\u000e\u0010 \u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010!\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\fJ\u000e\u0010\"\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010#\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\fJ\u000e\u0010$\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010%\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\fJ\u000e\u0010&\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010'\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0014J\u000e\u0010(\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010)\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000Ê\u0001\f\b+\u0012\b\b,\u0012\u0004\b\u0003\u0010\u0002¨\u0006*"}, m339d2 = {"Lcom/db/glassauth/Settings;", "", "<init>", "()V", "PREFS", "", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "context", "Landroid/content/Context;", "smoothMode", "", "setSmoothMode", "", "v", "glassBlur", "", "setGlassBlur", "glassCorner", "", "setGlassCorner", "glassOpacity", "setGlassOpacity", "background", "setBackground", "value", "language", "setLanguage", "code", "isLight", "setLight", "hideCodes", "setHideCodes", "blockShots", "setBlockShots", "unlockOnLaunch", "setUnlockOnLaunch", "codeGroup", "setCodeGroup", "spacedCodes", "setSpacedCodes", "GlassAuth:app_debug", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m340k = 1, m341mv = {2, 4, 0}, m343xi = 48)
/* loaded from: classes3.dex */
public final class Settings {
    public static final int $stable = 0;
    public static final Settings INSTANCE = new Settings();
    private static final String PREFS = "glass_auth_settings";

    private Settings() {
    }

    private final SharedPreferences prefs(Context context) {
        return context.getSharedPreferences(PREFS, 0);
    }

    public final boolean smoothMode(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return prefs(context).getBoolean("smooth_mode", false);
    }

    public final void setSmoothMode(Context context, boolean v) {
        Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putBoolean("smooth_mode", v).apply();
    }

    public final float glassBlur(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return prefs(context).getFloat("glass_blur", 14.0f);
    }

    public final void setGlassBlur(Context context, float v) {
        Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putFloat("glass_blur", v).apply();
    }

    public final int glassCorner(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return prefs(context).getInt("glass_corner", 26);
    }

    public final void setGlassCorner(Context context, int v) {
        Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putInt("glass_corner", v).apply();
    }

    public final float glassOpacity(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return prefs(context).getFloat("glass_opacity", 1.0f);
    }

    public final void setGlassOpacity(Context context, float v) {
        Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putFloat("glass_opacity", v).apply();
    }

    public final int background(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int v = prefs(context).getInt("bg", 0);
        switch (v) {
            case 9:
            case 10:
                return v + 1;
            default:
                return v;
        }
    }

    public final void setBackground(Context context, int value) {
        Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putInt("bg", value).apply();
    }

    public final String language(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = prefs(context).getString("lang", "zh");
        return string == null ? "zh" : string;
    }

    public final void setLanguage(Context context, String code) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(code, "code");
        prefs(context).edit().putString("lang", code).apply();
    }

    public final boolean isLight(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return prefs(context).getBoolean("light", false);
    }

    public final void setLight(Context context, boolean value) {
        Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putBoolean("light", value).apply();
    }

    public final boolean hideCodes(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return prefs(context).getBoolean("hide_codes", false);
    }

    public final void setHideCodes(Context context, boolean value) {
        Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putBoolean("hide_codes", value).apply();
    }

    public final boolean blockShots(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return prefs(context).getBoolean("block_shots", false);
    }

    public final void setBlockShots(Context context, boolean value) {
        Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putBoolean("block_shots", value).apply();
    }

    public final boolean unlockOnLaunch(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return prefs(context).getBoolean("unlock_launch", true);
    }

    public final void setUnlockOnLaunch(Context context, boolean value) {
        Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putBoolean("unlock_launch", value).apply();
    }

    public final int codeGroup(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i = prefs(context).getInt("code_group", 3);
        boolean z = false;
        if (2 <= i && i < 5) {
            z = true;
        }
        if (z) {
            return i;
        }
        return 3;
    }

    public final void setCodeGroup(Context context, int value) {
        Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putInt("code_group", RangesKt.coerceIn(value, 2, 4)).apply();
    }

    public final boolean spacedCodes(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return prefs(context).getBoolean("spaced_codes", true);
    }

    public final void setSpacedCodes(Context context, boolean value) {
        Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putBoolean("spaced_codes", value).apply();
    }
}
