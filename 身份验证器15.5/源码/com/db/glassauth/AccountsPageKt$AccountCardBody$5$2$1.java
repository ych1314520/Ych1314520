package com.db.glassauth;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.p000ui.geometry.Offset;
import androidx.compose.p000ui.input.pointer.PointerInputEventHandler;
import androidx.compose.p000ui.input.pointer.PointerInputScope;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: AccountsPage.kt */
@Metadata(m340k = 3, m341mv = {2, 4, 0}, m343xi = 1328)
/* loaded from: classes3.dex */
final class AccountsPageKt$AccountCardBody$5$2$1 implements PointerInputEventHandler {
    final /* synthetic */ MutableState<Boolean> $copied$delegate;
    final /* synthetic */ State<String> $latestCode$delegate;
    final /* synthetic */ boolean $masked;
    final /* synthetic */ Function1<String, Unit> $onCopy;
    final /* synthetic */ Function0<Unit> $onLongPress;
    final /* synthetic */ MutableState<Boolean> $revealed$delegate;

    /* JADX WARN: Multi-variable type inference failed */
    AccountsPageKt$AccountCardBody$5$2$1(Function0<Unit> function0, boolean z, Function1<? super String, Unit> function1, MutableState<Boolean> mutableState, State<String> state, MutableState<Boolean> mutableState2) {
        this.$onLongPress = function0;
        this.$masked = z;
        this.$onCopy = function1;
        this.$revealed$delegate = mutableState;
        this.$latestCode$delegate = state;
        this.$copied$delegate = mutableState2;
    }

    @Override // androidx.compose.p000ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
        final Function0<Unit> function0 = this.$onLongPress;
        Function1 function1 = new Function1() { // from class: com.db.glassauth.AccountsPageKt$AccountCardBody$5$2$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit invoke$lambda$0;
                invoke$lambda$0 = AccountsPageKt$AccountCardBody$5$2$1.invoke$lambda$0(Function0.this, (Offset) obj);
                return invoke$lambda$0;
            }
        };
        final boolean z = this.$masked;
        final Function1<String, Unit> function12 = this.$onCopy;
        final MutableState<Boolean> mutableState = this.$revealed$delegate;
        final State<String> state = this.$latestCode$delegate;
        final MutableState<Boolean> mutableState2 = this.$copied$delegate;
        Object detectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default($this$invoke, null, function1, null, new Function1() { // from class: com.db.glassauth.AccountsPageKt$AccountCardBody$5$2$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit invoke$lambda$1;
                invoke$lambda$1 = AccountsPageKt$AccountCardBody$5$2$1.invoke$lambda$1(z, function12, mutableState, state, mutableState2, (Offset) obj);
                return invoke$lambda$1;
            }
        }, continuation, 5, null);
        return detectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? detectTapGestures$default : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1(boolean $masked, Function1 $onCopy, MutableState $revealed$delegate, State $latestCode$delegate, MutableState $copied$delegate, Offset it) {
        String AccountCardBody$lambda$9;
        if ($masked) {
            AccountsPageKt.AccountCardBody$lambda$2($revealed$delegate, true);
        } else {
            AccountCardBody$lambda$9 = AccountsPageKt.AccountCardBody$lambda$9($latestCode$delegate);
            $onCopy.invoke(AccountCardBody$lambda$9);
            AccountsPageKt.AccountCardBody$lambda$5($copied$delegate, true);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$0(Function0 $onLongPress, Offset it) {
        $onLongPress.invoke();
        return Unit.INSTANCE;
    }
}
