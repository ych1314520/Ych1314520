package com.db.glassauth;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Loc.kt */
@Metadata(m338d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0080\u0081\u0002\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0011B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0012"}, m339d2 = {"Lcom/db/glassauth/Lang;", "", "code", "", "label", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getLabel", "ZH", "EN", "RU", "JA", "KO", "ES", "FR", "Companion", "GlassAuth:app_debug"}, m340k = 1, m341mv = {2, 4, 0}, m343xi = 48)
/* loaded from: classes3.dex */
public enum Lang {
    ZH("zh", "简体中文"),
    EN("en", "English"),
    RU("ru", "Русский"),
    JA("ja", "日本語"),
    KO("ko", "한국어"),
    ES("es", "Español"),
    FR("fr", "Français");

    private final String code;
    private final String label;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<Lang> getEntries() {
        return $ENTRIES;
    }

    Lang(String code, String label) {
        this.code = code;
        this.label = label;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getLabel() {
        return this.label;
    }

    /* compiled from: Loc.kt */
    @Metadata(m338d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m339d2 = {"Lcom/db/glassauth/Lang$Companion;", "", "<init>", "()V", "of", "Lcom/db/glassauth/Lang;", "code", "", "GlassAuth:app_debug"}, m340k = 1, m341mv = {2, 4, 0}, m343xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* renamed from: of */
        public final Lang m333of(String code) {
            Object obj;
            Intrinsics.checkNotNullParameter(code, "code");
            Iterator it = Lang.getEntries().iterator();
            while (true) {
                if (it.hasNext()) {
                    obj = it.next();
                    if (Intrinsics.areEqual(((Lang) obj).getCode(), code)) {
                        break;
                    }
                } else {
                    obj = null;
                    break;
                }
            }
            Lang lang = (Lang) obj;
            return lang == null ? Lang.ZH : lang;
        }
    }
}
