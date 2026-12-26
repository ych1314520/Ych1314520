package com.db.glassauth;

import android.content.Context;
import android.net.Uri;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: AccountsPage.kt */
@Metadata(m338d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m339d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m340k = 3, m341mv = {2, 4, 0}, m343xi = 1328)
@DebugMetadata(m349c = "com.db.glassauth.AccountsPageKt$AddAccountDialog$pickImage$1$1$1", m350f = "AccountsPage.kt", m351i = {}, m352l = {708}, m353m = "invokeSuspend", m354n = {}, m355nl = {709}, m356s = {}, m357v = 2)
/* loaded from: classes3.dex */
final class AccountsPageKt$AddAccountDialog$pickImage$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $account$delegate;
    final /* synthetic */ MutableState<String> $algorithm$delegate;
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<String> $counter$delegate;
    final /* synthetic */ MutableState<Integer> $digits$delegate;
    final /* synthetic */ MutableState<String> $error$delegate;
    final /* synthetic */ MutableState<String> $issuer$delegate;
    final /* synthetic */ MutableState<Integer> $period$delegate;
    final /* synthetic */ MutableState<String> $pin$delegate;
    final /* synthetic */ MutableState<Boolean> $scanning$delegate;
    final /* synthetic */ MutableState<String> $secret$delegate;
    final /* synthetic */ MutableState<String> $type$delegate;
    final /* synthetic */ Uri $uri;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AccountsPageKt$AddAccountDialog$pickImage$1$1$1(Context context, Uri uri, MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4, MutableState<String> mutableState5, MutableState<Integer> mutableState6, MutableState<Integer> mutableState7, MutableState<String> mutableState8, MutableState<String> mutableState9, MutableState<String> mutableState10, MutableState<String> mutableState11, Continuation<? super AccountsPageKt$AddAccountDialog$pickImage$1$1$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$uri = uri;
        this.$scanning$delegate = mutableState;
        this.$error$delegate = mutableState2;
        this.$issuer$delegate = mutableState3;
        this.$account$delegate = mutableState4;
        this.$secret$delegate = mutableState5;
        this.$digits$delegate = mutableState6;
        this.$period$delegate = mutableState7;
        this.$type$delegate = mutableState8;
        this.$algorithm$delegate = mutableState9;
        this.$counter$delegate = mutableState10;
        this.$pin$delegate = mutableState11;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AccountsPageKt$AddAccountDialog$pickImage$1$1$1(this.$context, this.$uri, this.$scanning$delegate, this.$error$delegate, this.$issuer$delegate, this.$account$delegate, this.$secret$delegate, this.$digits$delegate, this.$period$delegate, this.$type$delegate, this.$algorithm$delegate, this.$counter$delegate, this.$pin$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AccountsPageKt$AddAccountDialog$pickImage$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object withContext;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                withContext = BuildersKt.withContext(Dispatchers.getIO(), new AccountsPageKt$AddAccountDialog$pickImage$1$1$1$decoded$1(this.$context, this.$uri, null), this);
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
        String decoded = (String) withContext;
        AccountsPageKt.AddAccountDialog$lambda$32(this.$scanning$delegate, false);
        if (decoded != null) {
            Account parsed = DataKt.parseOtpAuth(decoded, System.currentTimeMillis());
            if (parsed != null) {
                this.$issuer$delegate.setValue(parsed.getIssuer());
                this.$account$delegate.setValue(parsed.getAccount());
                this.$secret$delegate.setValue(parsed.getSecret());
                AccountsPageKt.AddAccountDialog$lambda$11(this.$digits$delegate, parsed.getDigits());
                AccountsPageKt.AddAccountDialog$lambda$14(this.$period$delegate, parsed.getPeriod());
                this.$type$delegate.setValue(parsed.getType());
                this.$algorithm$delegate.setValue(parsed.getAlgorithm());
                this.$counter$delegate.setValue(String.valueOf(parsed.getCounter()));
                this.$pin$delegate.setValue(parsed.getPin());
                this.$error$delegate.setValue("");
            } else {
                this.$error$delegate.setValue(LocKt.m334S("s013"));
            }
        } else {
            this.$error$delegate.setValue(LocKt.m334S("s012"));
        }
        return Unit.INSTANCE;
    }
}
