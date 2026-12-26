package com.db.glassauth;

import android.content.Context;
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
import kotlinx.coroutines.CoroutineScope;

/* compiled from: BackupPage.kt */
@Metadata(m338d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m339d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m340k = 3, m341mv = {2, 4, 0}, m343xi = 1328)
@DebugMetadata(m349c = "com.db.glassauth.BackupPageKt$BackupPage$startPlain$1$text$1", m350f = "BackupPage.kt", m351i = {}, m352l = {}, m353m = "invokeSuspend", m354n = {}, m355nl = {}, m356s = {}, m357v = 2)
/* loaded from: classes3.dex */
final class BackupPageKt$BackupPage$startPlain$1$text$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ List<Account> $accounts;
    final /* synthetic */ Context $context;
    final /* synthetic */ String $format;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BackupPageKt$BackupPage$startPlain$1$text$1(String str, List<Account> list, Context context, Continuation<? super BackupPageKt$BackupPage$startPlain$1$text$1> continuation) {
        super(2, continuation);
        this.$format = str;
        this.$accounts = list;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BackupPageKt$BackupPage$startPlain$1$text$1(this.$format, this.$accounts, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((BackupPageKt$BackupPage$startPlain$1$text$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String str = this.$format;
                return Intrinsics.areEqual(str, "txt") ? Export.INSTANCE.txt(this.$accounts) : Intrinsics.areEqual(str, "html") ? Export.INSTANCE.html(this.$accounts, Settings.INSTANCE.codeGroup(this.$context)) : Export.INSTANCE.java(this.$accounts);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
