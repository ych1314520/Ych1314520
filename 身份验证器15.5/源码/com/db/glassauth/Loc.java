package com.db.glassauth;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Loc.kt */
@Metadata(m338d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R+\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nÊ\u0001\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\u0003\u0010\u0002¨\u0006\r"}, m339d2 = {"Lcom/db/glassauth/Loc;", "", "<init>", "()V", "<set-?>", "Lcom/db/glassauth/Lang;", "current", "getCurrent", "()Lcom/db/glassauth/Lang;", "setCurrent", "(Lcom/db/glassauth/Lang;)V", "current$delegate", "Landroidx/compose/runtime/MutableState;", "GlassAuth:app_debug", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m340k = 1, m341mv = {2, 4, 0}, m343xi = 48)
/* loaded from: classes3.dex */
public final class Loc {
    public static final int $stable = 0;
    public static final Loc INSTANCE = new Loc();

    /* renamed from: current$delegate, reason: from kotlin metadata */
    private static final MutableState current = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Lang.ZH, null, 2, null);

    private Loc() {
    }

    public final Lang getCurrent() {
        return (Lang) current.getValue();
    }

    public final void setCurrent(Lang lang) {
        Intrinsics.checkNotNullParameter(lang, "<set-?>");
        current.setValue(lang);
    }
}
