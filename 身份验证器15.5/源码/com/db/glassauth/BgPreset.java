package com.db.glassauth;

import androidx.autofill.HintConstants;
import androidx.compose.p000ui.graphics.Color;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Ui.kt */
@Metadata(m338d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\u0010\u0010\u001c\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0015J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\t0\u000bHÆ\u0003JH\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000bHÆ\u0001¢\u0006\u0004\b \u0010!J\u0014\u0010\"\u001a\u00020\u00072\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010$\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010%\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u00020\t¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018Ê\u0001\f\b'\u0012\b\b(\u0012\u0004\b\u0003\u0010\u0000¨\u0006&"}, m339d2 = {"Lcom/db/glassauth/BgPreset;", "", "id", "", HintConstants.AUTOFILL_HINT_NAME, "", "light", "", "base", "Landroidx/compose/ui/graphics/Color;", "blobs", "", "<init>", "(ILjava/lang/String;ZJLjava/util/List;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getLight", "()Z", "getBase-0d7_KjU", "()J", "J", "getBlobs", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component4-0d7_KjU", "component5", "copy", "copy-42QJj7c", "(ILjava/lang/String;ZJLjava/util/List;)Lcom/db/glassauth/BgPreset;", "equals", "other", "hashCode", "toString", "GlassAuth:app_debug", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m340k = 1, m341mv = {2, 4, 0}, m343xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class BgPreset {
    public static final int $stable = 8;
    private final long base;
    private final List<Color> blobs;
    private final int id;
    private final boolean light;
    private final String name;

    public /* synthetic */ BgPreset(int i, String str, boolean z, long j, List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, z, j, list);
    }

    /* renamed from: copy-42QJj7c$default, reason: not valid java name */
    public static /* synthetic */ BgPreset m6263copy42QJj7c$default(BgPreset bgPreset, int i, String str, boolean z, long j, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = bgPreset.id;
        }
        if ((i2 & 2) != 0) {
            str = bgPreset.name;
        }
        if ((i2 & 4) != 0) {
            z = bgPreset.light;
        }
        if ((i2 & 8) != 0) {
            j = bgPreset.base;
        }
        if ((i2 & 16) != 0) {
            list = bgPreset.blobs;
        }
        List list2 = list;
        boolean z2 = z;
        return bgPreset.m6265copy42QJj7c(i, str, z2, j, list2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getLight() {
        return this.light;
    }

    /* renamed from: component4-0d7_KjU, reason: not valid java name and from getter */
    public final long getBase() {
        return this.base;
    }

    public final List<Color> component5() {
        return this.blobs;
    }

    /* renamed from: copy-42QJj7c, reason: not valid java name */
    public final BgPreset m6265copy42QJj7c(int id, String name, boolean light, long base, List<Color> blobs) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(blobs, "blobs");
        return new BgPreset(id, name, light, base, blobs, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BgPreset)) {
            return false;
        }
        BgPreset bgPreset = (BgPreset) other;
        return this.id == bgPreset.id && Intrinsics.areEqual(this.name, bgPreset.name) && this.light == bgPreset.light && Color.m3063equalsimpl0(this.base, bgPreset.base) && Intrinsics.areEqual(this.blobs, bgPreset.blobs);
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + Boolean.hashCode(this.light)) * 31) + Color.m3069hashCodeimpl(this.base)) * 31) + this.blobs.hashCode();
    }

    public String toString() {
        return "BgPreset(id=" + this.id + ", name=" + this.name + ", light=" + this.light + ", base=" + Color.m3070toStringimpl(this.base) + ", blobs=" + this.blobs + ")";
    }

    private BgPreset(int id, String name, boolean light, long base, List<Color> blobs) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(blobs, "blobs");
        this.id = id;
        this.name = name;
        this.light = light;
        this.base = base;
        this.blobs = blobs;
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final boolean getLight() {
        return this.light;
    }

    /* renamed from: getBase-0d7_KjU, reason: not valid java name */
    public final long m6266getBase0d7_KjU() {
        return this.base;
    }

    public final List<Color> getBlobs() {
        return this.blobs;
    }
}
