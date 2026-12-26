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
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MainActivity.kt */
@Metadata(m338d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m339d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m340k = 3, m341mv = {2, 4, 0}, m343xi = 1328)
@DebugMetadata(m349c = "com.db.glassauth.MainActivityKt$AuthApp$2$1", m350f = "MainActivity.kt", m351i = {}, m352l = {}, m353m = "invokeSuspend", m354n = {}, m355nl = {}, m356s = {}, m357v = 2)
/* loaded from: classes3.dex */
final class MainActivityKt$AuthApp$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $authAvailable;
    final /* synthetic */ MutableState<String> $lockError$delegate;
    final /* synthetic */ MutableState<Boolean> $locked$delegate;
    final /* synthetic */ MainActivity $mainActivity;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainActivityKt$AuthApp$2$1(boolean z, MutableState<Boolean> mutableState, MainActivity mainActivity, MutableState<String> mutableState2, Continuation<? super MainActivityKt$AuthApp$2$1> continuation) {
        super(2, continuation);
        this.$authAvailable = z;
        this.$locked$delegate = mutableState;
        this.$mainActivity = mainActivity;
        this.$lockError$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainActivityKt$AuthApp$2$1(this.$authAvailable, this.$locked$delegate, this.$mainActivity, this.$lockError$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MainActivityKt$AuthApp$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        boolean AuthApp$lambda$44;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                AuthApp$lambda$44 = MainActivityKt.AuthApp$lambda$44(this.$locked$delegate);
                if (AuthApp$lambda$44 && this.$authAvailable) {
                    MainActivityKt.AuthApp$requestUnlock(this.$mainActivity, this.$authAvailable, this.$lockError$delegate, this.$locked$delegate);
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
