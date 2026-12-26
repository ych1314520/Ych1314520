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
import kotlinx.coroutines.CoroutineScope;

/* compiled from: Ui.kt */
@Metadata(m338d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m339d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m340k = 3, m341mv = {2, 4, 0}, m343xi = 1328)
@DebugMetadata(m349c = "com.db.glassauth.UiKt$AnimatedBackground$3$1", m350f = "Ui.kt", m351i = {1}, m352l = {605, 607}, m353m = "invokeSuspend", m354n = {"start"}, m355nl = {606, -1}, m356s = {"J$0"}, m357v = 2)
/* loaded from: classes3.dex */
final class UiKt$AnimatedBackground$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $animate;
    final /* synthetic */ MutableFloatState $progress$delegate;
    final /* synthetic */ boolean $resumed;
    long J$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UiKt$AnimatedBackground$3$1(boolean z, boolean z2, MutableFloatState mutableFloatState, Continuation<? super UiKt$AnimatedBackground$3$1> continuation) {
        super(2, continuation);
        this.$animate = z;
        this.$resumed = z2;
        this.$progress$delegate = mutableFloatState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UiKt$AnimatedBackground$3$1(this.$animate, this.$resumed, this.$progress$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((UiKt$AnimatedBackground$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object withFrameNanos;
        final long start;
        UiKt$AnimatedBackground$3$1 uiKt$AnimatedBackground$3$1;
        final MutableFloatState mutableFloatState;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (!this.$animate || !this.$resumed) {
                    return Unit.INSTANCE;
                }
                this.label = 1;
                withFrameNanos = MonotonicFrameClockKt.withFrameNanos(new Function1() { // from class: com.db.glassauth.UiKt$AnimatedBackground$3$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        long invokeSuspend$lambda$0;
                        invokeSuspend$lambda$0 = UiKt$AnimatedBackground$3$1.invokeSuspend$lambda$0(((Long) obj).longValue());
                        return Long.valueOf(invokeSuspend$lambda$0);
                    }
                }, this);
                if (withFrameNanos == coroutine_suspended) {
                    return coroutine_suspended;
                }
                start = ((Number) withFrameNanos).longValue();
                uiKt$AnimatedBackground$3$1 = this;
                do {
                    mutableFloatState = uiKt$AnimatedBackground$3$1.$progress$delegate;
                    uiKt$AnimatedBackground$3$1.J$0 = start;
                    uiKt$AnimatedBackground$3$1.label = 2;
                } while (MonotonicFrameClockKt.withFrameNanos(new Function1() { // from class: com.db.glassauth.UiKt$AnimatedBackground$3$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit invokeSuspend$lambda$1;
                        invokeSuspend$lambda$1 = UiKt$AnimatedBackground$3$1.invokeSuspend$lambda$1(start, mutableFloatState, ((Long) obj).longValue());
                        return invokeSuspend$lambda$1;
                    }
                }, uiKt$AnimatedBackground$3$1) != coroutine_suspended);
                return coroutine_suspended;
            case 1:
                ResultKt.throwOnFailure($result);
                withFrameNanos = $result;
                start = ((Number) withFrameNanos).longValue();
                uiKt$AnimatedBackground$3$1 = this;
                do {
                    mutableFloatState = uiKt$AnimatedBackground$3$1.$progress$delegate;
                    uiKt$AnimatedBackground$3$1.J$0 = start;
                    uiKt$AnimatedBackground$3$1.label = 2;
                } while (MonotonicFrameClockKt.withFrameNanos(new Function1() { // from class: com.db.glassauth.UiKt$AnimatedBackground$3$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit invokeSuspend$lambda$1;
                        invokeSuspend$lambda$1 = UiKt$AnimatedBackground$3$1.invokeSuspend$lambda$1(start, mutableFloatState, ((Long) obj).longValue());
                        return invokeSuspend$lambda$1;
                    }
                }, uiKt$AnimatedBackground$3$1) != coroutine_suspended);
                return coroutine_suspended;
            case 2:
                start = this.J$0;
                ResultKt.throwOnFailure($result);
                uiKt$AnimatedBackground$3$1 = this;
                do {
                    mutableFloatState = uiKt$AnimatedBackground$3$1.$progress$delegate;
                    uiKt$AnimatedBackground$3$1.J$0 = start;
                    uiKt$AnimatedBackground$3$1.label = 2;
                } while (MonotonicFrameClockKt.withFrameNanos(new Function1() { // from class: com.db.glassauth.UiKt$AnimatedBackground$3$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit invokeSuspend$lambda$1;
                        invokeSuspend$lambda$1 = UiKt$AnimatedBackground$3$1.invokeSuspend$lambda$1(start, mutableFloatState, ((Long) obj).longValue());
                        return invokeSuspend$lambda$1;
                    }
                }, uiKt$AnimatedBackground$3$1) != coroutine_suspended);
                return coroutine_suspended;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long invokeSuspend$lambda$0(long it) {
        return it;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x001f, code lost:
    
        if (r0 < r1) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit invokeSuspend$lambda$1(long r3, androidx.compose.runtime.MutableFloatState r5, long r6) {
        /*
            long r0 = r6 - r3
            float r0 = (float) r0
            r1 = 1315859240(0x4e6e6b28, float:1.0E9)
            float r0 = r0 / r1
            r1 = 1106247680(0x41f00000, float:30.0)
            float r0 = r0 / r1
            r1 = 1065353216(0x3f800000, float:1.0)
            float r0 = r0 % r1
            float r1 = com.db.glassauth.UiKt.access$AnimatedBackground$lambda$4(r5)
            r2 = 1022739087(0x3cf5c28f, float:0.03)
            float r1 = r1 + r2
            int r1 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r1 > 0) goto L21
            float r1 = com.db.glassauth.UiKt.access$AnimatedBackground$lambda$4(r5)
            int r1 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r1 >= 0) goto L24
        L21:
            com.db.glassauth.UiKt.access$AnimatedBackground$lambda$5(r5, r0)
        L24:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.db.glassauth.UiKt$AnimatedBackground$3$1.invokeSuspend$lambda$1(long, androidx.compose.runtime.MutableFloatState, long):kotlin.Unit");
    }
}
