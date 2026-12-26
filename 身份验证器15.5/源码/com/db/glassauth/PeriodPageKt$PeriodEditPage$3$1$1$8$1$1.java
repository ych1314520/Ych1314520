package com.db.glassauth;

import androidx.compose.foundation.ScrollState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PeriodPage.kt */
@Metadata(m338d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m339d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m340k = 3, m341mv = {2, 4, 0}, m343xi = 1328)
@DebugMetadata(m349c = "com.db.glassauth.PeriodPageKt$PeriodEditPage$3$1$1$8$1$1", m350f = "PeriodPage.kt", m351i = {}, m352l = {222, 223}, m353m = "invokeSuspend", m354n = {}, m355nl = {223, 224}, m356s = {}, m357v = 2)
/* loaded from: classes3.dex */
final class PeriodPageKt$PeriodEditPage$3$1$1$8$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ScrollState $scroll;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PeriodPageKt$PeriodEditPage$3$1$1$8$1$1(ScrollState scrollState, Continuation<? super PeriodPageKt$PeriodEditPage$3$1$1$8$1$1> continuation) {
        super(2, continuation);
        this.$scroll = scrollState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PeriodPageKt$PeriodEditPage$3$1$1$8$1$1(this.$scroll, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PeriodPageKt$PeriodEditPage$3$1$1$8$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0042 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            switch(r1) {
                case 0: goto L19;
                case 1: goto L15;
                case 2: goto L11;
                default: goto L9;
            }
        L9:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L11:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L43
        L15:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L2b
        L19:
            kotlin.ResultKt.throwOnFailure(r9)
            r1 = r8
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r2 = 1
            r8.label = r2
            r2 = 260(0x104, double:1.285E-321)
            java.lang.Object r1 = kotlinx.coroutines.DelayKt.delay(r2, r1)
            if (r1 != r0) goto L2b
            return r0
        L2b:
            androidx.compose.foundation.ScrollState r2 = r8.$scroll
            androidx.compose.foundation.ScrollState r1 = r8.$scroll
            int r3 = r1.getMaxValue()
            r5 = r8
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r1 = 2
            r8.label = r1
            r4 = 0
            r6 = 2
            r7 = 0
            java.lang.Object r1 = androidx.compose.foundation.ScrollState.animateScrollTo$default(r2, r3, r4, r5, r6, r7)
            if (r1 != r0) goto L43
            return r0
        L43:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.db.glassauth.PeriodPageKt$PeriodEditPage$3$1$1$8$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
