package com.db.glassauth;

import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableLongState;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* compiled from: MainActivity.kt */
@Metadata(m338d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m339d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m340k = 3, m341mv = {2, 4, 0}, m343xi = 1328)
@DebugMetadata(m349c = "com.db.glassauth.MainActivityKt$AuthApp$4$1", m350f = "MainActivity.kt", m351i = {}, m352l = {259}, m353m = "invokeSuspend", m354n = {}, m355nl = {-1}, m356s = {}, m357v = 2)
/* loaded from: classes3.dex */
final class MainActivityKt$AuthApp$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $appResumed$delegate;
    final /* synthetic */ MutableLongState $now$delegate;
    final /* synthetic */ MutableIntState $tab$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainActivityKt$AuthApp$4$1(MutableIntState mutableIntState, MutableState<Boolean> mutableState, MutableLongState mutableLongState, Continuation<? super MainActivityKt$AuthApp$4$1> continuation) {
        super(2, continuation);
        this.$tab$delegate = mutableIntState;
        this.$appResumed$delegate = mutableState;
        this.$now$delegate = mutableLongState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainActivityKt$AuthApp$4$1(this.$tab$delegate, this.$appResumed$delegate, this.$now$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MainActivityKt$AuthApp$4$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        int AuthApp$lambda$5;
        boolean AuthApp$lambda$80;
        MainActivityKt$AuthApp$4$1 mainActivityKt$AuthApp$4$1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                AuthApp$lambda$5 = MainActivityKt.AuthApp$lambda$5(this.$tab$delegate);
                if (AuthApp$lambda$5 == 0) {
                    AuthApp$lambda$80 = MainActivityKt.AuthApp$lambda$80(this.$appResumed$delegate);
                    if (AuthApp$lambda$80) {
                        mainActivityKt$AuthApp$4$1 = this;
                        break;
                    }
                }
                return Unit.INSTANCE;
            case 1:
                ResultKt.throwOnFailure($result);
                mainActivityKt$AuthApp$4$1 = this;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        do {
            mainActivityKt$AuthApp$4$1.$now$delegate.setLongValue(System.currentTimeMillis());
            mainActivityKt$AuthApp$4$1.label = 1;
        } while (DelayKt.delay(500L, mainActivityKt$AuthApp$4$1) != coroutine_suspended);
        return coroutine_suspended;
    }
}
