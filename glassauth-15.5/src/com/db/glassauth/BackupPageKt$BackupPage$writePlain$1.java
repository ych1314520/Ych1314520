package com.db.glassauth;

import android.content.Context;
import android.net.Uri;
import androidx.compose.runtime.MutableState;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: BackupPage.kt */
@Metadata(m338d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m339d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m340k = 3, m341mv = {2, 4, 0}, m343xi = 1328)
@DebugMetadata(m349c = "com.db.glassauth.BackupPageKt$BackupPage$writePlain$1", m350f = "BackupPage.kt", m351i = {}, m352l = {76}, m353m = "invokeSuspend", m354n = {}, m355nl = {83}, m356s = {}, m357v = 2)
/* loaded from: classes3.dex */
final class BackupPageKt$BackupPage$writePlain$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $data;
    final /* synthetic */ MutableState<String> $message$delegate;
    final /* synthetic */ MutableState<String> $pendingName$delegate;
    final /* synthetic */ Uri $uri;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BackupPageKt$BackupPage$writePlain$1(Context context, Uri uri, String str, MutableState<String> mutableState, MutableState<String> mutableState2, Continuation<? super BackupPageKt$BackupPage$writePlain$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$uri = uri;
        this.$data = str;
        this.$pendingName$delegate = mutableState;
        this.$message$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BackupPageKt$BackupPage$writePlain$1(this.$context, this.$uri, this.$data, this.$pendingName$delegate, this.$message$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BackupPageKt$BackupPage$writePlain$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object withContext;
        String m334S;
        String BackupPage$lambda$13;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                withContext = BuildersKt.withContext(Dispatchers.getIO(), new BackupPageKt$BackupPage$writePlain$1$ok$1(this.$context, this.$uri, this.$data, null), this);
                if (withContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                withContext = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        boolean ok = ((Boolean) withContext).booleanValue();
        MutableState<String> mutableState = this.$message$delegate;
        if (ok) {
            String m334S2 = LocKt.m334S("s217");
            BackupPage$lambda$13 = BackupPageKt.BackupPage$lambda$13(this.$pendingName$delegate);
            m334S = String.format(m334S2, Arrays.copyOf(new Object[]{BackupPage$lambda$13}, 1));
            Intrinsics.checkNotNullExpressionValue(m334S, "format(...)");
        } else {
            m334S = LocKt.m334S("s218");
        }
        mutableState.setValue(m334S);
        return Unit.INSTANCE;
    }
}
