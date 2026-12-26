package com.db.glassauth;

import android.content.Context;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p005io.CloseableKt;
import kotlin.p005io.TextStreamsKt;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;

/* compiled from: Loc.kt */
@Metadata(m338d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0018\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000f\u001a\u00020\u0006J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0010\u001a\u00020\u0006R&\u0010\u0004\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00050\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u000e¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0012"}, m339d2 = {"Lcom/db/glassauth/Res;", "", "<init>", "()V", "tables", "", "", "zhById", "idByZh", "load", "", "context", "Landroid/content/Context;", "text", "lang", "id", "zh", "idOf", "GlassAuth:app_debug", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m340k = 1, m341mv = {2, 4, 0}, m343xi = 48)
/* loaded from: classes3.dex */
public final class Res {
    public static final int $stable = 0;
    public static final Res INSTANCE = new Res();
    private static Map<String, ? extends Map<String, String>> tables = MapsKt.emptyMap();
    private static Map<String, String> zhById = MapsKt.emptyMap();
    private static Map<String, String> idByZh = MapsKt.emptyMap();

    private Res() {
    }

    public final synchronized void load(Context context) {
        Map parse;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Result.Companion companion = Result.INSTANCE;
            Res res = this;
            InputStream open = context.getAssets().open("fonts/fonts.js");
            Intrinsics.checkNotNullExpressionValue(open, "open(...)");
            Reader inputStreamReader = new InputStreamReader(open, Charsets.UTF_8);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                String readText = TextStreamsKt.readText(bufferedReader);
                CloseableKt.closeFinally(bufferedReader, null);
                Regex regex = new Regex("(?s)(" + CollectionsKt.joinToString$default(Lang.getEntries(), "|", null, null, 0, null, new Function1() { // from class: com.db.glassauth.Res$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        CharSequence load$lambda$0$1;
                        load$lambda$0$1 = Res.load$lambda$0$1((Lang) obj);
                        return load$lambda$0$1;
                    }
                }, 30, null) + ")\\s*:\\s*`(.*?)`");
                HashMap hashMap = new HashMap();
                for (MatchResult matchResult : Regex.findAll$default(regex, readText, 0, 2, null)) {
                    String str = matchResult.getGroupValues().get(1);
                    parse = LocKt.parse(matchResult.getGroupValues().get(2));
                    hashMap.put(str, parse);
                }
                tables = hashMap;
                Map<String, String> map = (Map) hashMap.get("zh");
                if (map == null) {
                    map = MapsKt.emptyMap();
                }
                zhById = map;
                Iterable<Map.Entry> entrySet = zhById.entrySet();
                Map linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(entrySet, 10)), 16));
                for (Map.Entry entry : entrySet) {
                    Iterable iterable = entrySet;
                    Pair m346to = TuplesKt.m346to(entry.getValue(), entry.getKey());
                    linkedHashMap.put(m346to.getFirst(), m346to.getSecond());
                    entrySet = iterable;
                }
                idByZh = linkedHashMap;
                Result.m6506constructorimpl(Unit.INSTANCE);
            } finally {
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m6506constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence load$lambda$0$1(Lang it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getCode();
    }

    public final String text(String lang, String id) {
        Intrinsics.checkNotNullParameter(lang, "lang");
        Intrinsics.checkNotNullParameter(id, "id");
        Map<String, String> map = tables.get(lang);
        if (map != null) {
            return map.get(id);
        }
        return null;
    }

    /* renamed from: zh */
    public final String m336zh(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return zhById.get(id);
    }

    public final String idOf(String zh) {
        Intrinsics.checkNotNullParameter(zh, "zh");
        return idByZh.get(zh);
    }
}
