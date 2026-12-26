package com.db.glassauth;

import android.content.Context;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.runtime.MutableLongState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AccountsPage.kt */
@Metadata(m338d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m339d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m340k = 3, m341mv = {2, 4, 0}, m343xi = 1328)
@DebugMetadata(m349c = "com.db.glassauth.AccountsPageKt$AccountCardBody$3$1", m350f = "AccountsPage.kt", m351i = {0, 1, 2, 3, 4}, m352l = {440, 444, 445, 446, 448}, m353m = "invokeSuspend", m354n = {"crossed", "crossed", "crossed", "crossed", "crossed"}, m355nl = {442, 445, 446, 448, 450}, m356s = {"I$0", "I$0", "I$0", "I$0", "I$0"}, m357v = 2)
/* loaded from: classes3.dex */
final class AccountsPageKt$AccountCardBody$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Account $account;
    final /* synthetic */ Animatable<Float, AnimationVector1D> $blink;
    final /* synthetic */ Context $hapticContext;
    final /* synthetic */ long $periodStep;
    final /* synthetic */ MutableLongState $prevStep$delegate;
    final /* synthetic */ boolean $urgentFlash;
    int I$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AccountsPageKt$AccountCardBody$3$1(Account account, long j, Context context, Animatable<Float, AnimationVector1D> animatable, boolean z, MutableLongState mutableLongState, Continuation<? super AccountsPageKt$AccountCardBody$3$1> continuation) {
        super(2, continuation);
        this.$account = account;
        this.$periodStep = j;
        this.$hapticContext = context;
        this.$blink = animatable;
        this.$urgentFlash = z;
        this.$prevStep$delegate = mutableLongState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AccountsPageKt$AccountCardBody$3$1(this.$account, this.$periodStep, this.$hapticContext, this.$blink, this.$urgentFlash, this.$prevStep$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AccountsPageKt$AccountCardBody$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00f8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00d3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008f  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.db.glassauth.AccountsPageKt$AccountCardBody$3$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
