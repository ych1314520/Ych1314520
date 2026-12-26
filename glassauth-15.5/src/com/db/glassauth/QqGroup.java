package com.db.glassauth;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SettingsPage.kt */
@Metadata(m338d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, m339d2 = {"Lcom/db/glassauth/QqGroup;", "", "label", "", "code", "shareUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "getCode", "getShareUrl", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "GlassAuth:app_debug"}, m340k = 1, m341mv = {2, 4, 0}, m343xi = 48)
/* loaded from: classes3.dex */
final /* data */ class QqGroup {
    private final String code;
    private final String label;
    private final String shareUrl;

    public static /* synthetic */ QqGroup copy$default(QqGroup qqGroup, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = qqGroup.label;
        }
        if ((i & 2) != 0) {
            str2 = qqGroup.code;
        }
        if ((i & 4) != 0) {
            str3 = qqGroup.shareUrl;
        }
        return qqGroup.copy(str, str2, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: component2, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* renamed from: component3, reason: from getter */
    public final String getShareUrl() {
        return this.shareUrl;
    }

    public final QqGroup copy(String label, String code, String shareUrl) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(shareUrl, "shareUrl");
        return new QqGroup(label, code, shareUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QqGroup)) {
            return false;
        }
        QqGroup qqGroup = (QqGroup) other;
        return Intrinsics.areEqual(this.label, qqGroup.label) && Intrinsics.areEqual(this.code, qqGroup.code) && Intrinsics.areEqual(this.shareUrl, qqGroup.shareUrl);
    }

    public int hashCode() {
        return (((this.label.hashCode() * 31) + this.code.hashCode()) * 31) + this.shareUrl.hashCode();
    }

    public String toString() {
        return "QqGroup(label=" + this.label + ", code=" + this.code + ", shareUrl=" + this.shareUrl + ")";
    }

    public QqGroup(String label, String code, String shareUrl) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(shareUrl, "shareUrl");
        this.label = label;
        this.code = code;
        this.shareUrl = shareUrl;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getShareUrl() {
        return this.shareUrl;
    }
}
