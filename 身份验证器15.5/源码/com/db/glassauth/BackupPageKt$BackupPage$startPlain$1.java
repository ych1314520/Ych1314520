package com.db.glassauth;

import android.content.Context;
import android.net.Uri;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.compose.runtime.MutableState;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: BackupPage.kt */
@Metadata(m338d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m339d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m340k = 3, m341mv = {2, 4, 0}, m343xi = 1328)
@DebugMetadata(m349c = "com.db.glassauth.BackupPageKt$BackupPage$startPlain$1", m350f = "BackupPage.kt", m351i = {}, m352l = {100}, m353m = "invokeSuspend", m354n = {}, m355nl = {107}, m356s = {}, m357v = 2)
/* loaded from: classes3.dex */
final class BackupPageKt$BackupPage$startPlain$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<Account> $accounts;
    final /* synthetic */ Context $context;
    final /* synthetic */ ManagedActivityResultLauncher<String, Uri> $createHtml;
    final /* synthetic */ ManagedActivityResultLauncher<String, Uri> $createJava;
    final /* synthetic */ ManagedActivityResultLauncher<String, Uri> $createTxt;
    final /* synthetic */ String $format;
    final /* synthetic */ MutableState<String> $pendingName$delegate;
    final /* synthetic */ MutableState<String> $pendingPlain$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BackupPageKt$BackupPage$startPlain$1(String str, ManagedActivityResultLauncher<String, Uri> managedActivityResultLauncher, ManagedActivityResultLauncher<String, Uri> managedActivityResultLauncher2, ManagedActivityResultLauncher<String, Uri> managedActivityResultLauncher3, List<Account> list, Context context, MutableState<String> mutableState, MutableState<String> mutableState2, Continuation<? super BackupPageKt$BackupPage$startPlain$1> continuation) {
        super(2, continuation);
        this.$format = str;
        this.$createTxt = managedActivityResultLauncher;
        this.$createHtml = managedActivityResultLauncher2;
        this.$createJava = managedActivityResultLauncher3;
        this.$accounts = list;
        this.$context = context;
        this.$pendingPlain$delegate = mutableState;
        this.$pendingName$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BackupPageKt$BackupPage$startPlain$1(this.$format, this.$createTxt, this.$createHtml, this.$createJava, this.$accounts, this.$context, this.$pendingPlain$delegate, this.$pendingName$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BackupPageKt$BackupPage$startPlain$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object withContext;
        String BackupPage$lambda$13;
        String BackupPage$lambda$132;
        String BackupPage$lambda$133;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                withContext = BuildersKt.withContext(Dispatchers.getDefault(), new BackupPageKt$BackupPage$startPlain$1$text$1(this.$format, this.$accounts, this.$context, null), this);
                if (withContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                withContext = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String text = (String) withContext;
        this.$pendingPlain$delegate.setValue(text);
        this.$pendingName$delegate.setValue(Export.INSTANCE.fileName(this.$format));
        String str = this.$format;
        if (Intrinsics.areEqual(str, "txt")) {
            ManagedActivityResultLauncher<String, Uri> managedActivityResultLauncher = this.$createTxt;
            BackupPage$lambda$133 = BackupPageKt.BackupPage$lambda$13(this.$pendingName$delegate);
            managedActivityResultLauncher.launch(BackupPage$lambda$133);
        } else if (Intrinsics.areEqual(str, "html")) {
            ManagedActivityResultLauncher<String, Uri> managedActivityResultLauncher2 = this.$createHtml;
            BackupPage$lambda$132 = BackupPageKt.BackupPage$lambda$13(this.$pendingName$delegate);
            managedActivityResultLauncher2.launch(BackupPage$lambda$132);
        } else {
            ManagedActivityResultLauncher<String, Uri> managedActivityResultLauncher3 = this.$createJava;
            BackupPage$lambda$13 = BackupPageKt.BackupPage$lambda$13(this.$pendingName$delegate);
            managedActivityResultLauncher3.launch(BackupPage$lambda$13);
        }
        return Unit.INSTANCE;
    }
}
