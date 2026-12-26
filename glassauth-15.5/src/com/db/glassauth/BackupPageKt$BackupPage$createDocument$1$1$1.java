package com.db.glassauth;

import android.content.Context;
import android.net.Uri;
import androidx.compose.runtime.MutableState;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: BackupPage.kt */
@Metadata(m338d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m339d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m340k = 3, m341mv = {2, 4, 0}, m343xi = 1328)
@DebugMetadata(m349c = "com.db.glassauth.BackupPageKt$BackupPage$createDocument$1$1$1", m350f = "BackupPage.kt", m351i = {}, m352l = {59}, m353m = "invokeSuspend", m354n = {}, m355nl = {66}, m356s = {}, m357v = 2)
/* loaded from: classes3.dex */
final class BackupPageKt$BackupPage$createDocument$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<Account> $accounts;
    final /* synthetic */ Context $context;
    final /* synthetic */ String $data;
    final /* synthetic */ MutableState<String> $message$delegate;
    final /* synthetic */ Uri $uri;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BackupPageKt$BackupPage$createDocument$1$1$1(List<Account> list, Context context, Uri uri, String str, MutableState<String> mutableState, Continuation<? super BackupPageKt$BackupPage$createDocument$1$1$1> continuation) {
        super(2, continuation);
        this.$accounts = list;
        this.$context = context;
        this.$uri = uri;
        this.$data = str;
        this.$message$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BackupPageKt$BackupPage$createDocument$1$1$1(this.$accounts, this.$context, this.$uri, this.$data, this.$message$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BackupPageKt$BackupPage$createDocument$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object withContext;
        String m334S;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                withContext = BuildersKt.withContext(Dispatchers.getIO(), new BackupPageKt$BackupPage$createDocument$1$1$1$ok$1(this.$context, this.$uri, this.$data, null), this);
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
            m334S = String.format(LocKt.m334S("s062"), Arrays.copyOf(new Object[]{Boxing.boxInt(this.$accounts.size())}, 1));
            Intrinsics.checkNotNullExpressionValue(m334S, "format(...)");
        } else {
            m334S = LocKt.m334S("s063");
        }
        mutableState.setValue(m334S);
        return Unit.INSTANCE;
    }
}
