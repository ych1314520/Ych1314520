package com.db.glassauth;

import android.content.Context;
import android.net.Uri;
import android.widget.Toast;
import androidx.compose.runtime.MutableState;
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

/* compiled from: SettingsPage.kt */
@Metadata(m338d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m339d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m340k = 3, m341mv = {2, 4, 0}, m343xi = 1328)
@DebugMetadata(m349c = "com.db.glassauth.SettingsPageKt$BackgroundPicker$picker$1$1$1", m350f = "SettingsPage.kt", m351i = {}, m352l = {711}, m353m = "invokeSuspend", m354n = {}, m355nl = {712}, m356s = {}, m357v = 2)
/* loaded from: classes3.dex */
final class SettingsPageKt$BackgroundPicker$picker$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $ctx;
    final /* synthetic */ MutableState<Boolean> $loading$delegate;
    final /* synthetic */ Function1<String, Unit> $onCustomBg;
    final /* synthetic */ Uri $uri;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    SettingsPageKt$BackgroundPicker$picker$1$1$1(Context context, Uri uri, Function1<? super String, Unit> function1, MutableState<Boolean> mutableState, Continuation<? super SettingsPageKt$BackgroundPicker$picker$1$1$1> continuation) {
        super(2, continuation);
        this.$ctx = context;
        this.$uri = uri;
        this.$onCustomBg = function1;
        this.$loading$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SettingsPageKt$BackgroundPicker$picker$1$1$1(this.$ctx, this.$uri, this.$onCustomBg, this.$loading$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SettingsPageKt$BackgroundPicker$picker$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object saveCustomBg;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                saveCustomBg = CustomBgKt.saveCustomBg(this.$ctx, this.$uri, this);
                if (saveCustomBg == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                saveCustomBg = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String path = (String) saveCustomBg;
        SettingsPageKt.BackgroundPicker$lambda$2(this.$loading$delegate, false);
        if (path != null) {
            this.$onCustomBg.invoke(path);
        } else {
            Toast.makeText(this.$ctx, LocKt.m334S("s168"), 0).show();
        }
        return Unit.INSTANCE;
    }
}
