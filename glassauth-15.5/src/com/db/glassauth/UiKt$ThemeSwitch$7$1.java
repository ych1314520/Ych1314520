package com.db.glassauth;

import androidx.compose.foundation.gestures.PressGestureScope;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.p000ui.geometry.Offset;
import androidx.compose.p000ui.input.pointer.PointerInputEventHandler;
import androidx.compose.p000ui.input.pointer.PointerInputScope;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* compiled from: Ui.kt */
@Metadata(m340k = 3, m341mv = {2, 4, 0}, m343xi = 1328)
/* loaded from: classes3.dex */
final class UiKt$ThemeSwitch$7$1 implements PointerInputEventHandler {
    final /* synthetic */ Function0<Unit> $onToggle;
    final /* synthetic */ MutableState<Boolean> $pressed$delegate;

    UiKt$ThemeSwitch$7$1(MutableState<Boolean> mutableState, Function0<Unit> function0) {
        this.$pressed$delegate = mutableState;
        this.$onToggle = function0;
    }

    /* compiled from: Ui.kt */
    @Metadata(m338d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, m339d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/PressGestureScope;", "it", "Landroidx/compose/ui/geometry/Offset;"}, m340k = 3, m341mv = {2, 4, 0}, m343xi = 1328)
    @DebugMetadata(m349c = "com.db.glassauth.UiKt$ThemeSwitch$7$1$1", m350f = "Ui.kt", m351i = {0}, m352l = {409}, m353m = "invokeSuspend", m354n = {"$this$detectTapGestures"}, m355nl = {410}, m356s = {"L$0"}, m357v = 2)
    /* renamed from: com.db.glassauth.UiKt$ThemeSwitch$7$1$1 */
    static final class C10061 extends SuspendLambda implements Function3<PressGestureScope, Offset, Continuation<? super Unit>, Object> {
        final /* synthetic */ MutableState<Boolean> $pressed$delegate;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C10061(MutableState<Boolean> mutableState, Continuation<? super C10061> continuation) {
            super(3, continuation);
            this.$pressed$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(PressGestureScope pressGestureScope, Offset offset, Continuation<? super Unit> continuation) {
            return m6379invoked4ec7I(pressGestureScope, offset.m2828unboximpl(), continuation);
        }

        /* renamed from: invoke-d-4ec7I, reason: not valid java name */
        public final Object m6379invoked4ec7I(PressGestureScope pressGestureScope, long j, Continuation<? super Unit> continuation) {
            C10061 c10061 = new C10061(this.$pressed$delegate, continuation);
            c10061.L$0 = pressGestureScope;
            return c10061.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            PressGestureScope $this$detectTapGestures = (PressGestureScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    UiKt.ThemeSwitch$lambda$2(this.$pressed$delegate, true);
                    this.L$0 = SpillingKt.nullOutSpilledVariable($this$detectTapGestures);
                    this.label = 1;
                    if ($this$detectTapGestures.tryAwaitRelease(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            UiKt.ThemeSwitch$lambda$2(this.$pressed$delegate, false);
            return Unit.INSTANCE;
        }
    }

    @Override // androidx.compose.p000ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
        C10061 c10061 = new C10061(this.$pressed$delegate, null);
        final Function0<Unit> function0 = this.$onToggle;
        Object detectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default($this$invoke, null, null, c10061, new Function1() { // from class: com.db.glassauth.UiKt$ThemeSwitch$7$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit invoke$lambda$0;
                invoke$lambda$0 = UiKt$ThemeSwitch$7$1.invoke$lambda$0(Function0.this, (Offset) obj);
                return invoke$lambda$0;
            }
        }, continuation, 3, null);
        return detectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? detectTapGestures$default : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$0(Function0 $onToggle, Offset it) {
        $onToggle.invoke();
        return Unit.INSTANCE;
    }
}
