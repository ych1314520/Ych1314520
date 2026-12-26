package com.db.glassauth;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.text.BasicTextKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.graphics.Color;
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
import androidx.compose.p000ui.unit.TextUnitKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.core.view.PointerIconCompat;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MainActivity.kt */
@Metadata(m340k = 3, m341mv = {2, 4, 0}, m343xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$MainActivityKt {
    public static final ComposableSingletons$MainActivityKt INSTANCE = new ComposableSingletons$MainActivityKt();
    private static Function2<Composer, Integer, Unit> lambda$718029953 = ComposableLambdaKt.composableLambdaInstance(718029953, false, new Function2() { // from class: com.db.glassauth.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_718029953$lambda$0;
            lambda_718029953$lambda$0 = ComposableSingletons$MainActivityKt.lambda_718029953$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_718029953$lambda$0;
        }
    });

    /* renamed from: lambda$-1777795904, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f306lambda$1777795904 = ComposableLambdaKt.composableLambdaInstance(-1777795904, false, new Function3() { // from class: com.db.glassauth.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda__1777795904$lambda$0;
            lambda__1777795904$lambda$0 = ComposableSingletons$MainActivityKt.lambda__1777795904$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda__1777795904$lambda$0;
        }
    });

    /* renamed from: getLambda$-1777795904$GlassAuth_app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6279getLambda$1777795904$GlassAuth_app_debug() {
        return f306lambda$1777795904;
    }

    public final Function2<Composer, Integer, Unit> getLambda$718029953$GlassAuth_app_debug() {
        return lambda$718029953;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_718029953$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C103@3968L9:MainActivity.kt#uui60x");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(718029953, $changed, -1, "com.db.glassauth.ComposableSingletons$MainActivityKt.lambda$718029953.<anonymous> (MainActivity.kt:103)");
            }
            MainActivityKt.AuthApp($composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1777795904$lambda$0(RowScope LiquidButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(LiquidButton, "$this$LiquidButton");
        ComposerKt.sourceInformation($composer, "C532@20941L78:MainActivity.kt#uui60x");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1777795904, $changed, -1, "com.db.glassauth.ComposableSingletons$MainActivityKt.lambda$-1777795904.<anonymous> (MainActivity.kt:532)");
            }
            BasicTextKt.m1676BasicTextRWo7tUw(LocKt.m334S("s087"), (Modifier) null, new TextStyle(Color.INSTANCE.m3099getWhite0d7_KjU(), TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer, 384, PointerIconCompat.TYPE_ZOOM_IN);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
