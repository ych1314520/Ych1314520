package com.db.glassauth;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: Ui.kt */
@Metadata(m338d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nÊ\u0001\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0018"}, m339d2 = {"Lcom/db/glassauth/GlassStyle;", "", "blurDp", "", "cornerDp", "", "opacity", "<init>", "(FIF)V", "getBlurDp", "()F", "getCornerDp", "()I", "getOpacity", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "GlassAuth:app_debug", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m340k = 1, m341mv = {2, 4, 0}, m343xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class GlassStyle {
    public static final int $stable = 0;
    private final float blurDp;
    private final int cornerDp;
    private final float opacity;

    public GlassStyle() {
        this(0.0f, 0, 0.0f, 7, null);
    }

    public static /* synthetic */ GlassStyle copy$default(GlassStyle glassStyle, float f, int i, float f2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f = glassStyle.blurDp;
        }
        if ((i2 & 2) != 0) {
            i = glassStyle.cornerDp;
        }
        if ((i2 & 4) != 0) {
            f2 = glassStyle.opacity;
        }
        return glassStyle.copy(f, i, f2);
    }

    /* renamed from: component1, reason: from getter */
    public final float getBlurDp() {
        return this.blurDp;
    }

    /* renamed from: component2, reason: from getter */
    public final int getCornerDp() {
        return this.cornerDp;
    }

    /* renamed from: component3, reason: from getter */
    public final float getOpacity() {
        return this.opacity;
    }

    public final GlassStyle copy(float blurDp, int cornerDp, float opacity) {
        return new GlassStyle(blurDp, cornerDp, opacity);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GlassStyle)) {
            return false;
        }
        GlassStyle glassStyle = (GlassStyle) other;
        return Float.compare(this.blurDp, glassStyle.blurDp) == 0 && this.cornerDp == glassStyle.cornerDp && Float.compare(this.opacity, glassStyle.opacity) == 0;
    }

    public int hashCode() {
        return (((Float.hashCode(this.blurDp) * 31) + Integer.hashCode(this.cornerDp)) * 31) + Float.hashCode(this.opacity);
    }

    public String toString() {
        return "GlassStyle(blurDp=" + this.blurDp + ", cornerDp=" + this.cornerDp + ", opacity=" + this.opacity + ")";
    }

    public GlassStyle(float blurDp, int cornerDp, float opacity) {
        this.blurDp = blurDp;
        this.cornerDp = cornerDp;
        this.opacity = opacity;
    }

    public /* synthetic */ GlassStyle(float f, int i, float f2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 14.0f : f, (i2 & 2) != 0 ? 26 : i, (i2 & 4) != 0 ? 1.0f : f2);
    }

    public final float getBlurDp() {
        return this.blurDp;
    }

    public final int getCornerDp() {
        return this.cornerDp;
    }

    public final float getOpacity() {
        return this.opacity;
    }
}
