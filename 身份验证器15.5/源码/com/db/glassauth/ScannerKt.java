package com.db.glassauth;

import android.content.ComponentCallbacks2;
import android.content.Context;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.ImageAnalysis;
import androidx.camera.core.ImageProxy;
import androidx.camera.core.Preview;
import androidx.camera.lifecycle.ProcessCameraProvider;
import androidx.camera.view.PreviewView;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.BasicTextKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.geometry.Offset;
import androidx.compose.p000ui.graphics.Color;
import androidx.compose.p000ui.graphics.ColorKt;
import androidx.compose.p000ui.graphics.ColorProducer;
import androidx.compose.p000ui.graphics.Shape;
import androidx.compose.p000ui.graphics.drawscope.DrawScope;
import androidx.compose.p000ui.graphics.drawscope.DrawStyle;
import androidx.compose.p000ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.p000ui.platform.AndroidCompositionLocals_androidKt;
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
import androidx.compose.p000ui.viewinterop.AndroidView_androidKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.core.content.ContextCompat;
import androidx.core.view.PointerIconCompat;
import androidx.lifecycle.LifecycleOwner;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.MultiFormatReader;
import com.kyant.backdrop.Backdrop;
import com.kyant.backdrop.BackdropEffectScope;
import com.kyant.backdrop.effects.ColorFilterKt;
import com.kyant.backdrop.effects.LensKt;
import com.kyant.backdrop.highlight.Highlight;
import com.kyant.backdrop.shadow.InnerShadow;
import com.kyant.backdrop.shadow.Shadow;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: Scanner.kt */
@Metadata(m338d1 = {"\u0000N\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aQ\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\tH\u0001b\u0002\b\fb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f¢\u0006\u0002\u0010\u000b\u001a;\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\tH\u0003b\u0002\b\fb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f¢\u0006\u0002\u0010\u0014\u001a,\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\tH\u0002\u001a\f\u0010\u001c\u001a\u00020\u0012*\u00020\u0012H\u0002\"\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d²\u0006\n\u0010\u001e\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010\u001f\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\f\u0010 \u001a\u0004\u0018\u00010\nX\u008a\u008e\u0002²\u0006\n\u0010!\u001a\u00020\u0005X\u008a\u008e\u0002"}, m339d2 = {"CameraScannerDialog", "", "backdrop", "Lcom/kyant/backdrop/Backdrop;", "visible", "", "onDismiss", "Lkotlin/Function0;", "onResult", "Lkotlin/Function1;", "", "(Lcom/kyant/backdrop/Backdrop;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "CameraPreview", "modifier", "Landroidx/compose/ui/Modifier;", "onDecoded", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "lastAnalyzeAt", "", "analyzeFrame", "image", "Landroidx/camera/core/ImageProxy;", "reader", "Lcom/google/zxing/MultiFormatReader;", "tapNoop", "GlassAuth:app_debug", "granted", "asked", "lastResult", "reported"}, m340k = 2, m341mv = {2, 4, 0}, m343xi = 48)
/* loaded from: classes3.dex */
public final class ScannerKt {
    private static long lastAnalyzeAt;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CameraPreview$lambda$8(Modifier modifier, Function1 function1, int i, Composer composer, int i2) {
        CameraPreview(modifier, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CameraScannerDialog$lambda$0(Backdrop backdrop, boolean z, Function0 function0, Function1 function1, int i, Composer composer, int i2) {
        CameraScannerDialog(backdrop, z, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CameraScannerDialog$lambda$13(Backdrop backdrop, boolean z, Function0 function0, Function1 function1, int i, Composer composer, int i2) {
        CameraScannerDialog(backdrop, z, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void CameraScannerDialog(final Backdrop backdrop, final boolean visible, final Function0<Unit> onDismiss, final Function1<? super String, Unit> onResult, Composer $composer, final int $changed) {
        Composer $composer2;
        MutableState asked$delegate;
        Intrinsics.checkNotNullParameter(backdrop, "backdrop");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        Composer $composer3 = $composer.startRestartGroup(1444705375);
        ComposerKt.sourceInformation($composer3, "C(CameraScannerDialog)N(backdrop,visible,onDismiss,onResult)81@3398L7,82@3431L7,84@3459L186,90@3663L34,91@3720L42,95@3886L55,93@3793L148,100@3971L83,100@3947L107,104@4127L4889,104@4060L4956:Scanner.kt#uui60x");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer3.changed(backdrop) : $composer3.changedInstance(backdrop) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(visible) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(onDismiss) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(onResult) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (!$composer3.shouldExecute(($dirty2 & 1171) != 1170, $dirty2 & 1)) {
            $composer2 = $composer3;
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1444705375, $dirty2, -1, "com.db.glassauth.CameraScannerDialog (Scanner.kt:79)");
            }
            if (visible) {
                ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = $composer3.consume(localContext);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                Context context = (Context) consume;
                ProvidableCompositionLocal<Palette> localPalette = UiKt.getLocalPalette();
                ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume2 = $composer3.consume(localPalette);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                final Palette p = (Palette) consume2;
                ComposerKt.sourceInformationMarkerStart($composer3, 1087436953, "CC(remember):Scanner.kt#9igjgp");
                Object rememberedValue = $composer3.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    Object mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(ContextCompat.checkSelfPermission(context, "android.permission.CAMERA") == 0), null, 2, null);
                    $composer3.updateRememberedValue(mutableStateOf$default);
                    rememberedValue = mutableStateOf$default;
                }
                final MutableState granted$delegate = (MutableState) rememberedValue;
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerStart($composer3, 1087443329, "CC(remember):Scanner.kt#9igjgp");
                Object rememberedValue2 = $composer3.rememberedValue();
                if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    Object mutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    $composer3.updateRememberedValue(mutableStateOf$default2);
                    rememberedValue2 = mutableStateOf$default2;
                }
                final MutableState asked$delegate2 = (MutableState) rememberedValue2;
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerStart($composer3, 1087445161, "CC(remember):Scanner.kt#9igjgp");
                Object rememberedValue3 = $composer3.rememberedValue();
                if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    Object mutableStateOf$default3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    $composer3.updateRememberedValue(mutableStateOf$default3);
                    rememberedValue3 = mutableStateOf$default3;
                }
                final MutableState lastResult$delegate = (MutableState) rememberedValue3;
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ActivityResultContracts.RequestPermission requestPermission = new ActivityResultContracts.RequestPermission();
                ComposerKt.sourceInformationMarkerStart($composer3, 1087450486, "CC(remember):Scanner.kt#9igjgp");
                Object rememberedValue4 = $composer3.rememberedValue();
                if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    Object obj = new Function1() { // from class: com.db.glassauth.ScannerKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            Unit CameraScannerDialog$lambda$10$0;
                            CameraScannerDialog$lambda$10$0 = ScannerKt.CameraScannerDialog$lambda$10$0(MutableState.this, asked$delegate2, ((Boolean) obj2).booleanValue());
                            return CameraScannerDialog$lambda$10$0;
                        }
                    };
                    $composer3.updateRememberedValue(obj);
                    rememberedValue4 = obj;
                }
                ComposerKt.sourceInformationMarkerEnd($composer3);
                final ManagedActivityResultLauncher permissionLauncher = ActivityResultRegistryKt.rememberLauncherForActivityResult(requestPermission, (Function1) rememberedValue4, $composer3, 48);
                Boolean valueOf = Boolean.valueOf(visible);
                ComposerKt.sourceInformationMarkerStart($composer3, 1087453234, "CC(remember):Scanner.kt#9igjgp");
                boolean changedInstance = $composer3.changedInstance(permissionLauncher);
                Object rememberedValue5 = $composer3.rememberedValue();
                if (changedInstance || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    asked$delegate = asked$delegate2;
                    Object obj2 = (Function2) new ScannerKt$CameraScannerDialog$2$1(permissionLauncher, granted$delegate, null);
                    $composer3.updateRememberedValue(obj2);
                    rememberedValue5 = obj2;
                } else {
                    asked$delegate = asked$delegate2;
                }
                ComposerKt.sourceInformationMarkerEnd($composer3);
                EffectsKt.LaunchedEffect(valueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue5, $composer3, ($dirty2 >> 3) & 14);
                final MutableState asked$delegate3 = asked$delegate;
                BoxWithConstraintsKt.BoxWithConstraints(BackgroundKt.m702backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Color.INSTANCE.m3088getBlack0d7_KjU(), null, 2, null), null, false, ComposableLambdaKt.rememberComposableLambda(1018970313, true, new Function3() { // from class: com.db.glassauth.ScannerKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj3, Object obj4, Object obj5) {
                        Unit CameraScannerDialog$lambda$12;
                        CameraScannerDialog$lambda$12 = ScannerKt.CameraScannerDialog$lambda$12(Function1.this, backdrop, granted$delegate, lastResult$delegate, p, permissionLauncher, onDismiss, asked$delegate3, (BoxWithConstraintsScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                        return CameraScannerDialog$lambda$12;
                    }
                }, $composer3, 54), $composer3, 3078, 6);
                $composer2 = $composer3;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope endRestartGroup = $composer3.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.db.glassauth.ScannerKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj3, Object obj4) {
                            Unit CameraScannerDialog$lambda$0;
                            CameraScannerDialog$lambda$0 = ScannerKt.CameraScannerDialog$lambda$0(Backdrop.this, visible, onDismiss, onResult, $changed, (Composer) obj3, ((Integer) obj4).intValue());
                            return CameraScannerDialog$lambda$0;
                        }
                    });
                    return;
                }
                return;
            }
        }
        ScopeUpdateScope endRestartGroup2 = $composer2.endRestartGroup();
        if (endRestartGroup2 != null) {
            endRestartGroup2.updateScope(new Function2() { // from class: com.db.glassauth.ScannerKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    Unit CameraScannerDialog$lambda$13;
                    CameraScannerDialog$lambda$13 = ScannerKt.CameraScannerDialog$lambda$13(Backdrop.this, visible, onDismiss, onResult, $changed, (Composer) obj3, ((Integer) obj4).intValue());
                    return CameraScannerDialog$lambda$13;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean CameraScannerDialog$lambda$2(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void CameraScannerDialog$lambda$3(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean CameraScannerDialog$lambda$5(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void CameraScannerDialog$lambda$6(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String CameraScannerDialog$lambda$8(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CameraScannerDialog$lambda$10$0(MutableState $granted$delegate, MutableState $asked$delegate, boolean ok) {
        CameraScannerDialog$lambda$3($granted$delegate, ok);
        CameraScannerDialog$lambda$6($asked$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0a15, code lost:
    
        if (r5 != androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L131;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0af0  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0a50  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x08b9  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0872  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0476 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x04f1  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x06df  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x070b  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0737  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0763  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x078f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x07bc  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0860  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x086c  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x08a3  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x090e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit CameraScannerDialog$lambda$12(final kotlin.jvm.functions.Function1 r129, com.kyant.backdrop.Backdrop r130, androidx.compose.runtime.MutableState r131, final androidx.compose.runtime.MutableState r132, final com.db.glassauth.Palette r133, final androidx.activity.compose.ManagedActivityResultLauncher r134, kotlin.jvm.functions.Function0 r135, androidx.compose.runtime.MutableState r136, androidx.compose.foundation.layout.BoxWithConstraintsScope r137, androidx.compose.runtime.Composer r138, int r139) {
        /*
            Method dump skipped, instructions count: 2814
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.db.glassauth.ScannerKt.CameraScannerDialog$lambda$12(kotlin.jvm.functions.Function1, com.kyant.backdrop.Backdrop, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, com.db.glassauth.Palette, androidx.activity.compose.ManagedActivityResultLauncher, kotlin.jvm.functions.Function0, androidx.compose.runtime.MutableState, androidx.compose.foundation.layout.BoxWithConstraintsScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CameraScannerDialog$lambda$12$0$0(Function1 $onResult, MutableState $lastResult$delegate, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (CameraScannerDialog$lambda$8($lastResult$delegate) == null) {
            $lastResult$delegate.setValue(text);
            $onResult.invoke(text);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CameraScannerDialog$lambda$12$1$0$0$0$0(DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float arm = Canvas.mo864toPx0680j_4(C0781Dp.m5779constructorimpl(30));
        float stroke = Canvas.mo864toPx0680j_4(C0781Dp.m5779constructorimpl(3));
        float inset = stroke / 2.0f;
        float w = Float.intBitsToFloat((int) (Canvas.mo3642getSizeNHjbRc() >> 32));
        float h = Float.intBitsToFloat((int) (4294967295L & Canvas.mo3642getSizeNHjbRc()));
        CameraScannerDialog$lambda$12$1$0$0$0$0$corner(Canvas, arm, stroke, inset, inset, 1.0f, 1.0f);
        CameraScannerDialog$lambda$12$1$0$0$0$0$corner(Canvas, arm, stroke, w - inset, inset, -1.0f, 1.0f);
        CameraScannerDialog$lambda$12$1$0$0$0$0$corner(Canvas, arm, stroke, inset, h - inset, 1.0f, -1.0f);
        CameraScannerDialog$lambda$12$1$0$0$0$0$corner(Canvas, arm, stroke, w - inset, h - inset, -1.0f, -1.0f);
        return Unit.INSTANCE;
    }

    private static final void CameraScannerDialog$lambda$12$1$0$0$0$0$corner(DrawScope $this_Canvas, float arm, float stroke, float x, float y, float dx, float dy) {
        DrawScope.m3628drawLineNGM6Ib0$default($this_Canvas, Color.INSTANCE.m3099getWhite0d7_KjU(), Offset.m2810constructorimpl((Float.floatToRawIntBits(x) << 32) | (Float.floatToRawIntBits(y) & 4294967295L)), Offset.m2810constructorimpl((Float.floatToRawIntBits(x + (dx * arm)) << 32) | (Float.floatToRawIntBits(y) & 4294967295L)), stroke, 0, null, 0.0f, null, 0, 496, null);
        DrawScope.m3628drawLineNGM6Ib0$default($this_Canvas, Color.INSTANCE.m3099getWhite0d7_KjU(), Offset.m2810constructorimpl((Float.floatToRawIntBits(x) << 32) | (Float.floatToRawIntBits(y) & 4294967295L)), Offset.m2810constructorimpl((Float.floatToRawIntBits(x) << 32) | (Float.floatToRawIntBits(y + (dy * arm)) & 4294967295L)), stroke, 0, null, 0.0f, null, 0, 496, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Shape CameraScannerDialog$lambda$12$2$0() {
        return RoundedCornerShapeKt.m1641RoundedCornerShape0680j_4(C0781Dp.m5779constructorimpl(26));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CameraScannerDialog$lambda$12$3$0(BackdropEffectScope drawBackdrop) {
        Intrinsics.checkNotNullParameter(drawBackdrop, "$this$drawBackdrop");
        ColorFilterKt.vibrancy(drawBackdrop);
        LensKt.lens$default(drawBackdrop, drawBackdrop.mo864toPx0680j_4(C0781Dp.m5779constructorimpl(10.0f)), drawBackdrop.mo864toPx0680j_4(C0781Dp.m5779constructorimpl(18.0f)), false, false, 12, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Highlight CameraScannerDialog$lambda$12$4$0() {
        return Highlight.INSTANCE.getDefault();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Shadow CameraScannerDialog$lambda$12$5$0() {
        return new Shadow(C0781Dp.m5779constructorimpl(22), 0L, 0L, 0.0f, 0, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InnerShadow CameraScannerDialog$lambda$12$6$0() {
        return new InnerShadow(C0781Dp.m5779constructorimpl(12.0f), 0L, 0L, 0.0f, 0, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CameraScannerDialog$lambda$12$7$0(DrawScope drawBackdrop) {
        Intrinsics.checkNotNullParameter(drawBackdrop, "$this$drawBackdrop");
        DrawScope.m3636drawRectnJ9OG0$default(drawBackdrop, ColorKt.Color(872415231), 0L, 0L, 0.0f, null, null, 0, 126, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CameraScannerDialog$lambda$12$8$0$0(ManagedActivityResultLauncher $permissionLauncher) {
        $permissionLauncher.launch("android.permission.CAMERA");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CameraScannerDialog$lambda$12$8$1(Palette $p, RowScope LiquidButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(LiquidButton, "$this$LiquidButton");
        ComposerKt.sourceInformation($composer, "C224@8913L73:Scanner.kt#uui60x");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1714582447, $changed, -1, "com.db.glassauth.CameraScannerDialog.<anonymous>.<anonymous>.<anonymous> (Scanner.kt:224)");
            }
            BasicTextKt.m1676BasicTextRWo7tUw(LocKt.m334S("s112"), (Modifier) null, new TextStyle($p.m6312getBody0d7_KjU(), TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (androidx.compose.p000ui.graphics.Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer, 0, PointerIconCompat.TYPE_ZOOM_IN);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final void CameraPreview(Modifier modifier, Function1<? super String, Unit> function1, Composer $composer, final int $changed) {
        Composer $composer2;
        int i;
        LifecycleOwner lifecycleOwner;
        final PreviewView previewView;
        final Modifier modifier2 = modifier;
        final Function1<? super String, Unit> function12 = function1;
        Composer $composer3 = $composer.startRestartGroup(-1182106666);
        ComposerKt.sourceInformation($composer3, "C(CameraPreview)N(modifier,onDecoded)235@9150L7,237@9247L196,243@9463L48,244@9529L340,255@9890L34,257@9963L1516,257@9930L1549,296@11507L15,296@11485L59:Scanner.kt#uui60x");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(modifier2) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function12) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (!$composer3.shouldExecute(($dirty2 & 19) != 18, $dirty2 & 1)) {
            $composer2 = $composer3;
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1182106666, $dirty2, -1, "com.db.glassauth.CameraPreview (Scanner.kt:234)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Context context = (Context) consume;
            ComponentCallbacks2 findActivity = MainActivityKt.findActivity(context);
            final LifecycleOwner lifecycleOwner2 = findActivity instanceof LifecycleOwner ? (LifecycleOwner) findActivity : null;
            ComposerKt.sourceInformationMarkerStart($composer3, -2133133062, "CC(remember):Scanner.kt#9igjgp");
            Object rememberedValue = $composer3.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                PreviewView previewView2 = new PreviewView(context);
                i = 2;
                previewView2.setScaleType(PreviewView.ScaleType.FILL_CENTER);
                previewView2.setImplementationMode(PreviewView.ImplementationMode.COMPATIBLE);
                $composer3.updateRememberedValue(previewView2);
                rememberedValue = previewView2;
            } else {
                i = 2;
            }
            final PreviewView previewView3 = (PreviewView) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, -2133126298, "CC(remember):Scanner.kt#9igjgp");
            Object rememberedValue2 = $composer3.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                Object newSingleThreadExecutor = Executors.newSingleThreadExecutor();
                $composer3.updateRememberedValue(newSingleThreadExecutor);
                rememberedValue2 = newSingleThreadExecutor;
            }
            final ExecutorService executor = (ExecutorService) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, -2133123894, "CC(remember):Scanner.kt#9igjgp");
            Object rememberedValue3 = $composer3.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                MultiFormatReader multiFormatReader = new MultiFormatReader();
                Pair[] pairArr = new Pair[3];
                pairArr[0] = TuplesKt.m346to(DecodeHintType.POSSIBLE_FORMATS, CollectionsKt.listOf(BarcodeFormat.QR_CODE));
                pairArr[1] = TuplesKt.m346to(DecodeHintType.TRY_HARDER, true);
                pairArr[i] = TuplesKt.m346to(DecodeHintType.CHARACTER_SET, "UTF-8");
                multiFormatReader.setHints(MapsKt.mapOf(pairArr));
                $composer3.updateRememberedValue(multiFormatReader);
                rememberedValue3 = multiFormatReader;
            }
            final MultiFormatReader reader = (MultiFormatReader) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, -2133112648, "CC(remember):Scanner.kt#9igjgp");
            Object rememberedValue4 = $composer3.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                Object mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, i, null);
                $composer3.updateRememberedValue(mutableStateOf$default);
                rememberedValue4 = mutableStateOf$default;
            }
            final MutableState reported$delegate = (MutableState) rememberedValue4;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, -2133108830, "CC(remember):Scanner.kt#9igjgp");
            boolean changedInstance = $composer3.changedInstance(lifecycleOwner2) | $composer3.changedInstance(context) | $composer3.changedInstance(previewView3) | $composer3.changedInstance(executor) | $composer3.changedInstance(reader) | (($dirty2 & 112) == 32);
            Object rememberedValue5 = $composer3.rememberedValue();
            if (changedInstance || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                function12 = function1;
                rememberedValue5 = new Function1() { // from class: com.db.glassauth.ScannerKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        DisposableEffectResult CameraPreview$lambda$6$0;
                        CameraPreview$lambda$6$0 = ScannerKt.CameraPreview$lambda$6$0(LifecycleOwner.this, context, executor, previewView3, reader, function12, reported$delegate, (DisposableEffectScope) obj);
                        return CameraPreview$lambda$6$0;
                    }
                };
                lifecycleOwner = lifecycleOwner2;
                previewView = previewView3;
                $composer3.updateRememberedValue(rememberedValue5);
            } else {
                function12 = function1;
                lifecycleOwner = lifecycleOwner2;
                previewView = previewView3;
            }
            ComposerKt.sourceInformationMarkerEnd($composer3);
            EffectsKt.DisposableEffect(lifecycleOwner, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) rememberedValue5, $composer3, 0);
            ComposerKt.sourceInformationMarkerStart($composer3, -2133060923, "CC(remember):Scanner.kt#9igjgp");
            boolean changedInstance2 = $composer3.changedInstance(previewView);
            Object rememberedValue6 = $composer3.rememberedValue();
            if (changedInstance2 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                Object obj = new Function1() { // from class: com.db.glassauth.ScannerKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        PreviewView CameraPreview$lambda$7$0;
                        CameraPreview$lambda$7$0 = ScannerKt.CameraPreview$lambda$7$0(PreviewView.this, (Context) obj2);
                        return CameraPreview$lambda$7$0;
                    }
                };
                $composer3.updateRememberedValue(obj);
                rememberedValue6 = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer3);
            modifier2 = modifier;
            $composer2 = $composer3;
            AndroidView_androidKt.AndroidView((Function1) rememberedValue6, modifier2, null, $composer2, ($dirty2 << 3) & 112, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.db.glassauth.ScannerKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    Unit CameraPreview$lambda$8;
                    CameraPreview$lambda$8 = ScannerKt.CameraPreview$lambda$8(Modifier.this, function12, $changed, (Composer) obj2, ((Integer) obj3).intValue());
                    return CameraPreview$lambda$8;
                }
            });
        }
    }

    private static final boolean CameraPreview$lambda$4(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void CameraPreview$lambda$5(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult CameraPreview$lambda$6$0(final LifecycleOwner $lifecycleOwner, Context $context, final ExecutorService $executor, final PreviewView $previewView, final MultiFormatReader $reader, final Function1 $onDecoded, final MutableState $reported$delegate, final DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final Ref.ObjectRef provider = new Ref.ObjectRef();
        if ($lifecycleOwner != null) {
            final ListenableFuture future = ProcessCameraProvider.getInstance($context);
            Intrinsics.checkNotNullExpressionValue(future, "getInstance(...)");
            future.addListener(new Runnable() { // from class: com.db.glassauth.ScannerKt$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    ScannerKt.CameraPreview$lambda$6$0$0(DisposableEffectScope.this, future, provider, $executor, $lifecycleOwner, $previewView, $reader, $onDecoded, $reported$delegate);
                }
            }, ContextCompat.getMainExecutor($context));
        }
        return new DisposableEffectResult() { // from class: com.db.glassauth.ScannerKt$CameraPreview$lambda$6$0$$inlined$onDispose$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                Unit unit;
                DisposableEffectScope disposableEffectScope = DisposableEffectScope.this;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    ProcessCameraProvider processCameraProvider = (ProcessCameraProvider) provider.element;
                    if (processCameraProvider != null) {
                        processCameraProvider.unbindAll();
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    Result.m6506constructorimpl(unit);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m6506constructorimpl(ResultKt.createFailure(th));
                }
                DisposableEffectScope disposableEffectScope2 = DisposableEffectScope.this;
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    $executor.shutdown();
                    Result.m6506constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.INSTANCE;
                    Result.m6506constructorimpl(ResultKt.createFailure(th2));
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, androidx.camera.lifecycle.ProcessCameraProvider] */
    public static final void CameraPreview$lambda$6$0$0(DisposableEffectScope $this_DisposableEffect, ListenableFuture $future, Ref.ObjectRef $provider, ExecutorService $executor, LifecycleOwner $lifecycleOwner, PreviewView $previewView, final MultiFormatReader $reader, final Function1 $onDecoded, final MutableState $reported$delegate) {
        try {
            Result.Companion companion = Result.INSTANCE;
            ?? r2 = (ProcessCameraProvider) $future.get();
            $provider.element = r2;
            Preview build = new Preview.Builder().build();
            build.setSurfaceProvider($previewView.getSurfaceProvider());
            Intrinsics.checkNotNullExpressionValue(build, "also(...)");
            ImageAnalysis build2 = new ImageAnalysis.Builder().setBackpressureStrategy(0).build();
            Intrinsics.checkNotNullExpressionValue(build2, "build(...)");
            try {
                build2.setAnalyzer($executor, new ImageAnalysis.Analyzer() { // from class: com.db.glassauth.ScannerKt$$ExternalSyntheticLambda7
                    @Override // androidx.camera.core.ImageAnalysis.Analyzer
                    public final void analyze(ImageProxy imageProxy) {
                        ScannerKt.CameraPreview$lambda$6$0$0$0$1(MultiFormatReader.this, $onDecoded, $reported$delegate, imageProxy);
                    }
                });
                r2.unbindAll();
                Result.m6506constructorimpl(r2.bindToLifecycle($lifecycleOwner, CameraSelector.DEFAULT_BACK_CAMERA, build, build2));
            } catch (Throwable th) {
                th = th;
                Result.Companion companion2 = Result.INSTANCE;
                Result.m6506constructorimpl(ResultKt.createFailure(th));
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CameraPreview$lambda$6$0$0$0$1(MultiFormatReader $reader, final Function1 $onDecoded, final MutableState $reported$delegate, ImageProxy image) {
        Intrinsics.checkNotNullParameter(image, "image");
        analyzeFrame(image, $reader, new Function1() { // from class: com.db.glassauth.ScannerKt$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit CameraPreview$lambda$6$0$0$0$1$0;
                CameraPreview$lambda$6$0$0$0$1$0 = ScannerKt.CameraPreview$lambda$6$0$0$0$1$0(Function1.this, $reported$delegate, (String) obj);
                return CameraPreview$lambda$6$0$0$0$1$0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CameraPreview$lambda$6$0$0$0$1$0(Function1 $onDecoded, MutableState $reported$delegate, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (!CameraPreview$lambda$4($reported$delegate)) {
            CameraPreview$lambda$5($reported$delegate, true);
            $onDecoded.invoke(text);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PreviewView CameraPreview$lambda$7$0(PreviewView $previewView, Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return $previewView;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00eb A[Catch: all -> 0x0106, TRY_LEAVE, TryCatch #3 {all -> 0x0106, blocks: (B:29:0x00e0, B:32:0x00e7, B:35:0x00eb, B:51:0x00d6), top: B:50:0x00d6 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00fa A[Catch: all -> 0x0104, TRY_LEAVE, TryCatch #2 {all -> 0x0104, blocks: (B:37:0x00f6, B:46:0x00fa), top: B:33:0x00e9 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void analyzeFrame(androidx.camera.core.ImageProxy r19, com.google.zxing.MultiFormatReader r20, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r21) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.db.glassauth.ScannerKt.analyzeFrame(androidx.camera.core.ImageProxy, com.google.zxing.MultiFormatReader, kotlin.jvm.functions.Function1):void");
    }

    private static final Modifier tapNoop(Modifier $this$tapNoop) {
        return SuspendingPointerInputFilterKt.pointerInput($this$tapNoop, Unit.INSTANCE, ScannerKt$tapNoop$1.INSTANCE);
    }
}
