package com.db.glassauth;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.p000ui.geometry.Offset;
import androidx.compose.p000ui.input.pointer.PointerInputEventHandler;
import androidx.compose.p000ui.input.pointer.PointerInputScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: SettingsPage.kt */
@Metadata(m340k = 3, m341mv = {2, 4, 0}, m343xi = 1328)
/* loaded from: classes3.dex */
final class SettingsPageKt$PresetDot$1$1 implements PointerInputEventHandler {
    final /* synthetic */ Function0<Unit> $onClick;

    SettingsPageKt$PresetDot$1$1(Function0<Unit> function0) {
        this.$onClick = function0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$0(Function0 $onClick, Offset it) {
        $onClick.invoke();
        return Unit.INSTANCE;
    }

    @Override // androidx.compose.p000ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
        final Function0<Unit> function0 = this.$onClick;
        Object detectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default($this$invoke, null, null, null, new Function1() { // from class: com.db.glassauth.SettingsPageKt$PresetDot$1$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit invoke$lambda$0;
                invoke$lambda$0 = SettingsPageKt$PresetDot$1$1.invoke$lambda$0(Function0.this, (Offset) obj);
                return invoke$lambda$0;
            }
        }, continuation, 7, null);
        return detectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? detectTapGestures$default : Unit.INSTANCE;
    }
}
