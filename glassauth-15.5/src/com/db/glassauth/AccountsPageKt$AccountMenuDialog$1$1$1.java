package com.db.glassauth;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.p000ui.geometry.Offset;
import androidx.compose.p000ui.input.pointer.PointerInputEventHandler;
import androidx.compose.p000ui.input.pointer.PointerInputScope;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: AccountsPage.kt */
@Metadata(m340k = 3, m341mv = {2, 4, 0}, m343xi = 1328)
/* loaded from: classes3.dex */
final class AccountsPageKt$AccountMenuDialog$1$1$1 implements PointerInputEventHandler {
    final /* synthetic */ MutableState<Boolean> $expanded$delegate;

    AccountsPageKt$AccountMenuDialog$1$1$1(MutableState<Boolean> mutableState) {
        this.$expanded$delegate = mutableState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$0(MutableState $expanded$delegate, Offset it) {
        boolean AccountMenuDialog$lambda$4;
        AccountMenuDialog$lambda$4 = AccountsPageKt.AccountMenuDialog$lambda$4($expanded$delegate);
        AccountsPageKt.AccountMenuDialog$lambda$5($expanded$delegate, !AccountMenuDialog$lambda$4);
        return Unit.INSTANCE;
    }

    @Override // androidx.compose.p000ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
        final MutableState<Boolean> mutableState = this.$expanded$delegate;
        Object detectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default($this$invoke, null, null, null, new Function1() { // from class: com.db.glassauth.AccountsPageKt$AccountMenuDialog$1$1$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit invoke$lambda$0;
                invoke$lambda$0 = AccountsPageKt$AccountMenuDialog$1$1$1.invoke$lambda$0(MutableState.this, (Offset) obj);
                return invoke$lambda$0;
            }
        }, continuation, 7, null);
        return detectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? detectTapGestures$default : Unit.INSTANCE;
    }
}
