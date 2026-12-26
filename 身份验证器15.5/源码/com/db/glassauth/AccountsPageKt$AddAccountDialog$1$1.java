package com.db.glassauth;

import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AccountsPage.kt */
@Metadata(m338d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m339d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m340k = 3, m341mv = {2, 4, 0}, m343xi = 1328)
@DebugMetadata(m349c = "com.db.glassauth.AccountsPageKt$AddAccountDialog$1$1", m350f = "AccountsPage.kt", m351i = {}, m352l = {}, m353m = "invokeSuspend", m354n = {}, m355nl = {}, m356s = {}, m357v = 2)
/* loaded from: classes3.dex */
final class AccountsPageKt$AddAccountDialog$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $account$delegate;
    final /* synthetic */ MutableState<String> $algorithm$delegate;
    final /* synthetic */ MutableState<String> $counter$delegate;
    final /* synthetic */ MutableState<Integer> $digits$delegate;
    final /* synthetic */ MutableState<String> $error$delegate;
    final /* synthetic */ MutableState<String> $issuer$delegate;
    final /* synthetic */ MutableState<Integer> $period$delegate;
    final /* synthetic */ MutableState<String> $pin$delegate;
    final /* synthetic */ MutableState<Boolean> $scanning$delegate;
    final /* synthetic */ MutableState<String> $secret$delegate;
    final /* synthetic */ Account $seed;
    final /* synthetic */ MutableState<String> $type$delegate;
    final /* synthetic */ boolean $visible;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AccountsPageKt$AddAccountDialog$1$1(boolean z, Account account, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<Integer> mutableState4, MutableState<Integer> mutableState5, MutableState<String> mutableState6, MutableState<String> mutableState7, MutableState<String> mutableState8, MutableState<String> mutableState9, MutableState<String> mutableState10, MutableState<Boolean> mutableState11, Continuation<? super AccountsPageKt$AddAccountDialog$1$1> continuation) {
        super(2, continuation);
        this.$visible = z;
        this.$seed = account;
        this.$issuer$delegate = mutableState;
        this.$account$delegate = mutableState2;
        this.$secret$delegate = mutableState3;
        this.$digits$delegate = mutableState4;
        this.$period$delegate = mutableState5;
        this.$type$delegate = mutableState6;
        this.$algorithm$delegate = mutableState7;
        this.$counter$delegate = mutableState8;
        this.$pin$delegate = mutableState9;
        this.$error$delegate = mutableState10;
        this.$scanning$delegate = mutableState11;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AccountsPageKt$AddAccountDialog$1$1(this.$visible, this.$seed, this.$issuer$delegate, this.$account$delegate, this.$secret$delegate, this.$digits$delegate, this.$period$delegate, this.$type$delegate, this.$algorithm$delegate, this.$counter$delegate, this.$pin$delegate, this.$error$delegate, this.$scanning$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AccountsPageKt$AddAccountDialog$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        String str;
        String str2;
        String str3;
        String str4;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (this.$visible) {
                    MutableState<String> mutableState = this.$issuer$delegate;
                    Account account = this.$seed;
                    if (account == null || (str = account.getIssuer()) == null || Intrinsics.areEqual(str, LocKt.m334S("s010"))) {
                        str = null;
                    }
                    if (str == null) {
                        str = "";
                    }
                    mutableState.setValue(str);
                    MutableState<String> mutableState2 = this.$account$delegate;
                    Account account2 = this.$seed;
                    if (account2 == null || (str2 = account2.getAccount()) == null || Intrinsics.areEqual(str2, LocKt.m334S("s011"))) {
                        str2 = null;
                    }
                    if (str2 == null) {
                        str2 = "";
                    }
                    mutableState2.setValue(str2);
                    MutableState<String> mutableState3 = this.$secret$delegate;
                    Account account3 = this.$seed;
                    String secret = account3 != null ? account3.getSecret() : null;
                    if (secret == null) {
                        secret = "";
                    }
                    mutableState3.setValue(secret);
                    MutableState<Integer> mutableState4 = this.$digits$delegate;
                    Account account4 = this.$seed;
                    AccountsPageKt.AddAccountDialog$lambda$11(mutableState4, account4 != null ? account4.getDigits() : 6);
                    MutableState<Integer> mutableState5 = this.$period$delegate;
                    Account account5 = this.$seed;
                    AccountsPageKt.AddAccountDialog$lambda$14(mutableState5, account5 != null ? account5.getPeriod() : 30);
                    MutableState<String> mutableState6 = this.$type$delegate;
                    Account account6 = this.$seed;
                    if (account6 == null || (str3 = account6.getType()) == null) {
                        str3 = DataKt.TYPE_TOTP;
                    }
                    mutableState6.setValue(str3);
                    MutableState<String> mutableState7 = this.$algorithm$delegate;
                    Account account7 = this.$seed;
                    if (account7 == null || (str4 = account7.getAlgorithm()) == null) {
                        str4 = DataKt.ALG_SHA1;
                    }
                    mutableState7.setValue(str4);
                    MutableState<String> mutableState8 = this.$counter$delegate;
                    Account account8 = this.$seed;
                    mutableState8.setValue(String.valueOf(account8 != null ? account8.getCounter() : 0L));
                    MutableState<String> mutableState9 = this.$pin$delegate;
                    Account account9 = this.$seed;
                    String pin = account9 != null ? account9.getPin() : null;
                    if (pin == null) {
                        pin = "";
                    }
                    mutableState9.setValue(pin);
                    this.$error$delegate.setValue("");
                    AccountsPageKt.AddAccountDialog$lambda$32(this.$scanning$delegate, false);
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
