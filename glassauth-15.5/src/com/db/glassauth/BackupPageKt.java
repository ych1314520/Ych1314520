package com.db.glassauth;

import android.content.Context;
import android.net.Uri;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.autofill.HintConstants;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.text.BasicTextKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.graphics.Color;
import androidx.compose.p000ui.graphics.ColorKt;
import androidx.compose.p000ui.graphics.ColorProducer;
import androidx.compose.p000ui.graphics.Shadow;
import androidx.compose.p000ui.graphics.drawscope.DrawStyle;
import androidx.compose.p000ui.text.PlatformTextStyle;
import androidx.compose.p000ui.text.TextLayoutResult;
import androidx.compose.p000ui.text.TextStyle;
import androidx.compose.p000ui.text.font.FontFamily;
import androidx.compose.p000ui.text.font.FontStyle;
import androidx.compose.p000ui.text.font.FontSynthesis;
import androidx.compose.p000ui.text.font.FontWeight;
import androidx.compose.p000ui.text.intl.LocaleList;
import androidx.compose.p000ui.text.style.BaselineShift;
import androidx.compose.p000ui.text.style.LineHeightStyle;
import androidx.compose.p000ui.text.style.TextDecoration;
import androidx.compose.p000ui.text.style.TextGeometricTransform;
import androidx.compose.p000ui.text.style.TextIndent;
import androidx.compose.p000ui.text.style.TextMotion;
import androidx.compose.p000ui.unit.C0781Dp;
import androidx.compose.p000ui.unit.TextUnitKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.core.view.PointerIconCompat;
import com.kyant.backdrop.Backdrop;
import com.kyant.backdrop.catalog.components.LiquidButtonKt;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: BackupPage.kt */
@Metadata(m338d1 = {"\u0000@\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\u001aO\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0018\u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00010\bH\u0001b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r¢\u0006\u0002\u0010\t\u001aq\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00122\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u00172\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00010\bH\u0001b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r¢\u0006\u0002\u0010\u0019¨\u0006\u001a²\u0006\n\u0010\u001b\u001a\u00020\u0010X\u008a\u008e\u0002²\u0006\n\u0010\u001c\u001a\u00020\u0010X\u008a\u008e\u0002²\u0006\f\u0010\u001d\u001a\u0004\u0018\u00010\u0012X\u008a\u008e\u0002²\u0006\f\u0010\u001e\u001a\u0004\u0018\u00010\u0012X\u008a\u008e\u0002²\u0006\n\u0010\u001f\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010 \u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010!\u001a\u00020\u0010X\u008a\u008e\u0002²\u0006\f\u0010\"\u001a\u0004\u0018\u00010\u0012X\u008a\u008e\u0002²\u0006\f\u0010#\u001a\u0004\u0018\u00010\u0012X\u008a\u008e\u0002²\u0006\n\u0010$\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010%\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010&\u001a\u00020\u0012X\u008a\u008e\u0002"}, m339d2 = {"BackupPage", "", "backdrop", "Lcom/kyant/backdrop/Backdrop;", "accounts", "", "Lcom/db/glassauth/Account;", "onImport", "Lkotlin/Function1;", "(Lcom/kyant/backdrop/Backdrop;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "PasswordDialog", "visible", "", "title", "", "hint", "requireConfirm", "confirmLabel", "onDismiss", "Lkotlin/Function0;", "onConfirm", "(Lcom/kyant/backdrop/Backdrop;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "GlassAuth:app_debug", "exportPasswordDialog", "importPasswordDialog", "pendingExport", "pendingPlain", "pendingName", "plainFormat", "plainConfirm", "pendingImportText", "message", HintConstants.AUTOFILL_HINT_PASSWORD, "confirm", "error"}, m340k = 2, m341mv = {2, 4, 0}, m343xi = 48)
/* loaded from: classes3.dex */
public final class BackupPageKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackupPage$lambda$40(Backdrop backdrop, List list, Function1 function1, int i, Composer composer, int i2) {
        BackupPage(backdrop, list, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PasswordDialog$lambda$11(Backdrop backdrop, boolean z, String str, String str2, boolean z2, String str3, Function0 function0, Function1 function1, int i, Composer composer, int i2) {
        PasswordDialog(backdrop, z, str, str2, z2, str3, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:122:0x05d5, code lost:
    
        if (r7 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x03a2, code lost:
    
        if (r6 != androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L109;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x04d2  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x04f5  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0516  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x05a1  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x05c2  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x05cd  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0618  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x067f  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x06fb  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x068d  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0626  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x05d9  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x04e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void BackupPage(final com.kyant.backdrop.Backdrop r39, final java.util.List<com.db.glassauth.Account> r40, final kotlin.jvm.functions.Function1<? super java.util.List<com.db.glassauth.Account>, kotlin.Unit> r41, androidx.compose.runtime.Composer r42, final int r43) {
        /*
            Method dump skipped, instructions count: 1818
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.db.glassauth.BackupPageKt.BackupPage(com.kyant.backdrop.Backdrop, java.util.List, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int):void");
    }

    private static final boolean BackupPage$lambda$1(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void BackupPage$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean BackupPage$lambda$4(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BackupPage$lambda$5(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String BackupPage$lambda$7(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String BackupPage$lambda$10(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String BackupPage$lambda$13(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String BackupPage$lambda$16(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean BackupPage$lambda$19(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void BackupPage$lambda$20(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String BackupPage$lambda$22(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String BackupPage$lambda$25(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackupPage$lambda$27$0(CoroutineScope $scope, MutableState $pendingExport$delegate, List $accounts, Context $context, MutableState $message$delegate, Uri uri) {
        String data = BackupPage$lambda$7($pendingExport$delegate);
        $pendingExport$delegate.setValue(null);
        if (uri != null && data != null) {
            BuildersKt__Builders_commonKt.launch$default($scope, null, null, new BackupPageKt$BackupPage$createDocument$1$1$1($accounts, $context, uri, data, $message$delegate, null), 3, null);
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    private static final void BackupPage$writePlain(CoroutineScope scope, MutableState<String> mutableState, Context context, MutableState<String> mutableState2, MutableState<String> mutableState3, Uri uri) {
        String data = BackupPage$lambda$10(mutableState);
        mutableState.setValue(null);
        if (uri != null && data != null) {
            BuildersKt__Builders_commonKt.launch$default(scope, null, null, new BackupPageKt$BackupPage$writePlain$1(context, uri, data, mutableState2, mutableState3, null), 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackupPage$lambda$28$0(CoroutineScope $scope, MutableState $pendingPlain$delegate, Context $context, MutableState $pendingName$delegate, MutableState $message$delegate, Uri it) {
        BackupPage$writePlain($scope, $pendingPlain$delegate, $context, $pendingName$delegate, $message$delegate, it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackupPage$lambda$29$0(CoroutineScope $scope, MutableState $pendingPlain$delegate, Context $context, MutableState $pendingName$delegate, MutableState $message$delegate, Uri it) {
        BackupPage$writePlain($scope, $pendingPlain$delegate, $context, $pendingName$delegate, $message$delegate, it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackupPage$lambda$30$0(CoroutineScope $scope, MutableState $pendingPlain$delegate, Context $context, MutableState $pendingName$delegate, MutableState $message$delegate, Uri it) {
        BackupPage$writePlain($scope, $pendingPlain$delegate, $context, $pendingName$delegate, $message$delegate, it);
        return Unit.INSTANCE;
    }

    private static final void BackupPage$startPlain(CoroutineScope scope, ManagedActivityResultLauncher<String, Uri> managedActivityResultLauncher, ManagedActivityResultLauncher<String, Uri> managedActivityResultLauncher2, ManagedActivityResultLauncher<String, Uri> managedActivityResultLauncher3, List<Account> list, Context context, MutableState<String> mutableState, MutableState<String> mutableState2, String format) {
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new BackupPageKt$BackupPage$startPlain$1(format, managedActivityResultLauncher, managedActivityResultLauncher2, managedActivityResultLauncher3, list, context, mutableState, mutableState2, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackupPage$lambda$31$0(CoroutineScope $scope, Context $context, MutableState $message$delegate, MutableState $pendingImportText$delegate, MutableState $importPasswordDialog$delegate, Uri uri) {
        if (uri == null) {
            return Unit.INSTANCE;
        }
        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new BackupPageKt$BackupPage$openDocument$1$1$1($context, uri, $message$delegate, $pendingImportText$delegate, $importPasswordDialog$delegate, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackupPage$lambda$32(final Backdrop $backdrop, final Palette $p, final List $accounts, final MutableState $exportPasswordDialog$delegate, final MutableState $plainFormat$delegate, final MutableState $plainConfirm$delegate, final ManagedActivityResultLauncher $openDocument, ColumnScope PageColumn, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(PageColumn, "$this$PageColumn");
        ComposerKt.sourceInformation($composer, "C139@5374L12,139@5345L42,142@5450L15,140@5396L79,145@5505L757,145@5485L777,167@6292L1695,167@6272L1715,208@8017L730,208@7997L750,229@8777L1266,229@8757L1286:BackupPage.kt#uui60x");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(648620301, $changed, -1, "com.db.glassauth.BackupPage.<anonymous> (BackupPage.kt:139)");
            }
            BasicTextKt.m1676BasicTextRWo7tUw(LocKt.m334S("s065"), (Modifier) null, UiKt.titleStyle($composer, 0), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer, 0, PointerIconCompat.TYPE_ZOOM_IN);
            BasicTextKt.m1676BasicTextRWo7tUw(LocKt.m334S("s066"), (Modifier) null, UiKt.subtitleStyle($composer, 0), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer, 0, PointerIconCompat.TYPE_ZOOM_IN);
            UiKt.GlassCard($backdrop, 0, ComposableLambdaKt.rememberComposableLambda(-150666948, true, new Function3() { // from class: com.db.glassauth.BackupPageKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit BackupPage$lambda$32$0;
                    BackupPage$lambda$32$0 = BackupPageKt.BackupPage$lambda$32$0(Palette.this, $accounts, $backdrop, $exportPasswordDialog$delegate, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return BackupPage$lambda$32$0;
                }
            }, $composer, 54), $composer, 384, 2);
            UiKt.GlassCard($backdrop, 0, ComposableLambdaKt.rememberComposableLambda(-106789261, true, new Function3() { // from class: com.db.glassauth.BackupPageKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit BackupPage$lambda$32$1;
                    BackupPage$lambda$32$1 = BackupPageKt.BackupPage$lambda$32$1(Palette.this, $backdrop, $plainFormat$delegate, $plainConfirm$delegate, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return BackupPage$lambda$32$1;
                }
            }, $composer, 54), $composer, 384, 2);
            UiKt.GlassCard($backdrop, 0, ComposableLambdaKt.rememberComposableLambda(-184779532, true, new Function3() { // from class: com.db.glassauth.BackupPageKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit BackupPage$lambda$32$2;
                    BackupPage$lambda$32$2 = BackupPageKt.BackupPage$lambda$32$2(Palette.this, $openDocument, $backdrop, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return BackupPage$lambda$32$2;
                }
            }, $composer, 54), $composer, 384, 2);
            UiKt.GlassCard($backdrop, 0, ComposableLambdaKt.rememberComposableLambda(-262769803, true, new Function3() { // from class: com.db.glassauth.BackupPageKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit BackupPage$lambda$32$3;
                    BackupPage$lambda$32$3 = BackupPageKt.BackupPage$lambda$32$3(Palette.this, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return BackupPage$lambda$32$3;
                }
            }, $composer, 54), $composer, 384, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackupPage$lambda$32$0(Palette $p, List $accounts, Backdrop $backdrop, final MutableState $exportPasswordDialog$delegate, ColumnScope GlassCard, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(GlassCard, "$this$GlassCard");
        ComposerKt.sourceInformation($composer, "C146@5519L151,150@5683L29,154@5841L14,151@5725L144,156@5882L30,158@5965L31,157@5925L327:BackupPage.kt#uui60x");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-150666948, $changed, -1, "com.db.glassauth.BackupPage.<anonymous>.<anonymous> (BackupPage.kt:146)");
            }
            BasicTextKt.m1676BasicTextRWo7tUw(LocKt.m334S("s067"), (Modifier) null, new TextStyle($p.m6312getBody0d7_KjU(), TextUnitKt.getSp(15), FontWeight.INSTANCE.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer, 0, PointerIconCompat.TYPE_ZOOM_IN);
            SpacerKt.Spacer(SizeKt.m1315height3ABfNKs(Modifier.INSTANCE, C0781Dp.m5779constructorimpl(6)), $composer, 6);
            String format = String.format(LocKt.m334S("s068"), Arrays.copyOf(new Object[]{Integer.valueOf($accounts.size())}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            BasicTextKt.m1676BasicTextRWo7tUw(format + LocKt.m334S("s069"), (Modifier) null, UiKt.captionStyle($composer, 0), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer, 0, PointerIconCompat.TYPE_ZOOM_IN);
            SpacerKt.Spacer(SizeKt.m1315height3ABfNKs(Modifier.INSTANCE, C0781Dp.m5779constructorimpl(14)), $composer, 6);
            long Color = ColorKt.Color(4278879487L);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart($composer, 1237965787, "CC(remember):BackupPage.kt#9igjgp");
            Object rememberedValue = $composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                Object obj = new Function0() { // from class: com.db.glassauth.BackupPageKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit BackupPage$lambda$32$0$0$0;
                        BackupPage$lambda$32$0$0$0 = BackupPageKt.BackupPage$lambda$32$0$0$0(MutableState.this);
                        return BackupPage$lambda$32$0$0$0;
                    }
                };
                $composer.updateRememberedValue(obj);
                rememberedValue = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            LiquidButtonKt.m6434LiquidButtonFg7CxbU((Function0) rememberedValue, $backdrop, fillMaxWidth$default, false, Color, 0L, 0.0f, 0.0f, ComposableSingletons$BackupPageKt.INSTANCE.getLambda$1968534673$GlassAuth_app_debug(), $composer, 100688262, 232);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackupPage$lambda$32$0$0$0(MutableState $exportPasswordDialog$delegate) {
        BackupPage$lambda$2($exportPasswordDialog$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0245  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit BackupPage$lambda$32$1(final com.db.glassauth.Palette r46, com.kyant.backdrop.Backdrop r47, final androidx.compose.runtime.MutableState r48, final androidx.compose.runtime.MutableState r49, androidx.compose.foundation.layout.ColumnScope r50, androidx.compose.runtime.Composer r51, int r52) {
        /*
            Method dump skipped, instructions count: 1026
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.db.glassauth.BackupPageKt.BackupPage$lambda$32$1(com.db.glassauth.Palette, com.kyant.backdrop.Backdrop, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackupPage$lambda$32$1$0$0$0(MutableState $plainFormat$delegate, MutableState $plainConfirm$delegate) {
        $plainFormat$delegate.setValue("txt");
        BackupPage$lambda$20($plainConfirm$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackupPage$lambda$32$1$0$1(Palette $p, RowScope LiquidButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(LiquidButton, "$this$LiquidButton");
        ComposerKt.sourceInformation($composer, "C184@7014L73:BackupPage.kt#uui60x");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-733717276, $changed, -1, "com.db.glassauth.BackupPage.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BackupPage.kt:184)");
            }
            BasicTextKt.m1676BasicTextRWo7tUw(LocKt.m334S("s211"), (Modifier) null, new TextStyle($p.m6312getBody0d7_KjU(), TextUnitKt.getSp(13), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer, 0, PointerIconCompat.TYPE_ZOOM_IN);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackupPage$lambda$32$1$0$2$0(MutableState $plainFormat$delegate, MutableState $plainConfirm$delegate) {
        $plainFormat$delegate.setValue("html");
        BackupPage$lambda$20($plainConfirm$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackupPage$lambda$32$1$0$3(Palette $p, RowScope LiquidButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(LiquidButton, "$this$LiquidButton");
        ComposerKt.sourceInformation($composer, "C191@7345L73:BackupPage.kt#uui60x");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(393258701, $changed, -1, "com.db.glassauth.BackupPage.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BackupPage.kt:191)");
            }
            BasicTextKt.m1676BasicTextRWo7tUw(LocKt.m334S("s212"), (Modifier) null, new TextStyle($p.m6312getBody0d7_KjU(), TextUnitKt.getSp(13), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer, 0, PointerIconCompat.TYPE_ZOOM_IN);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackupPage$lambda$32$1$0$4$0(MutableState $plainFormat$delegate, MutableState $plainConfirm$delegate) {
        $plainFormat$delegate.setValue("java");
        BackupPage$lambda$20($plainConfirm$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackupPage$lambda$32$1$0$5(Palette $p, RowScope LiquidButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(LiquidButton, "$this$LiquidButton");
        ComposerKt.sourceInformation($composer, "C198@7676L73:BackupPage.kt#uui60x");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(222419244, $changed, -1, "com.db.glassauth.BackupPage.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BackupPage.kt:198)");
            }
            BasicTextKt.m1676BasicTextRWo7tUw(LocKt.m334S("s213"), (Modifier) null, new TextStyle($p.m6312getBody0d7_KjU(), TextUnitKt.getSp(13), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer, 0, PointerIconCompat.TYPE_ZOOM_IN);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackupPage$lambda$32$2(final Palette $p, final ManagedActivityResultLauncher $openDocument, Backdrop $backdrop, ColumnScope GlassCard, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(GlassCard, "$this$GlassCard");
        ComposerKt.sourceInformation($composer, "C209@8031L151,213@8195L29,217@8331L14,214@8237L122,219@8372L30,221@8455L73,224@8632L105,220@8415L322:BackupPage.kt#uui60x");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-184779532, $changed, -1, "com.db.glassauth.BackupPage.<anonymous>.<anonymous> (BackupPage.kt:209)");
            }
            BasicTextKt.m1676BasicTextRWo7tUw(LocKt.m334S("s071"), (Modifier) null, new TextStyle($p.m6312getBody0d7_KjU(), TextUnitKt.getSp(15), FontWeight.INSTANCE.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer, 0, PointerIconCompat.TYPE_ZOOM_IN);
            SpacerKt.Spacer(SizeKt.m1315height3ABfNKs(Modifier.INSTANCE, C0781Dp.m5779constructorimpl(6)), $composer, 6);
            BasicTextKt.m1676BasicTextRWo7tUw(LocKt.m334S("s072") + LocKt.m334S("s073"), (Modifier) null, UiKt.captionStyle($composer, 0), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer, 0, PointerIconCompat.TYPE_ZOOM_IN);
            SpacerKt.Spacer(SizeKt.m1315height3ABfNKs(Modifier.INSTANCE, C0781Dp.m5779constructorimpl(14)), $composer, 6);
            ComposerKt.sourceInformationMarkerStart($composer, -1479457027, "CC(remember):BackupPage.kt#9igjgp");
            boolean changedInstance = $composer.changedInstance($openDocument);
            Object rememberedValue = $composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                Object obj = new Function0() { // from class: com.db.glassauth.BackupPageKt$$ExternalSyntheticLambda27
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit BackupPage$lambda$32$2$0$0;
                        BackupPage$lambda$32$2$0$0 = BackupPageKt.BackupPage$lambda$32$2$0$0(ManagedActivityResultLauncher.this);
                        return BackupPage$lambda$32$2$0$0;
                    }
                };
                $composer.updateRememberedValue(obj);
                rememberedValue = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            LiquidButtonKt.m6434LiquidButtonFg7CxbU((Function0) rememberedValue, $backdrop, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, 0L, 0L, 0.0f, 0.0f, ComposableLambdaKt.rememberComposableLambda(553479945, true, new Function3() { // from class: com.db.glassauth.BackupPageKt$$ExternalSyntheticLambda28
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    Unit BackupPage$lambda$32$2$1;
                    BackupPage$lambda$32$2$1 = BackupPageKt.BackupPage$lambda$32$2$1(Palette.this, (RowScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    return BackupPage$lambda$32$2$1;
                }
            }, $composer, 54), $composer, 100663680, 248);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackupPage$lambda$32$2$0$0(ManagedActivityResultLauncher $openDocument) {
        $openDocument.launch(new String[]{"application/json", "text/plain", "*/*"});
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackupPage$lambda$32$2$1(Palette $p, RowScope LiquidButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(LiquidButton, "$this$LiquidButton");
        ComposerKt.sourceInformation($composer, "C225@8650L73:BackupPage.kt#uui60x");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(553479945, $changed, -1, "com.db.glassauth.BackupPage.<anonymous>.<anonymous>.<anonymous> (BackupPage.kt:225)");
            }
            BasicTextKt.m1676BasicTextRWo7tUw(LocKt.m334S("s074"), (Modifier) null, new TextStyle($p.m6312getBody0d7_KjU(), TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer, 0, PointerIconCompat.TYPE_ZOOM_IN);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackupPage$lambda$32$3(Palette $p, ColumnScope GlassCard, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(GlassCard, "$this$GlassCard");
        ComposerKt.sourceInformation($composer, "C230@8791L151,234@8955L29,235@8997L633,250@9643L29,253@9747L14,251@9685L90,255@9788L29,256@9830L203:BackupPage.kt#uui60x");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-262769803, $changed, -1, "com.db.glassauth.BackupPage.<anonymous>.<anonymous> (BackupPage.kt:230)");
            }
            BasicTextKt.m1676BasicTextRWo7tUw(LocKt.m334S("s075"), (Modifier) null, new TextStyle($p.m6312getBody0d7_KjU(), TextUnitKt.getSp(15), FontWeight.INSTANCE.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer, 0, PointerIconCompat.TYPE_ZOOM_IN);
            SpacerKt.Spacer(SizeKt.m1315height3ABfNKs(Modifier.INSTANCE, C0781Dp.m5779constructorimpl(8)), $composer, 6);
            BasicTextKt.m1676BasicTextRWo7tUw("{\n  \"format\": \"glassauth-backup\",\n  \"kdf\": \"PBKDF2-HMAC-SHA256\",\n  \"iterations\": 120000,\n  \"cipher\": \"AES-256-GCM\",\n  \"salt\": \"…\", \"iv\": \"…\", \"data\": \"…\"\n}", (Modifier) null, new TextStyle($p.m6315getLabel0d7_KjU(), TextUnitKt.getSp(11), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamily.INSTANCE.getMonospace(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(16), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646108, (DefaultConstructorMarker) null), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer, 0, PointerIconCompat.TYPE_ZOOM_IN);
            SpacerKt.Spacer(SizeKt.m1315height3ABfNKs(Modifier.INSTANCE, C0781Dp.m5779constructorimpl(8)), $composer, 6);
            BasicTextKt.m1676BasicTextRWo7tUw(LocKt.m334S("s076"), (Modifier) null, UiKt.captionStyle($composer, 0), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer, 0, PointerIconCompat.TYPE_ZOOM_IN);
            SpacerKt.Spacer(SizeKt.m1315height3ABfNKs(Modifier.INSTANCE, C0781Dp.m5779constructorimpl(6)), $composer, 6);
            BasicTextKt.m1676BasicTextRWo7tUw("type: totp | steam —— Steam 账户存 type=steam、digits=5，算法和 Steam Guard 一致", (Modifier) null, new TextStyle($p.m6315getLabel0d7_KjU(), TextUnitKt.getSp(11), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(16), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646140, (DefaultConstructorMarker) null), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer, 6, PointerIconCompat.TYPE_ZOOM_IN);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackupPage$lambda$33$0(MutableState $exportPasswordDialog$delegate) {
        BackupPage$lambda$2($exportPasswordDialog$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackupPage$lambda$34$0(ManagedActivityResultLauncher $createDocument, List $accounts, MutableState $exportPasswordDialog$delegate, MutableState $message$delegate, MutableState $pendingExport$delegate, String password) {
        Object m6506constructorimpl;
        Intrinsics.checkNotNullParameter(password, "password");
        try {
            Result.Companion companion = Result.INSTANCE;
            m6506constructorimpl = Result.m6506constructorimpl(Backup.INSTANCE.exportJson($accounts, password));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            m6506constructorimpl = Result.m6506constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m6512isFailureimpl(m6506constructorimpl)) {
            m6506constructorimpl = null;
        }
        String json = (String) m6506constructorimpl;
        BackupPage$lambda$2($exportPasswordDialog$delegate, false);
        if (json != null) {
            $pendingExport$delegate.setValue(json);
            $createDocument.launch("glassauth-backup-" + (System.currentTimeMillis() / 1000) + ".json");
        } else {
            $message$delegate.setValue(LocKt.m334S("s080"));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackupPage$lambda$35$0(MutableState $importPasswordDialog$delegate, MutableState $pendingImportText$delegate) {
        BackupPage$lambda$5($importPasswordDialog$delegate, false);
        $pendingImportText$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackupPage$lambda$36$0(Function1 $onImport, MutableState $pendingImportText$delegate, MutableState $importPasswordDialog$delegate, MutableState $message$delegate, String password) {
        Object result;
        String m334S;
        Intrinsics.checkNotNullParameter(password, "password");
        String text = BackupPage$lambda$22($pendingImportText$delegate);
        BackupPage$lambda$5($importPasswordDialog$delegate, false);
        $pendingImportText$delegate.setValue(null);
        if (text != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                result = Result.m6506constructorimpl(Backup.INSTANCE.importJson(text, password));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                result = Result.m6506constructorimpl(ResultKt.createFailure(th));
            }
            List list = (List) (Result.m6512isFailureimpl(result) ? null : result);
            if (list == null) {
                Throwable m6509exceptionOrNullimpl = Result.m6509exceptionOrNullimpl(result);
                if (m6509exceptionOrNullimpl == null || (m334S = m6509exceptionOrNullimpl.getMessage()) == null) {
                    m334S = LocKt.m334S("s084");
                }
                $message$delegate.setValue(m334S);
            } else {
                $onImport.invoke(list);
                String format = String.format(LocKt.m334S("s085"), Arrays.copyOf(new Object[]{Integer.valueOf(list.size())}, 1));
                Intrinsics.checkNotNullExpressionValue(format, "format(...)");
                $message$delegate.setValue(format);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackupPage$lambda$37$0(MutableState $plainConfirm$delegate) {
        BackupPage$lambda$20($plainConfirm$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:22:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x022f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit BackupPage$lambda$38(final com.db.glassauth.Palette r59, com.kyant.backdrop.Backdrop r60, final kotlinx.coroutines.CoroutineScope r61, final java.util.List r62, final android.content.Context r63, final androidx.activity.compose.ManagedActivityResultLauncher r64, final androidx.activity.compose.ManagedActivityResultLauncher r65, final androidx.activity.compose.ManagedActivityResultLauncher r66, final androidx.compose.runtime.MutableState r67, final androidx.compose.runtime.MutableState r68, final androidx.compose.runtime.MutableState r69, final androidx.compose.runtime.MutableState r70, androidx.compose.foundation.layout.ColumnScope r71, androidx.compose.runtime.Composer r72, int r73) {
        /*
            Method dump skipped, instructions count: 856
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.db.glassauth.BackupPageKt.BackupPage$lambda$38(com.db.glassauth.Palette, com.kyant.backdrop.Backdrop, kotlinx.coroutines.CoroutineScope, java.util.List, android.content.Context, androidx.activity.compose.ManagedActivityResultLauncher, androidx.activity.compose.ManagedActivityResultLauncher, androidx.activity.compose.ManagedActivityResultLauncher, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackupPage$lambda$38$0$0$0(MutableState $plainConfirm$delegate) {
        BackupPage$lambda$20($plainConfirm$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackupPage$lambda$38$0$1(Palette $p, RowScope LiquidButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(LiquidButton, "$this$LiquidButton");
        ComposerKt.sourceInformation($composer, "C328@12389L73:BackupPage.kt#uui60x");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-751412704, $changed, -1, "com.db.glassauth.BackupPage.<anonymous>.<anonymous>.<anonymous> (BackupPage.kt:328)");
            }
            BasicTextKt.m1676BasicTextRWo7tUw(LocKt.m334S("s030"), (Modifier) null, new TextStyle($p.m6312getBody0d7_KjU(), TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer, 0, PointerIconCompat.TYPE_ZOOM_IN);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackupPage$lambda$38$0$2$0(MutableState $plainConfirm$delegate, MutableState $plainFormat$delegate, CoroutineScope $scope, ManagedActivityResultLauncher $createTxt, ManagedActivityResultLauncher $createHtml, ManagedActivityResultLauncher $createJava, List $accounts, Context $context, MutableState $pendingPlain$delegate, MutableState $pendingName$delegate) {
        BackupPage$lambda$20($plainConfirm$delegate, false);
        BackupPage$startPlain($scope, $createTxt, $createHtml, $createJava, $accounts, $context, $pendingPlain$delegate, $pendingName$delegate, BackupPage$lambda$16($plainFormat$delegate));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackupPage$lambda$39$0$0(MutableState $message$delegate) {
        $message$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackupPage$lambda$39$1(Palette $p, String $text, Backdrop $backdrop, final MutableState $message$delegate, ColumnScope GlassDialogFrame, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(GlassDialogFrame, "$this$GlassDialogFrame");
        ComposerKt.sourceInformation($composer, "C346@13017L232,354@13262L30,355@13305L88,356@13406L30,358@13489L18,357@13449L314:BackupPage.kt#uui60x");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1649286015, $changed, -1, "com.db.glassauth.BackupPage.<anonymous>.<anonymous> (BackupPage.kt:346)");
            }
            BasicTextKt.m1676BasicTextRWo7tUw(LocKt.m334S("s086"), (Modifier) null, new TextStyle($p.m6317getTitle0d7_KjU(), TextUnitKt.getSp(18), FontWeight.INSTANCE.getSemiBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer, 0, PointerIconCompat.TYPE_ZOOM_IN);
            SpacerKt.Spacer(SizeKt.m1315height3ABfNKs(Modifier.INSTANCE, C0781Dp.m5779constructorimpl(10)), $composer, 6);
            BasicTextKt.m1676BasicTextRWo7tUw($text, (Modifier) null, new TextStyle($p.m6312getBody0d7_KjU(), TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(21), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646140, (DefaultConstructorMarker) null), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer, 0, PointerIconCompat.TYPE_ZOOM_IN);
            SpacerKt.Spacer(SizeKt.m1315height3ABfNKs(Modifier.INSTANCE, C0781Dp.m5779constructorimpl(16)), $composer, 6);
            long Color = ColorKt.Color(4278879487L);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart($composer, -120912621, "CC(remember):BackupPage.kt#9igjgp");
            Object rememberedValue = $composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                Object obj = new Function0() { // from class: com.db.glassauth.BackupPageKt$$ExternalSyntheticLambda26
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit BackupPage$lambda$39$1$0$0;
                        BackupPage$lambda$39$1$0$0 = BackupPageKt.BackupPage$lambda$39$1$0$0(MutableState.this);
                        return BackupPage$lambda$39$1$0$0;
                    }
                };
                $composer.updateRememberedValue(obj);
                rememberedValue = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            LiquidButtonKt.m6434LiquidButtonFg7CxbU((Function0) rememberedValue, $backdrop, fillMaxWidth$default, false, Color, 0L, 0.0f, 0.0f, ComposableSingletons$BackupPageKt.INSTANCE.m6274getLambda$851532458$GlassAuth_app_debug(), $composer, 100688262, 232);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackupPage$lambda$39$1$0$0(MutableState $message$delegate) {
        $message$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    public static final void PasswordDialog(final Backdrop backdrop, final boolean visible, final String title, final String hint, final boolean requireConfirm, final String confirmLabel, final Function0<Unit> onDismiss, final Function1<? super String, Unit> onConfirm, Composer $composer, final int $changed) {
        boolean z;
        final boolean z2;
        Composer $composer2;
        MutableState password$delegate;
        MutableState password$delegate2;
        Intrinsics.checkNotNullParameter(backdrop, "backdrop");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(hint, "hint");
        Intrinsics.checkNotNullParameter(confirmLabel, "confirmLabel");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
        Composer $composer3 = $composer.startRestartGroup(-1752769585);
        ComposerKt.sourceInformation($composer3, "C(PasswordDialog)N(backdrop,visible,title,hint,requireConfirm,confirmLabel,onDismiss,onConfirm)380@14050L7,381@14078L31,382@14129L31,383@14178L31,385@14264L114,385@14240L138,393@14431L1634,393@14384L1681:BackupPage.kt#uui60x");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer3.changed(backdrop) : $composer3.changedInstance(backdrop) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            z = visible;
            $dirty |= $composer3.changed(z) ? 32 : 16;
        } else {
            z = visible;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changed(title) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changed(hint) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            z2 = requireConfirm;
            $dirty |= $composer3.changed(z2) ? 16384 : 8192;
        } else {
            z2 = requireConfirm;
        }
        if ((196608 & $changed) == 0) {
            $dirty |= $composer3.changed(confirmLabel) ? 131072 : 65536;
        }
        if ((1572864 & $changed) == 0) {
            $dirty |= $composer3.changedInstance(onDismiss) ? 1048576 : 524288;
        }
        if ((12582912 & $changed) == 0) {
            $dirty |= $composer3.changedInstance(onConfirm) ? 8388608 : 4194304;
        }
        if ($composer3.shouldExecute((4793491 & $dirty) != 4793490, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1752769585, $dirty, -1, "com.db.glassauth.PasswordDialog (BackupPage.kt:379)");
            }
            ProvidableCompositionLocal<Palette> localPalette = UiKt.getLocalPalette();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = $composer3.consume(localPalette);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Palette p = (Palette) consume;
            ComposerKt.sourceInformationMarkerStart($composer3, -784382354, "CC(remember):BackupPage.kt#9igjgp");
            Object rememberedValue = $composer3.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                Object mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer3.updateRememberedValue(mutableStateOf$default);
                rememberedValue = mutableStateOf$default;
            }
            MutableState password$delegate3 = (MutableState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, -784380722, "CC(remember):BackupPage.kt#9igjgp");
            Object rememberedValue2 = $composer3.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                password$delegate = password$delegate3;
                Object mutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer3.updateRememberedValue(mutableStateOf$default2);
                rememberedValue2 = mutableStateOf$default2;
            } else {
                password$delegate = password$delegate3;
            }
            final MutableState confirm$delegate = (MutableState) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, -784379154, "CC(remember):BackupPage.kt#9igjgp");
            Object rememberedValue3 = $composer3.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                Object mutableStateOf$default3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer3.updateRememberedValue(mutableStateOf$default3);
                rememberedValue3 = mutableStateOf$default3;
            }
            final MutableState error$delegate = (MutableState) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Boolean valueOf = Boolean.valueOf(z);
            ComposerKt.sourceInformationMarkerStart($composer3, -784376319, "CC(remember):BackupPage.kt#9igjgp");
            boolean z3 = ($dirty & 112) == 32;
            Object rememberedValue4 = $composer3.rememberedValue();
            if (z3 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                password$delegate2 = password$delegate;
                Object obj = (Function2) new BackupPageKt$PasswordDialog$1$1(z, password$delegate2, confirm$delegate, error$delegate, null);
                $composer3.updateRememberedValue(obj);
                rememberedValue4 = obj;
            } else {
                password$delegate2 = password$delegate;
            }
            ComposerKt.sourceInformationMarkerEnd($composer3);
            EffectsKt.LaunchedEffect(valueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue4, $composer3, ($dirty >> 3) & 14);
            int $dirty2 = $dirty;
            final MutableState password$delegate4 = password$delegate2;
            UiKt.GlassDialogFrame(backdrop, visible, onDismiss, ComposableLambdaKt.rememberComposableLambda(-1294688168, true, new Function3() { // from class: com.db.glassauth.BackupPageKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    Unit PasswordDialog$lambda$10;
                    PasswordDialog$lambda$10 = BackupPageKt.PasswordDialog$lambda$10(title, p, hint, backdrop, z2, password$delegate4, confirm$delegate, error$delegate, onDismiss, onConfirm, confirmLabel, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    return PasswordDialog$lambda$10;
                }
            }, $composer3, 54), $composer3, ($dirty2 & 14) | 3072 | ($dirty2 & 112) | (($dirty2 >> 12) & 896));
            $composer2 = $composer3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2 = $composer3;
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.db.glassauth.BackupPageKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    Unit PasswordDialog$lambda$11;
                    PasswordDialog$lambda$11 = BackupPageKt.PasswordDialog$lambda$11(Backdrop.this, visible, title, hint, requireConfirm, confirmLabel, onDismiss, onConfirm, $changed, (Composer) obj2, ((Integer) obj3).intValue());
                    return PasswordDialog$lambda$11;
                }
            });
        }
    }

    private static final String PasswordDialog$lambda$1(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String PasswordDialog$lambda$4(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String PasswordDialog$lambda$7(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:41:0x045a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit PasswordDialog$lambda$10(java.lang.String r82, final com.db.glassauth.Palette r83, java.lang.String r84, com.kyant.backdrop.Backdrop r85, final boolean r86, final androidx.compose.runtime.MutableState r87, final androidx.compose.runtime.MutableState r88, final androidx.compose.runtime.MutableState r89, kotlin.jvm.functions.Function0 r90, final kotlin.jvm.functions.Function1 r91, final java.lang.String r92, androidx.compose.foundation.layout.ColumnScope r93, androidx.compose.runtime.Composer r94, int r95) {
        /*
            Method dump skipped, instructions count: 1126
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.db.glassauth.BackupPageKt.PasswordDialog$lambda$10(java.lang.String, com.db.glassauth.Palette, java.lang.String, com.kyant.backdrop.Backdrop, boolean, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, java.lang.String, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PasswordDialog$lambda$10$0$0(MutableState $password$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $password$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PasswordDialog$lambda$10$1$0(MutableState $confirm$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $confirm$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PasswordDialog$lambda$10$2$0(Palette $p, RowScope LiquidButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(LiquidButton, "$this$LiquidButton");
        ComposerKt.sourceInformation($composer, "C413@15386L73:BackupPage.kt#uui60x");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(833668935, $changed, -1, "com.db.glassauth.PasswordDialog.<anonymous>.<anonymous>.<anonymous> (BackupPage.kt:413)");
            }
            BasicTextKt.m1676BasicTextRWo7tUw(LocKt.m334S("s030"), (Modifier) null, new TextStyle($p.m6312getBody0d7_KjU(), TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer, 0, PointerIconCompat.TYPE_ZOOM_IN);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PasswordDialog$lambda$10$2$1$0(boolean $requireConfirm, Function1 $onConfirm, MutableState $password$delegate, MutableState $error$delegate, MutableState $confirm$delegate) {
        if (PasswordDialog$lambda$1($password$delegate).length() >= 6) {
            if (!$requireConfirm || Intrinsics.areEqual(PasswordDialog$lambda$1($password$delegate), PasswordDialog$lambda$4($confirm$delegate))) {
                $onConfirm.invoke(PasswordDialog$lambda$1($password$delegate));
            } else {
                $error$delegate.setValue(LocKt.m334S("s093"));
            }
        } else {
            $error$delegate.setValue(LocKt.m334S("s092"));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PasswordDialog$lambda$10$2$2(String $confirmLabel, RowScope LiquidButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(LiquidButton, "$this$LiquidButton");
        ComposerKt.sourceInformation($composer, "C427@15954L81:BackupPage.kt#uui60x");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1287008190, $changed, -1, "com.db.glassauth.PasswordDialog.<anonymous>.<anonymous>.<anonymous> (BackupPage.kt:427)");
            }
            BasicTextKt.m1676BasicTextRWo7tUw($confirmLabel, (Modifier) null, new TextStyle(Color.INSTANCE.m3099getWhite0d7_KjU(), TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer, 384, PointerIconCompat.TYPE_ZOOM_IN);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
