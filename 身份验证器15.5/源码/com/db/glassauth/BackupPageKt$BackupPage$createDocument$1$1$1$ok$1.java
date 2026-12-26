package com.db.glassauth;

import android.content.Context;
import android.net.Uri;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p005io.CloseableKt;
import kotlin.text.Charsets;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: BackupPage.kt */
@Metadata(m338d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m339d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m340k = 3, m341mv = {2, 4, 0}, m343xi = 1328)
@DebugMetadata(m349c = "com.db.glassauth.BackupPageKt$BackupPage$createDocument$1$1$1$ok$1", m350f = "BackupPage.kt", m351i = {}, m352l = {}, m353m = "invokeSuspend", m354n = {}, m355nl = {}, m356s = {}, m357v = 2)
/* loaded from: classes3.dex */
final class BackupPageKt$BackupPage$createDocument$1$1$1$ok$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $data;
    final /* synthetic */ Uri $uri;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BackupPageKt$BackupPage$createDocument$1$1$1$ok$1(Context context, Uri uri, String str, Continuation<? super BackupPageKt$BackupPage$createDocument$1$1$1$ok$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$uri = uri;
        this.$data = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BackupPageKt$BackupPage$createDocument$1$1$1$ok$1 backupPageKt$BackupPage$createDocument$1$1$1$ok$1 = new BackupPageKt$BackupPage$createDocument$1$1$1$ok$1(this.$context, this.$uri, this.$data, continuation);
        backupPageKt$BackupPage$createDocument$1$1$1$ok$1.L$0 = obj;
        return backupPageKt$BackupPage$createDocument$1$1$1$ok$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((BackupPageKt$BackupPage$createDocument$1$1$1$ok$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object m6506constructorimpl;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Context context = this.$context;
                Uri uri = this.$uri;
                String str = this.$data;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    OutputStream openOutputStream = context.getContentResolver().openOutputStream(uri);
                    Unit unit = null;
                    if (openOutputStream != null) {
                        OutputStream outputStream = openOutputStream;
                        try {
                            byte[] bytes = str.getBytes(Charsets.UTF_8);
                            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                            outputStream.write(bytes);
                            Unit unit2 = Unit.INSTANCE;
                            CloseableKt.closeFinally(outputStream, null);
                            unit = Unit.INSTANCE;
                        } finally {
                        }
                    }
                    m6506constructorimpl = Result.m6506constructorimpl(Boxing.boxBoolean(unit != null));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    m6506constructorimpl = Result.m6506constructorimpl(ResultKt.createFailure(th));
                }
                return Result.m6512isFailureimpl(m6506constructorimpl) ? Boxing.boxBoolean(false) : m6506constructorimpl;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
