package com.db.glassauth;

import androidx.compose.runtime.MonotonicFrameClockKt;
import androidx.compose.runtime.MutableFloatState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AccountsPage.kt */
@Metadata(m338d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m339d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m340k = 3, m341mv = {2, 4, 0}, m343xi = 1328)
@DebugMetadata(m349c = "com.db.glassauth.AccountsPageKt$AccountCardBody$4$1", m350f = "AccountsPage.kt", m351i = {0, 0, 0}, m352l = {467}, m353m = "invokeSuspend", m354n = {"lastFrame", "lastWritten", "periodMs"}, m355nl = {-1}, m356s = {"L$0", "L$1", "J$0"}, m357v = 2)
/* loaded from: classes3.dex */
final class AccountsPageKt$AccountCardBody$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Account $account;
    final /* synthetic */ MutableFloatState $progress;
    final /* synthetic */ boolean $resumed;
    long J$0;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AccountsPageKt$AccountCardBody$4$1(Account account, boolean z, MutableFloatState mutableFloatState, Continuation<? super AccountsPageKt$AccountCardBody$4$1> continuation) {
        super(2, continuation);
        this.$account = account;
        this.$resumed = z;
        this.$progress = mutableFloatState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AccountsPageKt$AccountCardBody$4$1(this.$account, this.$resumed, this.$progress, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AccountsPageKt$AccountCardBody$4$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        AccountsPageKt$AccountCardBody$4$1 accountsPageKt$AccountCardBody$4$1;
        final Ref.FloatRef lastWritten;
        final Ref.LongRef lastFrame;
        final long periodMs;
        final MutableFloatState mutableFloatState;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (!this.$account.isTimed() || !this.$resumed) {
                    return Unit.INSTANCE;
                }
                long periodMs2 = this.$account.getPeriod() * 1000;
                Ref.LongRef lastFrame2 = new Ref.LongRef();
                Ref.FloatRef lastWritten2 = new Ref.FloatRef();
                lastWritten2.element = -1.0f;
                accountsPageKt$AccountCardBody$4$1 = this;
                lastWritten = lastWritten2;
                lastFrame = lastFrame2;
                periodMs = periodMs2;
                break;
            case 1:
                long periodMs3 = this.J$0;
                Ref.FloatRef lastWritten3 = (Ref.FloatRef) this.L$1;
                Ref.LongRef lastFrame3 = (Ref.LongRef) this.L$0;
                ResultKt.throwOnFailure($result);
                accountsPageKt$AccountCardBody$4$1 = this;
                lastWritten = lastWritten3;
                lastFrame = lastFrame3;
                periodMs = periodMs3;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        do {
            mutableFloatState = accountsPageKt$AccountCardBody$4$1.$progress;
            accountsPageKt$AccountCardBody$4$1.L$0 = lastFrame;
            accountsPageKt$AccountCardBody$4$1.L$1 = lastWritten;
            accountsPageKt$AccountCardBody$4$1.J$0 = periodMs;
            accountsPageKt$AccountCardBody$4$1.label = 1;
        } while (MonotonicFrameClockKt.withFrameNanos(new Function1() { // from class: com.db.glassauth.AccountsPageKt$AccountCardBody$4$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit invokeSuspend$lambda$0;
                invokeSuspend$lambda$0 = AccountsPageKt$AccountCardBody$4$1.invokeSuspend$lambda$0(Ref.LongRef.this, periodMs, lastWritten, mutableFloatState, ((Long) obj).longValue());
                return invokeSuspend$lambda$0;
            }
        }, accountsPageKt$AccountCardBody$4$1) != coroutine_suspended);
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(Ref.LongRef $lastFrame, long $periodMs, Ref.FloatRef $lastWritten, MutableFloatState $progress, long now) {
        if (now - $lastFrame.element < 33000000) {
            return Unit.INSTANCE;
        }
        $lastFrame.element = now;
        long left = $periodMs - (System.currentTimeMillis() % $periodMs);
        float v = RangesKt.coerceIn(left / $periodMs, 0.0f, 1.0f);
        if (Math.abs(v - $lastWritten.element) > 0.0015f || v < $lastWritten.element) {
            $lastWritten.element = v;
            $progress.setFloatValue(v);
        }
        return Unit.INSTANCE;
    }
}
