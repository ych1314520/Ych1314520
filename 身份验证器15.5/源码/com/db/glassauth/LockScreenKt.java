package com.db.glassauth;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.BasicTextKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.graphics.Color;
import androidx.compose.p000ui.graphics.ColorProducer;
import androidx.compose.p000ui.graphics.Shape;
import androidx.compose.p000ui.graphics.drawscope.DrawScope;
import androidx.compose.p000ui.graphics.drawscope.DrawStyle;
import androidx.compose.p000ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.p000ui.input.pointer.PointerInputEventHandler;
import androidx.compose.p000ui.input.pointer.PointerInputScope;
import androidx.compose.p000ui.input.pointer.SuspendingPointerInputFilterKt;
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
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.core.view.PointerIconCompat;
import com.kyant.backdrop.Backdrop;
import com.kyant.backdrop.BackdropEffectScope;
import com.kyant.backdrop.effects.BlurKt;
import com.kyant.backdrop.effects.ColorFilterKt;
import com.kyant.backdrop.effects.LensKt;
import com.kyant.backdrop.highlight.Highlight;
import com.kyant.backdrop.shadow.Shadow;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LockScreen.kt */
@Metadata(m338d1 = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0001H\u0002\u001ac\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bH\u0001b\u0002\b\u000fb\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012¢\u0006\u0002\u0010\u000e¨\u0006\u0013"}, m339d2 = {"blockInput", "Landroidx/compose/ui/Modifier;", "LockGate", "", "backdrop", "Lcom/kyant/backdrop/Backdrop;", "error", "", "authAvailable", "", "onVerify", "Lkotlin/Function0;", "onSkip", "onQuit", "(Lcom/kyant/backdrop/Backdrop;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "GlassAuth:app_debug"}, m340k = 2, m341mv = {2, 4, 0}, m343xi = 48)
/* loaded from: classes3.dex */
public final class LockScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LockGate$lambda$1(Backdrop backdrop, String str, boolean z, Function0 function0, Function0 function02, Function0 function03, int i, Composer composer, int i2) {
        LockGate(backdrop, str, z, function0, function02, function03, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    private static final Modifier blockInput(Modifier $this$blockInput) {
        return SuspendingPointerInputFilterKt.pointerInput($this$blockInput, Unit.INSTANCE, new PointerInputEventHandler() { // from class: com.db.glassauth.LockScreenKt$blockInput$1

            /* compiled from: LockScreen.kt */
            @Metadata(m338d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m339d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, m340k = 3, m341mv = {2, 4, 0}, m343xi = 1328)
            @DebugMetadata(m349c = "com.db.glassauth.LockScreenKt$blockInput$1$1", m350f = "LockScreen.kt", m351i = {0}, m352l = {49}, m353m = "invokeSuspend", m354n = {"$this$awaitPointerEventScope"}, m355nl = {50}, m356s = {"L$0"}, m357v = 2)
            /* renamed from: com.db.glassauth.LockScreenKt$blockInput$1$1 */
            static final class C10021 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
                private /* synthetic */ Object L$0;
                int label;

                C10021(Continuation<? super C10021> continuation) {
                    super(2, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C10021 c10021 = new C10021(continuation);
                    c10021.L$0 = obj;
                    return c10021;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
                    return ((C10021) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                /* JADX WARN: Removed duplicated region for block: B:10:0x004c A[LOOP:0: B:8:0x0046->B:10:0x004c, LOOP_END] */
                /* JADX WARN: Removed duplicated region for block: B:15:0x0032 A[RETURN] */
                /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0033 -> B:7:0x0039). Please report as a decompilation issue!!! */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                    /*
                        r11 = this;
                        java.lang.Object r0 = r11.L$0
                        androidx.compose.ui.input.pointer.AwaitPointerEventScope r0 = (androidx.compose.p000ui.input.pointer.AwaitPointerEventScope) r0
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r11.label
                        switch(r2) {
                            case 0: goto L1d;
                            case 1: goto L15;
                            default: goto Ld;
                        }
                    Ld:
                        java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                        java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                        r1.<init>(r2)
                        throw r1
                    L15:
                        kotlin.ResultKt.throwOnFailure(r12)
                        r3 = r11
                        r2 = r1
                        r1 = r0
                        r0 = r12
                        goto L39
                    L1d:
                        kotlin.ResultKt.throwOnFailure(r12)
                        r2 = r11
                    L21:
                        androidx.compose.ui.input.pointer.PointerEventPass r3 = androidx.compose.p000ui.input.pointer.PointerEventPass.Initial
                        r4 = r2
                        kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                        r2.L$0 = r0
                        r5 = 1
                        r2.label = r5
                        java.lang.Object r3 = r0.awaitPointerEvent(r3, r4)
                        if (r3 != r1) goto L33
                        return r1
                    L33:
                        r10 = r0
                        r0 = r12
                        r12 = r3
                        r3 = r2
                        r2 = r1
                        r1 = r10
                    L39:
                        androidx.compose.ui.input.pointer.PointerEvent r12 = (androidx.compose.p000ui.input.pointer.PointerEvent) r12
                        java.util.List r4 = r12.getChanges()
                        java.lang.Iterable r4 = (java.lang.Iterable) r4
                        r5 = 0
                        java.util.Iterator r6 = r4.iterator()
                    L46:
                        boolean r7 = r6.hasNext()
                        if (r7 == 0) goto L58
                        java.lang.Object r7 = r6.next()
                        r8 = r7
                        androidx.compose.ui.input.pointer.PointerInputChange r8 = (androidx.compose.p000ui.input.pointer.PointerInputChange) r8
                        r9 = 0
                        r8.consume()
                        goto L46
                    L58:
                        r12 = r0
                        r0 = r1
                        r1 = r2
                        r2 = r3
                        goto L21
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.db.glassauth.LockScreenKt$blockInput$1.C10021.invokeSuspend(java.lang.Object):java.lang.Object");
                }
            }

            @Override // androidx.compose.p000ui.input.pointer.PointerInputEventHandler
            public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                Object awaitPointerEventScope = $this$invoke.awaitPointerEventScope(new C10021(null), continuation);
                return awaitPointerEventScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? awaitPointerEventScope : Unit.INSTANCE;
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:0x0313, code lost:
    
        if (r13 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x042b, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r7.rememberedValue(), java.lang.Integer.valueOf(r15)) == false) goto L107;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LockGate(final com.kyant.backdrop.Backdrop r93, final java.lang.String r94, final boolean r95, final kotlin.jvm.functions.Function0<kotlin.Unit> r96, final kotlin.jvm.functions.Function0<kotlin.Unit> r97, final kotlin.jvm.functions.Function0<kotlin.Unit> r98, androidx.compose.runtime.Composer r99, final int r100) {
        /*
            Method dump skipped, instructions count: 2040
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.db.glassauth.LockScreenKt.LockGate(com.kyant.backdrop.Backdrop, java.lang.String, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Shape LockGate$lambda$0$0$0() {
        return RoundedCornerShapeKt.m1641RoundedCornerShape0680j_4(C0781Dp.m5779constructorimpl(30));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LockGate$lambda$0$1$0(BackdropEffectScope drawBackdrop) {
        Intrinsics.checkNotNullParameter(drawBackdrop, "$this$drawBackdrop");
        ColorFilterKt.vibrancy(drawBackdrop);
        BlurKt.m6454blur3YTHUZs$default(drawBackdrop, drawBackdrop.mo864toPx0680j_4(C0781Dp.m5779constructorimpl(18.0f)), 0, 2, null);
        LensKt.lens$default(drawBackdrop, drawBackdrop.mo864toPx0680j_4(C0781Dp.m5779constructorimpl(16.0f)), drawBackdrop.mo864toPx0680j_4(C0781Dp.m5779constructorimpl(26.0f)), false, false, 12, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Highlight LockGate$lambda$0$2$0() {
        return Highlight.INSTANCE.getDefault();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Shadow LockGate$lambda$0$3$0() {
        return new Shadow(C0781Dp.m5779constructorimpl(30), 0L, 0L, 0.0f, 0, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LockGate$lambda$0$4$0(Palette $p, DrawScope drawBackdrop) {
        Intrinsics.checkNotNullParameter(drawBackdrop, "$this$drawBackdrop");
        DrawScope.m3636drawRectnJ9OG0$default(drawBackdrop, $p.isLight() ? Color.m3060copywmQWz5c(r2, (r12 & 1) != 0 ? Color.m3064getAlphaimpl(r2) : 0.42f, (r12 & 2) != 0 ? Color.m3068getRedimpl(r2) : 0.0f, (r12 & 4) != 0 ? Color.m3067getGreenimpl(r2) : 0.0f, (r12 & 8) != 0 ? Color.m3065getBlueimpl(Color.INSTANCE.m3099getWhite0d7_KjU()) : 0.0f) : Color.m3060copywmQWz5c(r2, (r12 & 1) != 0 ? Color.m3064getAlphaimpl(r2) : 0.38f, (r12 & 2) != 0 ? Color.m3068getRedimpl(r2) : 0.0f, (r12 & 4) != 0 ? Color.m3067getGreenimpl(r2) : 0.0f, (r12 & 8) != 0 ? Color.m3065getBlueimpl(Color.INSTANCE.m3088getBlack0d7_KjU()) : 0.0f), 0L, 0L, 0.0f, null, null, 0, 126, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LockGate$lambda$0$5$0(Palette $p, RowScope LiquidButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(LiquidButton, "$this$LiquidButton");
        ComposerKt.sourceInformation($composer, "C170@6116L73:LockScreen.kt#uui60x");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(127523326, $changed, -1, "com.db.glassauth.LockGate.<anonymous>.<anonymous>.<anonymous> (LockScreen.kt:170)");
            }
            BasicTextKt.m1676BasicTextRWo7tUw(LocKt.m334S("s098"), (Modifier) null, new TextStyle($p.m6312getBody0d7_KjU(), TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (androidx.compose.p000ui.graphics.Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer, 0, PointerIconCompat.TYPE_ZOOM_IN);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
