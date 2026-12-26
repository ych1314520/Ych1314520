package com.db.glassauth;

import androidx.exifinterface.media.ExifInterface;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: Loc.kt */
@Metadata(m338d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\u001a\u001c\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0002\u001a\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0000\u001a\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0000¨\u0006\b"}, m339d2 = {"parse", "", "", "text", ExifInterface.LATITUDE_SOUTH, "id", "TR", "zh", "GlassAuth:app_debug"}, m340k = 2, m341mv = {2, 4, 0}, m343xi = 48)
/* loaded from: classes3.dex */
public final class LocKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Map<String, String> parse(String text) {
        HashMap map = new HashMap(256);
        for (String str : StringsKt.lines(text)) {
            int indexOf$default = StringsKt.indexOf$default((CharSequence) str, '=', 0, false, 6, (Object) null);
            if (indexOf$default > 0) {
                String substring = str.substring(0, indexOf$default);
                Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                String obj = StringsKt.trim((CharSequence) substring).toString();
                String substring2 = str.substring(indexOf$default + 1);
                Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
                map.put(obj, substring2);
            }
        }
        return map;
    }

    /* renamed from: S */
    public static final String m334S(String id) {
        String text;
        Intrinsics.checkNotNullParameter(id, "id");
        String zh = Res.INSTANCE.m336zh(id);
        return zh == null ? id : (Loc.INSTANCE.getCurrent() == Lang.ZH || (text = Res.INSTANCE.text(Loc.INSTANCE.getCurrent().getCode(), id)) == null) ? zh : text;
    }

    /* renamed from: TR */
    public static final String m335TR(String zh) {
        String id;
        String text;
        Intrinsics.checkNotNullParameter(zh, "zh");
        return (Loc.INSTANCE.getCurrent() == Lang.ZH || (id = Res.INSTANCE.idOf(zh)) == null || (text = Res.INSTANCE.text(Loc.INSTANCE.getCurrent().getCode(), id)) == null) ? zh : text;
    }
}
