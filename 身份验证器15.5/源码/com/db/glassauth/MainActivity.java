package com.db.glassauth;

import android.os.Bundle;
import android.os.SystemClock;
import androidx.activity.EdgeToEdge;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.fragment.app.FragmentActivity;
import kotlin.Metadata;

/* compiled from: MainActivity.kt */
@Metadata(m338d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0018\u001a\u00020\u0019H\u0014J\b\u0010\u001a\u001a\u00020\u0019H\u0014J\u0012\u0010\u001b\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0014J\b\u0010\u001e\u001a\u00020\u0019H\u0002J\b\u0010\u001f\u001a\u00020\u0019H\u0014J\b\u0010 \u001a\u00020\u0019H\u0014J\u000e\u0010!\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020\u0005J\u0006\u0010#\u001a\u00020\u0005R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR+\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0007\"\u0004\b\u0017\u0010\tÊ\u0001\f\b%\u0012\b\b&\u0012\u0004\b\u0003\u0010\u0000¨\u0006$"}, m339d2 = {"Lcom/db/glassauth/MainActivity;", "Landroidx/fragment/app/FragmentActivity;", "<init>", "()V", "wantsSecure", "", "getWantsSecure", "()Z", "setWantsSecure", "(Z)V", "<set-?>", "", "lockTrigger", "getLockTrigger", "()I", "setLockTrigger", "(I)V", "lockTrigger$delegate", "Landroidx/compose/runtime/MutableIntState;", "leftAt", "", "suppressNextStart", "getSuppressNextStart", "setSuppressNextStart", "onStart", "", "onStop", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "applyWindowOrientation", "onResume", "onPause", "applySecure", "enable", "isSecureActive", "GlassAuth:app_debug", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m340k = 1, m341mv = {2, 4, 0}, m343xi = 48)
/* loaded from: classes3.dex */
public final class MainActivity extends FragmentActivity {
    public static final int $stable = 8;
    private long leftAt;

    /* renamed from: lockTrigger$delegate, reason: from kotlin metadata */
    private final MutableIntState lockTrigger = SnapshotIntStateKt.mutableIntStateOf(0);
    private boolean suppressNextStart;
    private boolean wantsSecure;

    public final boolean getWantsSecure() {
        return this.wantsSecure;
    }

    public final void setWantsSecure(boolean z) {
        this.wantsSecure = z;
    }

    public final int getLockTrigger() {
        return this.lockTrigger.getIntValue();
    }

    public final void setLockTrigger(int i) {
        this.lockTrigger.setIntValue(i);
    }

    public final boolean getSuppressNextStart() {
        return this.suppressNextStart;
    }

    public final void setSuppressNextStart(boolean z) {
        this.suppressNextStart = z;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        long left = this.leftAt;
        this.leftAt = 0L;
        if (this.suppressNextStart) {
            this.suppressNextStart = false;
        } else if (left > 0 && SystemClock.elapsedRealtime() - left > 1200) {
            setLockTrigger(getLockTrigger() + 1);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        this.leftAt = SystemClock.elapsedRealtime();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        applyWindowOrientation();
        EdgeToEdge.enable$default(this, null, null, 3, null);
        this.wantsSecure = Settings.INSTANCE.blockShots(this);
        applySecure(this.wantsSecure);
        Loc.INSTANCE.setCurrent(Lang.INSTANCE.m333of(Settings.INSTANCE.language(this)));
        Res.INSTANCE.load(this);
        DataKt.seedDemoAccount(this);
        ComponentActivityKt.setContent$default(this, null, ComposableSingletons$MainActivityKt.INSTANCE.getLambda$718029953$GlassAuth_app_debug(), 1, null);
    }

    private final void applyWindowOrientation() {
        int i;
        if (DataKt.isTelevision(this)) {
            i = 0;
        } else if (getResources().getConfiguration().smallestScreenWidthDp >= 600) {
            i = 10;
        } else {
            i = 1;
        }
        setRequestedOrientation(i);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        Haptics.INSTANCE.setForeground(true);
        this.wantsSecure = Settings.INSTANCE.blockShots(this);
        applySecure(this.wantsSecure);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        Haptics.INSTANCE.setForeground(false);
        super.onPause();
    }

    public final void applySecure(boolean enable) {
        if (enable) {
            getWindow().addFlags(8192);
        } else {
            getWindow().clearFlags(8192);
        }
    }

    public final boolean isSecureActive() {
        return (getWindow().getAttributes().flags & 8192) != 0;
    }
}
