package com.db.glassauth;

import android.content.Context;
import android.graphics.Typeface;
import android.util.Base64;
import androidx.autofill.HintConstants;
import androidx.compose.p000ui.text.font.AndroidTypeface_androidKt;
import androidx.compose.p000ui.text.font.FontFamily;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p005io.CloseableKt;
import kotlin.p005io.FilesKt;
import kotlin.p005io.TextStreamsKt;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;

/* compiled from: FontAssets.kt */
@Metadata(m338d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u0006J\u0018\u0010\u000f\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0006H\u0002R*\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007`\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0010"}, m339d2 = {"Lcom/db/glassauth/FontAssets;", "", "<init>", "()V", "cache", "Ljava/util/HashMap;", "", "Landroidx/compose/ui/text/font/FontFamily;", "Lkotlin/collections/HashMap;", "entry", "Lkotlin/text/Regex;", "family", "context", "Landroid/content/Context;", HintConstants.AUTOFILL_HINT_NAME, "load", "GlassAuth:app_debug", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m340k = 1, m341mv = {2, 4, 0}, m343xi = 48)
/* loaded from: classes3.dex */
public final class FontAssets {
    public static final int $stable = 0;
    public static final FontAssets INSTANCE = new FontAssets();
    private static final HashMap<String, FontFamily> cache = new HashMap<>();
    private static final Regex entry = new Regex("name:\"([^\"]+)\",weight:(\\d+),style:\"([^\"]+)\",license:\"([^\"]*)\",sha256:\"([0-9a-f]*)\",bytes:(\\d+),data:\"([A-Za-z0-9+/=]+)\"");

    private FontAssets() {
    }

    public static /* synthetic */ FontFamily family$default(FontAssets fontAssets, Context context, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "roboto_mono";
        }
        return fontAssets.family(context, str);
    }

    public final synchronized FontFamily family(Context context, String name) {
        Object m6506constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        FontFamily fontFamily = cache.get(name);
        if (fontFamily != null) {
            return fontFamily;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            m6506constructorimpl = Result.m6506constructorimpl(load(context, name));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            m6506constructorimpl = Result.m6506constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m6512isFailureimpl(m6506constructorimpl)) {
            m6506constructorimpl = null;
        }
        FontFamily loaded = (FontFamily) m6506constructorimpl;
        if (loaded == null) {
            return FontFamily.INSTANCE.getMonospace();
        }
        cache.put(name, loaded);
        return loaded;
    }

    private final FontFamily load(Context context, String name) {
        InputStream open = context.getAssets().open("fonts/fonts.js");
        Intrinsics.checkNotNullExpressionValue(open, "open(...)");
        Reader inputStreamReader = new InputStreamReader(open, Charsets.UTF_8);
        BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
        try {
            String js = TextStreamsKt.readText(bufferedReader);
            Object obj = null;
            CloseableKt.closeFinally(bufferedReader, null);
            Iterator it = Regex.findAll$default(entry, js, 0, 2, null).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((MatchResult) next).getGroupValues().get(1), name)) {
                    obj = next;
                    break;
                }
            }
            MatchResult match = (MatchResult) obj;
            if (match == null) {
                throw new IllegalStateException(("font not found in fonts.js: " + name).toString());
            }
            byte[] bytes = Base64.decode(match.getGroupValues().get(7), 0);
            File file = new File(context.getCacheDir(), "fonts");
            file.mkdirs();
            File ttf = new File(file, name + ".ttf");
            if (!ttf.exists() || ttf.length() != bytes.length) {
                Intrinsics.checkNotNull(bytes);
                FilesKt.writeBytes(ttf, bytes);
            }
            Typeface createFromFile = Typeface.createFromFile(ttf);
            Intrinsics.checkNotNullExpressionValue(createFromFile, "createFromFile(...)");
            return AndroidTypeface_androidKt.FontFamily(createFromFile);
        } finally {
        }
    }
}
