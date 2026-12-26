package com.db.glassauth;

import android.content.Context;
import android.net.Uri;
import java.io.File;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: CustomBg.kt */
@Metadata(m338d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a \u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0080@¢\u0006\u0002\u0010\t¨\u0006\n"}, m339d2 = {"customBgFile", "Ljava/io/File;", "context", "Landroid/content/Context;", "customBgPath", "", "saveCustomBg", "uri", "Landroid/net/Uri;", "(Landroid/content/Context;Landroid/net/Uri;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "GlassAuth:app_debug"}, m340k = 2, m341mv = {2, 4, 0}, m343xi = 48)
/* loaded from: classes3.dex */
public final class CustomBgKt {
    public static final File customBgFile(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new File(context.getFilesDir(), "custom_bg.jpg");
    }

    public static final String customBgPath(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File customBgFile = customBgFile(context);
        if (!(customBgFile.length() > 0)) {
            customBgFile = null;
        }
        if (customBgFile != null) {
            return customBgFile.getAbsolutePath();
        }
        return null;
    }

    public static final Object saveCustomBg(Context context, Uri uri, Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new CustomBgKt$saveCustomBg$2(context, uri, null), continuation);
    }
}
