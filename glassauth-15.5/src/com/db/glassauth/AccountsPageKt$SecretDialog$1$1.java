package com.db.glassauth;

import androidx.compose.runtime.MutableState;
import androidx.fragment.app.FragmentActivity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AccountsPage.kt */
@Metadata(m338d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m339d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m340k = 3, m341mv = {2, 4, 0}, m343xi = 1328)
@DebugMetadata(m349c = "com.db.glassauth.AccountsPageKt$SecretDialog$1$1", m350f = "AccountsPage.kt", m351i = {}, m352l = {}, m353m = "invokeSuspend", m354n = {}, m355nl = {}, m356s = {}, m357v = 2)
/* loaded from: classes3.dex */
final class AccountsPageKt$SecretDialog$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Account $account;
    final /* synthetic */ FragmentActivity $activity;
    final /* synthetic */ boolean $authAvailable;
    final /* synthetic */ MutableState<Boolean> $copied$delegate;
    final /* synthetic */ MutableState<String> $error$delegate;
    final /* synthetic */ MutableState<Boolean> $unlocked$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AccountsPageKt$SecretDialog$1$1(Account account, MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, boolean z, FragmentActivity fragmentActivity, Continuation<? super AccountsPageKt$SecretDialog$1$1> continuation) {
        super(2, continuation);
        this.$account = account;
        this.$unlocked$delegate = mutableState;
        this.$error$delegate = mutableState2;
        this.$copied$delegate = mutableState3;
        this.$authAvailable = z;
        this.$activity = fragmentActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AccountsPageKt$SecretDialog$1$1(this.$account, this.$unlocked$delegate, this.$error$delegate, this.$copied$delegate, this.$authAvailable, this.$activity, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AccountsPageKt$SecretDialog$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (this.$account != null) {
                    AccountsPageKt.SecretDialog$lambda$5(this.$unlocked$delegate, false);
                    this.$error$delegate.setValue(null);
                    AccountsPageKt.SecretDialog$lambda$11(this.$copied$delegate, false);
                    AccountsPageKt.SecretDialog$requestAuth(this.$authAvailable, this.$activity, this.$error$delegate, this.$unlocked$delegate);
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
