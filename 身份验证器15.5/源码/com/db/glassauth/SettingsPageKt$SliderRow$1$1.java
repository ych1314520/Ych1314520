package com.db.glassauth;

import androidx.compose.runtime.SnapshotStateKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: SettingsPage.kt */
@Metadata(m338d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m339d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m340k = 3, m341mv = {2, 4, 0}, m343xi = 1328)
@DebugMetadata(m349c = "com.db.glassauth.SettingsPageKt$SliderRow$1$1", m350f = "SettingsPage.kt", m351i = {}, m352l = {865}, m353m = "invokeSuspend", m354n = {}, m355nl = {869}, m356s = {}, m357v = 2)
/* loaded from: classes3.dex */
final class SettingsPageKt$SliderRow$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $onCommit;
    final /* synthetic */ Function0<Float> $value;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SettingsPageKt$SliderRow$1$1(Function0<Float> function0, Function0<Unit> function02, Continuation<? super SettingsPageKt$SliderRow$1$1> continuation) {
        super(2, continuation);
        this.$value = function0;
        this.$onCommit = function02;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SettingsPageKt$SliderRow$1$1(this.$value, this.$onCommit, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SettingsPageKt$SliderRow$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                final Function0<Float> function0 = this.$value;
                this.label = 1;
                if (FlowKt.collectLatest(FlowKt.drop(SnapshotStateKt.snapshotFlow(new Function0() { // from class: com.db.glassauth.SettingsPageKt$SliderRow$1$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        float invokeSuspend$lambda$0;
                        invokeSuspend$lambda$0 = SettingsPageKt$SliderRow$1$1.invokeSuspend$lambda$0(Function0.this);
                        return Float.valueOf(invokeSuspend$lambda$0);
                    }
                }), 1), new C10042(this.$onCommit, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float invokeSuspend$lambda$0(Function0 $value) {
        return ((Number) $value.invoke()).floatValue();
    }

    /* compiled from: SettingsPage.kt */
    @Metadata(m338d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m339d2 = {"<anonymous>", "", "it", ""}, m340k = 3, m341mv = {2, 4, 0}, m343xi = 1328)
    @DebugMetadata(m349c = "com.db.glassauth.SettingsPageKt$SliderRow$1$1$2", m350f = "SettingsPage.kt", m351i = {}, m352l = {866}, m353m = "invokeSuspend", m354n = {}, m355nl = {867}, m356s = {}, m357v = 2)
    /* renamed from: com.db.glassauth.SettingsPageKt$SliderRow$1$1$2 */
    static final class C10042 extends SuspendLambda implements Function2<Float, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $onCommit;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C10042(Function0<Unit> function0, Continuation<? super C10042> continuation) {
            super(2, continuation);
            this.$onCommit = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C10042(this.$onCommit, continuation);
        }

        public final Object invoke(float f, Continuation<? super Unit> continuation) {
            return ((C10042) create(Float.valueOf(f), continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Float f, Continuation<? super Unit> continuation) {
            return invoke(f.floatValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (DelayKt.delay(500L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this.$onCommit.invoke();
            return Unit.INSTANCE;
        }
    }
}
