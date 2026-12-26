package com.db.glassauth;

import android.content.Context;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.os.VibratorManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: Haptics.kt */
@Metadata(m338d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J \u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u000e\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\rR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tÊ\u0001\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0016"}, m339d2 = {"Lcom/db/glassauth/Haptics;", "", "<init>", "()V", "foreground", "", "getForeground", "()Z", "setForeground", "(Z)V", "vibrator", "Landroid/os/Vibrator;", "context", "Landroid/content/Context;", "fire", "", "ms", "", "amplitude", "", "tick", "refresh", "GlassAuth:app_debug", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m340k = 1, m341mv = {2, 4, 0}, m343xi = 48)
/* loaded from: classes3.dex */
public final class Haptics {
    public static final int $stable = 0;
    public static final Haptics INSTANCE = new Haptics();
    private static volatile boolean foreground;

    private Haptics() {
    }

    public final boolean getForeground() {
        return foreground;
    }

    public final void setForeground(boolean z) {
        foreground = z;
    }

    private final Vibrator vibrator(Context context) {
        try {
            if (Build.VERSION.SDK_INT >= 31) {
                Object systemService = context.getSystemService("vibrator_manager");
                VibratorManager vm = systemService instanceof VibratorManager ? (VibratorManager) systemService : null;
                if (vm != null) {
                    return vm.getDefaultVibrator();
                }
                return null;
            }
            Object systemService2 = context.getSystemService("vibrator");
            if (systemService2 instanceof Vibrator) {
                return (Vibrator) systemService2;
            }
            return null;
        } catch (Throwable th) {
            return null;
        }
    }

    private final void fire(Context context, long ms, int amplitude) {
        Vibrator v;
        if (foreground && (v = vibrator(context)) != null && v.hasVibrator()) {
            try {
                v.vibrate(VibrationEffect.createOneShot(ms, RangesKt.coerceIn(amplitude, 1, 255)));
            } catch (Throwable th) {
            }
        }
    }

    public final void tick(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        fire(context, 12L, 45);
    }

    public final void refresh(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        fire(context, 55L, 255);
    }
}
