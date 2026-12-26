package com.db.glassauth;

import android.app.ActivityManager;
import android.content.Context;
import androidx.autofill.HintConstants;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.BasicTextKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.draw.DrawModifierKt;
import androidx.compose.p000ui.focus.FocusChangedModifierKt;
import androidx.compose.p000ui.focus.FocusRequester;
import androidx.compose.p000ui.focus.FocusState;
import androidx.compose.p000ui.geometry.CornerRadius;
import androidx.compose.p000ui.geometry.Offset;
import androidx.compose.p000ui.geometry.Size;
import androidx.compose.p000ui.graphics.Brush;
import androidx.compose.p000ui.graphics.Color;
import androidx.compose.p000ui.graphics.ColorKt;
import androidx.compose.p000ui.graphics.ColorProducer;
import androidx.compose.p000ui.graphics.GraphicsLayerScope;
import androidx.compose.p000ui.graphics.Shadow;
import androidx.compose.p000ui.graphics.Shape;
import androidx.compose.p000ui.graphics.TileMode;
import androidx.compose.p000ui.graphics.drawscope.DrawContext;
import androidx.compose.p000ui.graphics.drawscope.DrawScope;
import androidx.compose.p000ui.graphics.drawscope.DrawStyle;
import androidx.compose.p000ui.graphics.drawscope.Stroke;
import androidx.compose.p000ui.input.key.Key;
import androidx.compose.p000ui.input.key.KeyEvent;
import androidx.compose.p000ui.input.key.KeyEventType;
import androidx.compose.p000ui.input.key.KeyEvent_androidKt;
import androidx.compose.p000ui.input.key.KeyInputModifierKt;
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
import androidx.compose.p000ui.unit.Density;
import androidx.compose.p000ui.unit.IntOffset;
import androidx.compose.p000ui.unit.TextUnitKt;
import androidx.compose.p000ui.util.MathHelpersKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.core.app.NotificationCompat;
import androidx.core.view.PointerIconCompat;
import com.kyant.backdrop.Backdrop;
import com.kyant.backdrop.BackdropEffectScope;
import com.kyant.backdrop.catalog.components.LiquidButtonKt;
import com.kyant.backdrop.effects.BlurKt;
import com.kyant.backdrop.effects.ColorFilterKt;
import com.kyant.backdrop.effects.LensKt;
import com.kyant.backdrop.highlight.Highlight;
import com.kyant.backdrop.shadow.InnerShadow;
import com.kyant.shapes.Capsule;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;

/* compiled from: Ui.kt */
@Metadata(m338d1 = {"\u0000¦\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0014\u001a\u0010\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\tH\u0000\u001a\u0011\u0010\n\u001a\u00020\u000bH\u0001b\u0002\b\r¢\u0006\u0002\u0010\f\u001a\u0011\u0010\u000e\u001a\u00020\u000bH\u0001b\u0002\b\r¢\u0006\u0002\u0010\f\u001a\u0011\u0010\u000f\u001a\u00020\u000bH\u0001b\u0002\b\r¢\u0006\u0002\u0010\f\u001a\u0011\u0010\u0010\u001a\u00020\u000bH\u0001b\u0002\b\r¢\u0006\u0002\u0010\f\u001a\u0011\u0010\u0011\u001a\u00020\u000bH\u0001b\u0002\b\r¢\u0006\u0002\u0010\f\u001a[\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\u001c\u0010\u001c\u001a\u0018\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00150\u001d¢\u0006\u0002\b\r¢\u0006\u0002\b\u001fH\u0001b\u0002\b\rb\f\b!\u0012\b\b\"\u0012\u0004\b\b(#¢\u0006\u0002\u0010 \u001aO\u0010$\u001a\u00020\u00152\u0006\u0010%\u001a\u00020&2\b\b\u0002\u0010'\u001a\u00020\u00172\u001c\u0010\u001c\u001a\u0018\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00150\u001d¢\u0006\u0002\b\r¢\u0006\u0002\b\u001fH\u0001b\u0002\b\rb\f\b!\u0012\b\b\"\u0012\u0004\b\b(#¢\u0006\u0002\u0010(\u001aO\u0010)\u001a\u00020\u00152\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\t2\u0006\u0010%\u001a\u00020&2\b\b\u0002\u0010\u0018\u001a\u00020\u00192\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00150.H\u0001b\u0002\b\rb\f\b0\u0012\b\b1\u0012\u0004\b\b(2¢\u0006\u0002\u0010/\u001a\u0095\u0001\u00103\u001a\u00020\u00152\u0006\u00104\u001a\u00020+2\u0006\u00105\u001a\u00020+2\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u00150\u001d2\u0006\u00107\u001a\u00020+2\u0006\u0010%\u001a\u00020&2\b\b\u0002\u00108\u001a\u00020\t2\b\b\u0002\u00109\u001a\u00020\t2\b\b\u0002\u0010:\u001a\u00020\t2\n\b\u0002\u0010;\u001a\u0004\u0018\u00010<2\u0016\b\u0002\u0010=\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u001dH\u0001b\u0002\b\rb\f\b0\u0012\b\b1\u0012\u0004\b\b(2¢\u0006\u0002\u0010>\u001aG\u0010?\u001a\u00020\u00152\u0006\u0010%\u001a\u00020&2\u0006\u0010\b\u001a\u00020\t2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00150.2\b\b\u0002\u0010\u0018\u001a\u00020\u0019H\u0001b\u0002\b\rb\f\b0\u0012\b\b1\u0012\u0004\b\b(2¢\u0006\u0002\u0010A\u001a\u0010\u0010G\u001a\u00020\t2\u0006\u0010H\u001a\u00020IH\u0000\u001a\u0010\u0010P\u001a\u00020M2\u0006\u0010Q\u001a\u00020\u0017H\u0000\u001aG\u0010R\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00192\u0006\u0010S\u001a\u00020M2\n\b\u0002\u0010T\u001a\u0004\u0018\u00010+2\b\b\u0002\u0010U\u001a\u00020\tH\u0001b\u0002\b\rb\f\b0\u0012\b\b1\u0012\u0004\b\b(2¢\u0006\u0002\u0010V\u001a \u0010W\u001a\u00020X2\u0006\u0010Y\u001a\u00020X2\u0006\u0010Z\u001a\u00020X2\u0006\u0010[\u001a\u00020XH\u0002\u001a[\u0010\\\u001a\u00020\u00152\u0006\u0010%\u001a\u00020&2\u0006\u0010]\u001a\u00020\t2\f\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00150.2\u001c\u0010\u001c\u001a\u0018\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00150\u001d¢\u0006\u0002\b\r¢\u0006\u0002\b\u001fH\u0001b\u0002\b\rb\f\b!\u0012\b\b\"\u0012\u0004\b\b(#¢\u0006\u0002\u0010_\u001aa\u0010`\u001a\u00020\u00152\u0006\u00105\u001a\u00020X2\f\u0010a\u001a\b\u0012\u0004\u0012\u00020X0b2\u0006\u0010%\u001a\u00020&2\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u00020X\u0012\u0004\u0012\u00020\u00150\u001d2\u000e\b\u0002\u0010c\u001a\b\u0012\u0004\u0012\u00020\u00150.H\u0001b\u0002\b\rb\f\b0\u0012\b\b1\u0012\u0004\b\b(2¢\u0006\u0002\u0010d\u001a\u001f\u0010i\u001a\u00020\u0019*\u00020\u00192\b\b\u0002\u0010'\u001a\u00020XH\u0001b\u0002\b\r¢\u0006\u0002\u0010j\u001a?\u0010k\u001a\u00020\u0019*\u00020\u00192\f\u0010l\u001a\b\u0012\u0004\u0012\u00020\u00150.2\u0010\b\u0002\u0010m\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010.2\b\b\u0002\u0010'\u001a\u00020XH\u0001b\u0002\b\r¢\u0006\u0002\u0010n\u001a;\u0010o\u001a\u00020\u0019*\u00020\u00192\f\u0010p\u001a\b\u0012\u0004\u0012\u00020\u00150.2\f\u0010q\u001a\b\u0012\u0004\u0012\u00020\u00150.2\b\b\u0002\u0010'\u001a\u00020XH\u0001b\u0002\b\r¢\u0006\u0002\u0010n\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020C0\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bD\u0010\u0006\"\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bF\u0010\u0006\"\u000e\u0010J\u001a\u00020\u0017X\u0080T¢\u0006\u0002\n\u0000\"\u001a\u0010K\u001a\b\u0012\u0004\u0012\u00020M0LX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bN\u0010O\"\u001a\u0010e\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bf\u0010\u0006\"\u001a\u0010g\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bh\u0010\u0006¨\u0006r²\u0006\n\u0010s\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010t\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010u\u001a\u00020XX\u008a\u0084\u0002²\u0006\n\u0010v\u001a\u00020XX\u008a\u008e\u0002²\u0006\n\u0010v\u001a\u00020XX\u008a\u0084\u0002²\u0006\n\u0010t\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010u\u001a\u00020XX\u008a\u0084\u0002²\u0006\n\u0010s\u001a\u00020\tX\u008a\u008e\u0002"}, m339d2 = {"DarkPalette", "Lcom/db/glassauth/Palette;", "LightPalette", "LocalPalette", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "getLocalPalette", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "paletteFor", "light", "", "titleStyle", "Landroidx/compose/ui/text/TextStyle;", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/text/TextStyle;", "Landroidx/compose/runtime/Composable;", "subtitleStyle", "bodyStyle", "labelStyle", "captionStyle", "LocalWide", "getLocalWide", "PageColumn", "", "bottomPadding", "", "modifier", "Landroidx/compose/ui/Modifier;", "scrollState", "Landroidx/compose/foundation/ScrollState;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Lkotlin/ExtensionFunctionType;", "(ILandroidx/compose/ui/Modifier;Landroidx/compose/foundation/ScrollState;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]", "GlassCard", "backdrop", "Lcom/kyant/backdrop/Backdrop;", "cornerDp", "(Lcom/kyant/backdrop/Backdrop;ILkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "GlassChip", "text", "", "selected", "onClick", "Lkotlin/Function0;", "(Ljava/lang/String;ZLcom/kyant/backdrop/Backdrop;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "GlassField", "label", "value", "onValueChange", "placeholder", "monospace", HintConstants.AUTOFILL_HINT_PASSWORD, "numberOnly", "focusRequester", "Landroidx/compose/ui/focus/FocusRequester;", "onFocusChange", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lcom/kyant/backdrop/Backdrop;ZZZLandroidx/compose/ui/focus/FocusRequester;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "ThemeSwitch", "onToggle", "(Lcom/kyant/backdrop/Backdrop;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "LocalGlassStyle", "Lcom/db/glassauth/GlassStyle;", "getLocalGlassStyle", "LocalLowEnd", "getLocalLowEnd", "detectLowEnd", "context", "Landroid/content/Context;", "CUSTOM_BG_ID", "bgPresets", "", "Lcom/db/glassauth/BgPreset;", "getBgPresets", "()Ljava/util/List;", "presetOf", "id", "AnimatedBackground", "preset", "customPath", "animate", "(Landroidx/compose/ui/Modifier;Lcom/db/glassauth/BgPreset;Ljava/lang/String;ZLandroidx/compose/runtime/Composer;II)V", "rowLimit", "", "screenW", "cardW", "margin", "GlassDialogFrame", "visible", "onDismiss", "(Lcom/kyant/backdrop/Backdrop;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "GlassSlider", "range", "Lkotlin/ranges/ClosedFloatingPointRange;", "onValueChangeFinished", "(FLkotlin/ranges/ClosedFloatingPointRange;Lcom/kyant/backdrop/Backdrop;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "LocalTv", "getLocalTv", "LocalResumed", "getLocalResumed", "tvRing", "(Landroidx/compose/ui/Modifier;FLandroidx/compose/runtime/Composer;II)Landroidx/compose/ui/Modifier;", "tvKeys", "onCenter", "onMenu", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;FLandroidx/compose/runtime/Composer;II)Landroidx/compose/ui/Modifier;", "tvSeek", "onLeft", "onRight", "GlassAuth:app_debug", "focused", "pressed", "press", NotificationCompat.CATEGORY_PROGRESS}, m340k = 2, m341mv = {2, 4, 0}, m343xi = 48)
/* loaded from: classes3.dex */
public final class UiKt {
    public static final int CUSTOM_BG_ID = 99;
    private static final Palette DarkPalette = new Palette(false, Color.INSTANCE.m3099getWhite0d7_KjU(), ColorKt.Color(3019898879L), ColorKt.Color(3875536895L), ColorKt.Color(3019898879L), ColorKt.Color(150994943), ColorKt.Color(452984831), null);
    private static final Palette LightPalette = new Palette(true, ColorKt.Color(4279111958L), ColorKt.Color(2316310051L), ColorKt.Color(3859681558L), ColorKt.Color(2316310051L), ColorKt.Color(872415231), ColorKt.Color(3874682106L), null);
    private static final ProvidableCompositionLocal<Palette> LocalPalette = CompositionLocalKt.staticCompositionLocalOf(new Function0() { // from class: com.db.glassauth.UiKt$$ExternalSyntheticLambda22
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Palette palette;
            palette = UiKt.DarkPalette;
            return palette;
        }
    });
    private static final ProvidableCompositionLocal<Boolean> LocalWide = CompositionLocalKt.compositionLocalOf$default(null, new Function0() { // from class: com.db.glassauth.UiKt$$ExternalSyntheticLambda33
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            boolean LocalWide$lambda$0;
            LocalWide$lambda$0 = UiKt.LocalWide$lambda$0();
            return Boolean.valueOf(LocalWide$lambda$0);
        }
    }, 1, null);
    private static final ProvidableCompositionLocal<GlassStyle> LocalGlassStyle = CompositionLocalKt.compositionLocalOf$default(null, new Function0() { // from class: com.db.glassauth.UiKt$$ExternalSyntheticLambda44
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            GlassStyle LocalGlassStyle$lambda$0;
            LocalGlassStyle$lambda$0 = UiKt.LocalGlassStyle$lambda$0();
            return LocalGlassStyle$lambda$0;
        }
    }, 1, null);
    private static final ProvidableCompositionLocal<Boolean> LocalLowEnd = CompositionLocalKt.compositionLocalOf$default(null, new Function0() { // from class: com.db.glassauth.UiKt$$ExternalSyntheticLambda51
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            boolean LocalLowEnd$lambda$0;
            LocalLowEnd$lambda$0 = UiKt.LocalLowEnd$lambda$0();
            return Boolean.valueOf(LocalLowEnd$lambda$0);
        }
    }, 1, null);
    private static final List<BgPreset> bgPresets = CollectionsKt.listOf((Object[]) new BgPreset[]{new BgPreset(0, "s182", false, ColorKt.Color(4278389269L), CollectionsKt.listOf((Object[]) new Color[]{Color.m3052boximpl(ColorKt.Color(3427757024L)), Color.m3052boximpl(ColorKt.Color(3425389259L)), Color.m3052boximpl(ColorKt.Color(2857938638L)), Color.m3052boximpl(ColorKt.Color(2862262493L))}), null), new BgPreset(1, "s183", false, ColorKt.Color(4279043331L), CollectionsKt.listOf((Object[]) new Color[]{Color.m3052boximpl(ColorKt.Color(3655313238L)), Color.m3052boximpl(ColorKt.Color(2857917788L)), Color.m3052boximpl(ColorKt.Color(3433125403L)), Color.m3052boximpl(ColorKt.Color(2866450225L))}), null), new BgPreset(2, "s184", false, ColorKt.Color(4279044371L), CollectionsKt.listOf((Object[]) new Color[]{Color.m3052boximpl(ColorKt.Color(3436075202L)), Color.m3052boximpl(ColorKt.Color(3436597587L)), Color.m3052boximpl(ColorKt.Color(2857424783L)), Color.m3052boximpl(ColorKt.Color(2861193422L))}), null), new BgPreset(3, "s185", true, ColorKt.Color(4293521919L), CollectionsKt.listOf((Object[]) new Color[]{Color.m3052boximpl(ColorKt.Color(3013590015L)), Color.m3052boximpl(ColorKt.Color(2792334591L)), Color.m3052boximpl(ColorKt.Color(2583675606L)), Color.m3052boximpl(ColorKt.Color(2580137205L))}), null), new BgPreset(4, "s186", false, ColorKt.Color(4278586647L), CollectionsKt.listOf((Object[]) new Color[]{Color.m3052boximpl(ColorKt.Color(3427967445L)), Color.m3052boximpl(ColorKt.Color(3424938133L)), Color.m3052boximpl(ColorKt.Color(2862140392L)), Color.m3052boximpl(ColorKt.Color(2853390962L))}), null), new BgPreset(5, "s187", false, ColorKt.Color(4278587928L), CollectionsKt.listOf((Object[]) new Color[]{Color.m3052boximpl(ColorKt.Color(3437987132L)), Color.m3052boximpl(ColorKt.Color(3426336494L)), Color.m3052boximpl(ColorKt.Color(2866724988L)), Color.m3052boximpl(ColorKt.Color(2857940686L))}), null), new BgPreset(6, "s188", false, ColorKt.Color(4279371544L), CollectionsKt.listOf((Object[]) new Color[]{Color.m3052boximpl(ColorKt.Color(3437077235L)), Color.m3052boximpl(ColorKt.Color(3361822936L)), Color.m3052boximpl(ColorKt.Color(2866241445L)), Color.m3052boximpl(ColorKt.Color(2862507753L))}), null), new BgPreset(7, "s189", false, ColorKt.Color(4278715397L), CollectionsKt.listOf((Object[]) new Color[]{Color.m3052boximpl(ColorKt.Color(3438255710L)), Color.m3052boximpl(ColorKt.Color(3437874353L)), Color.m3052boximpl(ColorKt.Color(2863386546L)), Color.m3052boximpl(ColorKt.Color(2863706321L))}), null), new BgPreset(8, "s190", false, ColorKt.Color(4278454547L), CollectionsKt.listOf((Object[]) new Color[]{Color.m3052boximpl(ColorKt.Color(3427696089L)), Color.m3052boximpl(ColorKt.Color(3425676922L)), Color.m3052boximpl(ColorKt.Color(2861348061L)), Color.m3052boximpl(ColorKt.Color(2855032475L))}), null), new BgPreset(9, "s191", false, ColorKt.Color(4278256136L), CollectionsKt.listOf((Object[]) new Color[]{Color.m3052boximpl(ColorKt.Color(3422628750L)), Color.m3052boximpl(ColorKt.Color(3424296403L)), Color.m3052boximpl(ColorKt.Color(2866909254L)), Color.m3052boximpl(ColorKt.Color(2853463962L))}), null), new BgPreset(10, "s192", true, ColorKt.Color(4294178298L), CollectionsKt.listOf((Object[]) new Color[]{Color.m3052boximpl(ColorKt.Color(3011288063L)), Color.m3052boximpl(ColorKt.Color(2794445256L)), Color.m3052boximpl(ColorKt.Color(2583672789L)), Color.m3052boximpl(ColorKt.Color(2579937535L))}), null), new BgPreset(11, "s193", false, ColorKt.Color(4278190080L), CollectionsKt.listOf((Object[]) new Color[]{Color.m3052boximpl(ColorKt.Color(870295382)), Color.m3052boximpl(ColorKt.Color(576216412)), Color.m3052boximpl(ColorKt.Color(449410084)), Color.m3052boximpl(ColorKt.Color(445532690))}), null)});
    private static final ProvidableCompositionLocal<Boolean> LocalTv = CompositionLocalKt.compositionLocalOf$default(null, new Function0() { // from class: com.db.glassauth.UiKt$$ExternalSyntheticLambda52
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            boolean LocalTv$lambda$0;
            LocalTv$lambda$0 = UiKt.LocalTv$lambda$0();
            return Boolean.valueOf(LocalTv$lambda$0);
        }
    }, 1, null);
    private static final ProvidableCompositionLocal<Boolean> LocalResumed = CompositionLocalKt.compositionLocalOf$default(null, new Function0() { // from class: com.db.glassauth.UiKt$$ExternalSyntheticLambda53
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            boolean LocalResumed$lambda$0;
            LocalResumed$lambda$0 = UiKt.LocalResumed$lambda$0();
            return Boolean.valueOf(LocalResumed$lambda$0);
        }
    }, 1, null);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AnimatedBackground$lambda$2(Modifier modifier, BgPreset bgPreset, String str, boolean z, int i, int i2, Composer composer, int i3) {
        AnimatedBackground(modifier, bgPreset, str, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AnimatedBackground$lambda$8(Modifier modifier, BgPreset bgPreset, String str, boolean z, int i, int i2, Composer composer, int i3) {
        AnimatedBackground(modifier, bgPreset, str, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GlassCard$lambda$5(Backdrop backdrop, int i, Function3 function3, int i2, int i3, Composer composer, int i4) {
        GlassCard(backdrop, i, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GlassChip$lambda$1(String str, boolean z, Backdrop backdrop, Modifier modifier, Function0 function0, int i, int i2, Composer composer, int i3) {
        GlassChip(str, z, backdrop, modifier, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GlassDialogFrame$lambda$1(Backdrop backdrop, boolean z, Function0 function0, Function3 function3, int i, Composer composer, int i2) {
        GlassDialogFrame(backdrop, z, function0, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GlassDialogFrame$lambda$4(Backdrop backdrop, boolean z, Function0 function0, Function3 function3, int i, Composer composer, int i2) {
        GlassDialogFrame(backdrop, z, function0, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GlassField$lambda$4(String str, String str2, Function1 function1, String str3, Backdrop backdrop, boolean z, boolean z2, boolean z3, FocusRequester focusRequester, Function1 function12, int i, int i2, Composer composer, int i3) {
        GlassField(str, str2, function1, str3, backdrop, z, z2, z3, focusRequester, function12, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GlassSlider$lambda$7(float f, ClosedFloatingPointRange closedFloatingPointRange, Backdrop backdrop, Function1 function1, Function0 function0, int i, int i2, Composer composer, int i3) {
        GlassSlider(f, closedFloatingPointRange, backdrop, function1, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PageColumn$lambda$1(int i, Modifier modifier, ScrollState scrollState, Function3 function3, int i2, int i3, Composer composer, int i4) {
        PageColumn(i, modifier, scrollState, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ThemeSwitch$lambda$12(Backdrop backdrop, boolean z, Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        ThemeSwitch(backdrop, z, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final ProvidableCompositionLocal<Palette> getLocalPalette() {
        return LocalPalette;
    }

    public static final Palette paletteFor(boolean light) {
        return light ? LightPalette : DarkPalette;
    }

    public static final TextStyle titleStyle(Composer $composer, int $changed) {
        ComposerKt.sourceInformationMarkerStart($composer, 1673603436, "C(titleStyle)146@5963L7:Ui.kt#uui60x");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1673603436, $changed, -1, "com.db.glassauth.titleStyle (Ui.kt:145)");
        }
        ProvidableCompositionLocal<Palette> providableCompositionLocal = LocalPalette;
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object consume = $composer.consume(providableCompositionLocal);
        ComposerKt.sourceInformationMarkerEnd($composer);
        TextStyle textStyle = new TextStyle(((Palette) consume).m6317getTitle0d7_KjU(), TextUnitKt.getSp(28), FontWeight.INSTANCE.getSemiBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        return textStyle;
    }

    public static final TextStyle subtitleStyle(Composer $composer, int $changed) {
        ComposerKt.sourceInformationMarkerStart($composer, 584554888, "C(subtitleStyle)152@6114L7:Ui.kt#uui60x");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(584554888, $changed, -1, "com.db.glassauth.subtitleStyle (Ui.kt:152)");
        }
        ProvidableCompositionLocal<Palette> providableCompositionLocal = LocalPalette;
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object consume = $composer.consume(providableCompositionLocal);
        ComposerKt.sourceInformationMarkerEnd($composer);
        TextStyle textStyle = new TextStyle(((Palette) consume).m6316getSubtitle0d7_KjU(), TextUnitKt.getSp(13), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        return textStyle;
    }

    public static final TextStyle bodyStyle(Composer $composer, int $changed) {
        ComposerKt.sourceInformationMarkerStart($composer, -966262254, "C(bodyStyle)154@6220L7:Ui.kt#uui60x");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-966262254, $changed, -1, "com.db.glassauth.bodyStyle (Ui.kt:154)");
        }
        ProvidableCompositionLocal<Palette> providableCompositionLocal = LocalPalette;
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object consume = $composer.consume(providableCompositionLocal);
        ComposerKt.sourceInformationMarkerEnd($composer);
        TextStyle textStyle = new TextStyle(((Palette) consume).m6312getBody0d7_KjU(), TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        return textStyle;
    }

    public static final TextStyle labelStyle(Composer $composer, int $changed) {
        ComposerKt.sourceInformationMarkerStart($composer, 746479112, "C(labelStyle)156@6323L7:Ui.kt#uui60x");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(746479112, $changed, -1, "com.db.glassauth.labelStyle (Ui.kt:156)");
        }
        ProvidableCompositionLocal<Palette> providableCompositionLocal = LocalPalette;
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object consume = $composer.consume(providableCompositionLocal);
        ComposerKt.sourceInformationMarkerEnd($composer);
        TextStyle textStyle = new TextStyle(((Palette) consume).m6315getLabel0d7_KjU(), TextUnitKt.getSp(12), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        return textStyle;
    }

    public static final TextStyle captionStyle(Composer $composer, int $changed) {
        ComposerKt.sourceInformationMarkerStart($composer, 2115520634, "C(captionStyle)159@6434L7:Ui.kt#uui60x");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2115520634, $changed, -1, "com.db.glassauth.captionStyle (Ui.kt:158)");
        }
        ProvidableCompositionLocal<Palette> providableCompositionLocal = LocalPalette;
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object consume = $composer.consume(providableCompositionLocal);
        ComposerKt.sourceInformationMarkerEnd($composer);
        TextStyle textStyle = new TextStyle(((Palette) consume).m6315getLabel0d7_KjU(), TextUnitKt.getSp(12), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(18), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646140, (DefaultConstructorMarker) null);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        return textStyle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean LocalWide$lambda$0() {
        return false;
    }

    public static final ProvidableCompositionLocal<Boolean> getLocalWide() {
        return LocalWide;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x029b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void PageColumn(int r54, androidx.compose.p000ui.Modifier r55, androidx.compose.foundation.ScrollState r56, final kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.ColumnScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r57, androidx.compose.runtime.Composer r58, final int r59, final int r60) {
        /*
            Method dump skipped, instructions count: 1077
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.db.glassauth.UiKt.PageColumn(int, androidx.compose.ui.Modifier, androidx.compose.foundation.ScrollState, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x0167, code lost:
    
        if (r0 != androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0205, code lost:
    
        if (r14 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L82;
     */
    /* JADX WARN: Removed duplicated region for block: B:72:0x037e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void GlassCard(final com.kyant.backdrop.Backdrop r32, int r33, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.ColumnScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r34, androidx.compose.runtime.Composer r35, final int r36, final int r37) {
        /*
            Method dump skipped, instructions count: 933
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.db.glassauth.UiKt.GlassCard(com.kyant.backdrop.Backdrop, int, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Shape GlassCard$lambda$0$0(float $radius) {
        return RoundedCornerShapeKt.m1641RoundedCornerShape0680j_4($radius);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GlassCard$lambda$1$0(float $blurDp, boolean $lowEnd, float $lensAmount, BackdropEffectScope drawBackdrop) {
        Intrinsics.checkNotNullParameter(drawBackdrop, "$this$drawBackdrop");
        ColorFilterKt.vibrancy(drawBackdrop);
        if ($blurDp > 0.5f) {
            BlurKt.m6454blur3YTHUZs$default(drawBackdrop, drawBackdrop.mo864toPx0680j_4(C0781Dp.m5779constructorimpl($blurDp)), 0, 2, null);
        }
        if ($lowEnd) {
            LensKt.lens$default(drawBackdrop, drawBackdrop.mo864toPx0680j_4(C0781Dp.m5779constructorimpl($lensAmount)), drawBackdrop.mo864toPx0680j_4(C0781Dp.m5779constructorimpl(10.0f)), false, false, 12, null);
        } else {
            LensKt.lens$default(drawBackdrop, drawBackdrop.mo864toPx0680j_4(C0781Dp.m5779constructorimpl(10.0f)), drawBackdrop.mo864toPx0680j_4(C0781Dp.m5779constructorimpl(18.0f)), false, false, 12, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Highlight GlassCard$lambda$2$0() {
        return Highlight.INSTANCE.getDefault();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.kyant.backdrop.shadow.Shadow GlassCard$lambda$3$0() {
        return new com.kyant.backdrop.shadow.Shadow(C0781Dp.m5779constructorimpl(18.0f), 0L, 0L, 0.0f, 0, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GlassCard$lambda$4$0(boolean $effectsSupported, Palette $p, GlassStyle $style, DrawScope drawBackdrop) {
        long m3060copywmQWz5c;
        Intrinsics.checkNotNullParameter(drawBackdrop, "$this$drawBackdrop");
        if ($effectsSupported) {
            m3060copywmQWz5c = Color.m3060copywmQWz5c(r2, (r12 & 1) != 0 ? Color.m3064getAlphaimpl(r2) : $style.getOpacity() * Color.m3064getAlphaimpl($p.m6314getFilm0d7_KjU()), (r12 & 2) != 0 ? Color.m3068getRedimpl(r2) : 0.0f, (r12 & 4) != 0 ? Color.m3067getGreenimpl(r2) : 0.0f, (r12 & 8) != 0 ? Color.m3065getBlueimpl($p.m6314getFilm0d7_KjU()) : 0.0f);
            DrawScope.m3636drawRectnJ9OG0$default(drawBackdrop, m3060copywmQWz5c, 0L, 0L, 0.0f, null, null, 0, 126, null);
        } else {
            DrawScope.m3636drawRectnJ9OG0$default(drawBackdrop, $p.m6313getFallback0d7_KjU(), 0L, 0L, 0.0f, null, null, 0, 126, null);
        }
        return Unit.INSTANCE;
    }

    public static final void GlassChip(final String text, final boolean selected, final Backdrop backdrop, Modifier modifier, final Function0<Unit> onClick, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        final Modifier modifier3;
        Modifier modifier4;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(backdrop, "backdrop");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer $composer2 = $composer.startRestartGroup(-1297838635);
        ComposerKt.sourceInformation($composer2, "C(GlassChip)N(text,selected,backdrop,modifier,onClick)253@9379L7,261@9631L195,254@9391L435:Ui.kt#uui60x");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(text) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(selected) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= ($changed & 512) == 0 ? $composer2.changed(backdrop) : $composer2.changedInstance(backdrop) ? 256 : 128;
        }
        int i2 = i & 8;
        if (i2 != 0) {
            $dirty |= 3072;
            modifier2 = modifier;
        } else if (($changed & 3072) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 2048 : 1024;
        } else {
            modifier2 = modifier;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(onClick) ? 16384 : 8192;
        }
        if ($composer2.shouldExecute(($dirty & 9363) != 9362, $dirty & 1)) {
            if (i2 != 0) {
                modifier4 = Modifier.INSTANCE;
            } else {
                modifier4 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1297838635, $dirty, -1, "com.db.glassauth.GlassChip (Ui.kt:252)");
            }
            ProvidableCompositionLocal<Palette> providableCompositionLocal = LocalPalette;
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = $composer2.consume(providableCompositionLocal);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final Palette p = (Palette) consume;
            LiquidButtonKt.m6434LiquidButtonFg7CxbU(onClick, backdrop, modifier4, false, selected ? ColorKt.Color(4278879487L) : Color.INSTANCE.m3098getUnspecified0d7_KjU(), 0L, C0781Dp.m5779constructorimpl(36), C0781Dp.m5779constructorimpl(6), ComposableLambdaKt.rememberComposableLambda(827284832, true, new Function3() { // from class: com.db.glassauth.UiKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit GlassChip$lambda$0;
                    GlassChip$lambda$0 = UiKt.GlassChip$lambda$0(text, selected, p, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return GlassChip$lambda$0;
                }
            }, $composer2, 54), $composer2, (($dirty >> 12) & 14) | 114819072 | (($dirty >> 3) & 112) | (($dirty >> 3) & 896), 40);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier4;
        } else {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.db.glassauth.UiKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit GlassChip$lambda$1;
                    GlassChip$lambda$1 = UiKt.GlassChip$lambda$1(text, selected, backdrop, modifier3, onClick, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                    return GlassChip$lambda$1;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GlassChip$lambda$0(String $text, boolean $selected, Palette $p, RowScope LiquidButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(LiquidButton, "$this$LiquidButton");
        ComposerKt.sourceInformation($composer, "C262@9641L179:Ui.kt#uui60x");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(827284832, $changed, -1, "com.db.glassauth.GlassChip.<anonymous> (Ui.kt:262)");
            }
            BasicTextKt.m1676BasicTextRWo7tUw($text, (Modifier) null, new TextStyle($selected ? Color.INSTANCE.m3099getWhite0d7_KjU() : $p.m6312getBody0d7_KjU(), TextUnitKt.getSp(13), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer, 0, PointerIconCompat.TYPE_ZOOM_IN);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x048d  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x056c  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0578  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x05af  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0688  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0694  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x06cb  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0734  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0739  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x081e  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0860  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0881  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x08c5  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x08cf  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x08f6  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x099b  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x08ff  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x088a  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x086b  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0825  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x07e0  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0736  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x06e1  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x069a  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x05c5  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x057e  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0462  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void GlassField(final java.lang.String r126, final java.lang.String r127, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r128, final java.lang.String r129, final com.kyant.backdrop.Backdrop r130, boolean r131, boolean r132, boolean r133, androidx.compose.p000ui.focus.FocusRequester r134, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r135, androidx.compose.runtime.Composer r136, final int r137, final int r138) {
        /*
            Method dump skipped, instructions count: 2515
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.db.glassauth.UiKt.GlassField(java.lang.String, java.lang.String, kotlin.jvm.functions.Function1, java.lang.String, com.kyant.backdrop.Backdrop, boolean, boolean, boolean, androidx.compose.ui.focus.FocusRequester, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int):void");
    }

    private static final boolean GlassField$lambda$1(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void GlassField$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Shape GlassField$lambda$3$0$0() {
        return new Capsule();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GlassField$lambda$3$1$0(GlassStyle $style, BackdropEffectScope drawBackdrop) {
        Intrinsics.checkNotNullParameter(drawBackdrop, "$this$drawBackdrop");
        ColorFilterKt.vibrancy(drawBackdrop);
        if ($style.getBlurDp() > 0.5f) {
            BlurKt.m6454blur3YTHUZs$default(drawBackdrop, drawBackdrop.mo864toPx0680j_4(C0781Dp.m5779constructorimpl($style.getBlurDp())) * 0.7f, 0, 2, null);
        }
        LensKt.lens$default(drawBackdrop, drawBackdrop.mo864toPx0680j_4(C0781Dp.m5779constructorimpl(10.0f)), drawBackdrop.mo864toPx0680j_4(C0781Dp.m5779constructorimpl(24.0f)), true, false, 8, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Highlight GlassField$lambda$3$2$0() {
        return new Highlight(C0781Dp.m5779constructorimpl(1.0f), 0.0f, 0.9f, null, 10, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.kyant.backdrop.shadow.Shadow GlassField$lambda$3$3$0() {
        long m3060copywmQWz5c;
        float m5779constructorimpl = C0781Dp.m5779constructorimpl(8.0f);
        m3060copywmQWz5c = Color.m3060copywmQWz5c(r3, (r12 & 1) != 0 ? Color.m3064getAlphaimpl(r3) : 0.12f, (r12 & 2) != 0 ? Color.m3068getRedimpl(r3) : 0.0f, (r12 & 4) != 0 ? Color.m3067getGreenimpl(r3) : 0.0f, (r12 & 8) != 0 ? Color.m3065getBlueimpl(Color.INSTANCE.m3088getBlack0d7_KjU()) : 0.0f);
        return new com.kyant.backdrop.shadow.Shadow(m5779constructorimpl, 0L, m3060copywmQWz5c, 0.0f, 0, 26, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InnerShadow GlassField$lambda$3$4$0() {
        return new InnerShadow(C0781Dp.m5779constructorimpl(10.0f), 0L, 0L, 0.0f, 0, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GlassField$lambda$3$5$0(Palette $p, MutableState $focused$delegate, DrawScope drawBackdrop) {
        long m3060copywmQWz5c;
        Intrinsics.checkNotNullParameter(drawBackdrop, "$this$drawBackdrop");
        DrawScope.m3636drawRectnJ9OG0$default(drawBackdrop, $p.m6314getFilm0d7_KjU(), 0L, 0L, 0.0f, null, null, 0, 126, null);
        if (GlassField$lambda$1($focused$delegate)) {
            m3060copywmQWz5c = Color.m3060copywmQWz5c(r1, (r12 & 1) != 0 ? Color.m3064getAlphaimpl(r1) : 0.05f, (r12 & 2) != 0 ? Color.m3068getRedimpl(r1) : 0.0f, (r12 & 4) != 0 ? Color.m3067getGreenimpl(r1) : 0.0f, (r12 & 8) != 0 ? Color.m3065getBlueimpl(Color.INSTANCE.m3099getWhite0d7_KjU()) : 0.0f);
            DrawScope.m3636drawRectnJ9OG0$default(drawBackdrop, m3060copywmQWz5c, 0L, 0L, 0.0f, null, null, 0, 126, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GlassField$lambda$3$6$0$0$0(Function1 $onFocusChange, MutableState $focused$delegate, FocusState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        GlassField$lambda$2($focused$delegate, it.isFocused());
        if ($onFocusChange != null) {
            $onFocusChange.invoke(Boolean.valueOf(it.isFocused()));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0410  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0493  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ThemeSwitch(final com.kyant.backdrop.Backdrop r78, final boolean r79, kotlin.jvm.functions.Function0<kotlin.Unit> r80, androidx.compose.p000ui.Modifier r81, androidx.compose.runtime.Composer r82, final int r83, final int r84) {
        /*
            Method dump skipped, instructions count: 1208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.db.glassauth.UiKt.ThemeSwitch(com.kyant.backdrop.Backdrop, boolean, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    private static final boolean ThemeSwitch$lambda$1(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ThemeSwitch$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final float ThemeSwitch$lambda$3(State<Float> state) {
        return ((Number) state.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ThemeSwitch$lambda$4$0(State $press$delegate, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        float s = 1.0f - (ThemeSwitch$lambda$3($press$delegate) * 0.05f);
        graphicsLayer.setScaleX(s);
        graphicsLayer.setScaleY(s);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Shape ThemeSwitch$lambda$5$0() {
        return RoundedCornerShapeKt.RoundedCornerShape(50);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ThemeSwitch$lambda$6$0(BackdropEffectScope drawBackdrop) {
        Intrinsics.checkNotNullParameter(drawBackdrop, "$this$drawBackdrop");
        ColorFilterKt.vibrancy(drawBackdrop);
        LensKt.lens$default(drawBackdrop, drawBackdrop.mo864toPx0680j_4(C0781Dp.m5779constructorimpl(6.0f)), drawBackdrop.mo864toPx0680j_4(C0781Dp.m5779constructorimpl(12.0f)), false, false, 12, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Highlight ThemeSwitch$lambda$7$0() {
        return Highlight.INSTANCE.getDefault();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.kyant.backdrop.shadow.Shadow ThemeSwitch$lambda$8$0() {
        return new com.kyant.backdrop.shadow.Shadow(C0781Dp.m5779constructorimpl(10.0f), 0L, 0L, 0.0f, 0, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ThemeSwitch$lambda$9$0(Palette $p, DrawScope drawBackdrop) {
        Intrinsics.checkNotNullParameter(drawBackdrop, "$this$drawBackdrop");
        DrawScope.m3636drawRectnJ9OG0$default(drawBackdrop, $p.m6314getFilm0d7_KjU(), 0L, 0L, 0.0f, null, null, 0, 126, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GlassStyle LocalGlassStyle$lambda$0() {
        return new GlassStyle(0.0f, 0, 0.0f, 7, null);
    }

    public static final ProvidableCompositionLocal<GlassStyle> getLocalGlassStyle() {
        return LocalGlassStyle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean LocalLowEnd$lambda$0() {
        return false;
    }

    public static final ProvidableCompositionLocal<Boolean> getLocalLowEnd() {
        return LocalLowEnd;
    }

    public static final boolean detectLowEnd(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("activity");
        ActivityManager am = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        boolean lowRam = am != null && am.isLowRamDevice();
        int memClass = am != null ? am.getMemoryClass() : 512;
        int cores = Runtime.getRuntime().availableProcessors();
        return lowRam || memClass <= 192 || cores <= 4;
    }

    public static final List<BgPreset> getBgPresets() {
        return bgPresets;
    }

    public static final BgPreset presetOf(int id) {
        List<BgPreset> list = bgPresets;
        return id >= 0 && id < list.size() ? list.get(id) : bgPresets.get(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0274  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void AnimatedBackground(androidx.compose.p000ui.Modifier r42, final com.db.glassauth.BgPreset r43, java.lang.String r44, boolean r45, androidx.compose.runtime.Composer r46, final int r47, final int r48) {
        /*
            Method dump skipped, instructions count: 1060
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.db.glassauth.UiKt.AnimatedBackground(androidx.compose.ui.Modifier, com.db.glassauth.BgPreset, java.lang.String, boolean, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float AnimatedBackground$lambda$4(MutableFloatState $progress$delegate) {
        return $progress$delegate.getFloatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AnimatedBackground$lambda$7$0(BgPreset $preset, MutableFloatState $progress$delegate, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float w = Float.intBitsToFloat((int) (Canvas.mo3642getSizeNHjbRc() >> 32));
        float h = Float.intBitsToFloat((int) (4294967295L & Canvas.mo3642getSizeNHjbRc()));
        float a = AnimatedBackground$lambda$4($progress$delegate) * 2.0f * 3.1415927f;
        DrawScope.m3636drawRectnJ9OG0$default(Canvas, $preset.m6266getBase0d7_KjU(), 0L, 0L, 0.0f, null, null, 0, 126, null);
        AnimatedBackground$lambda$7$0$blob(Canvas, w * ((((float) Math.cos(a)) * 0.09f) + 0.22f), h * ((((float) Math.sin(a)) * 0.05f) + 0.14f), w * 0.7f, $preset.getBlobs().get(0).m3072unboximpl());
        AnimatedBackground$lambda$7$0$blob(Canvas, w * ((((float) Math.sin(1.3f * a)) * 0.08f) + 0.86f), h * ((((float) Math.cos(0.8f * a)) * 0.06f) + 0.3f), w * 0.62f, $preset.getBlobs().get(1).m3072unboximpl());
        AnimatedBackground$lambda$7$0$blob(Canvas, w * ((((float) Math.cos(0.7f * a)) * 0.13f) + 0.52f), h * ((((float) Math.sin(1.1f * a)) * 0.05f) + 0.72f), w * 0.74f, $preset.getBlobs().get(2).m3072unboximpl());
        AnimatedBackground$lambda$7$0$blob(Canvas, w * ((((float) Math.cos(1.7f * a)) * 0.06f) + 0.14f), ((((float) Math.sin(a * 0.9f)) * 0.04f) + 0.9f) * h, w * 0.58f, $preset.getBlobs().get(3).m3072unboximpl());
        return Unit.INSTANCE;
    }

    private static final void AnimatedBackground$lambda$7$0$blob(DrawScope $this_Canvas, float cx, float cy, float radius, long color) {
        Brush m3025radialGradientP_VxKs;
        m3025radialGradientP_VxKs = Brush.INSTANCE.m3025radialGradientP_VxKs((List<Color>) CollectionsKt.listOf((Object[]) new Color[]{Color.m3052boximpl(color), Color.m3052boximpl(Color.INSTANCE.m3097getTransparent0d7_KjU())}), (r12 & 2) != 0 ? Offset.INSTANCE.m2833getUnspecifiedF1C5BW0() : Offset.m2810constructorimpl((Float.floatToRawIntBits(cx) << 32) | (Float.floatToRawIntBits(cy) & 4294967295L)), (r12 & 4) != 0 ? Float.POSITIVE_INFINITY : radius, (r12 & 8) != 0 ? TileMode.INSTANCE.m3453getClamp3opZhB0() : 0);
        DrawScope.m3622drawCircleV9BoPsw$default($this_Canvas, m3025radialGradientP_VxKs, radius, Offset.m2810constructorimpl((Float.floatToRawIntBits(cx) << 32) | (Float.floatToRawIntBits(cy) & 4294967295L)), 0.0f, null, null, 0, 120, null);
    }

    private static final float rowLimit(float screenW, float cardW, float margin) {
        return RangesKt.coerceAtLeast(((screenW - cardW) / 2.0f) - margin, 0.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:76:0x02ed, code lost:
    
        if (r7 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0414, code lost:
    
        if (r0 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L117;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0518  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0524  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0556  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x05e2  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x056c  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0528  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x040c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void GlassDialogFrame(final com.kyant.backdrop.Backdrop r54, final boolean r55, final kotlin.jvm.functions.Function0<kotlin.Unit> r56, final kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.ColumnScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r57, androidx.compose.runtime.Composer r58, final int r59) {
        /*
            Method dump skipped, instructions count: 1541
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.db.glassauth.UiKt.GlassDialogFrame(com.kyant.backdrop.Backdrop, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int):void");
    }

    private static final float GlassDialogFrame$lambda$0(State<Float> state) {
        return ((Number) state.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GlassDialogFrame$lambda$3$0$0(State $progress$delegate, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        float s = (GlassDialogFrame$lambda$0($progress$delegate) * 0.08f) + 0.92f;
        graphicsLayer.setScaleX(s);
        graphicsLayer.setScaleY(s);
        graphicsLayer.setAlpha(GlassDialogFrame$lambda$0($progress$delegate));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Shape GlassDialogFrame$lambda$3$1$0() {
        return RoundedCornerShapeKt.m1641RoundedCornerShape0680j_4(C0781Dp.m5779constructorimpl(28));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GlassDialogFrame$lambda$3$2$0(BackdropEffectScope drawBackdrop) {
        Intrinsics.checkNotNullParameter(drawBackdrop, "$this$drawBackdrop");
        ColorFilterKt.vibrancy(drawBackdrop);
        LensKt.lens$default(drawBackdrop, drawBackdrop.mo864toPx0680j_4(C0781Dp.m5779constructorimpl(16.0f)), drawBackdrop.mo864toPx0680j_4(C0781Dp.m5779constructorimpl(26.0f)), false, false, 12, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Highlight GlassDialogFrame$lambda$3$3$0() {
        return Highlight.INSTANCE.getDefault();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.kyant.backdrop.shadow.Shadow GlassDialogFrame$lambda$3$4$0() {
        return new com.kyant.backdrop.shadow.Shadow(C0781Dp.m5779constructorimpl(32.0f), 0L, 0L, 0.0f, 0, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InnerShadow GlassDialogFrame$lambda$3$5$0() {
        return new InnerShadow(C0781Dp.m5779constructorimpl(16.0f), 0L, 0L, 0.0f, 0, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GlassDialogFrame$lambda$3$6$0(boolean $effectsSupported, Palette $p, DrawScope drawBackdrop) {
        long m3060copywmQWz5c;
        long m3060copywmQWz5c2;
        Intrinsics.checkNotNullParameter(drawBackdrop, "$this$drawBackdrop");
        if (!$effectsSupported) {
            m3060copywmQWz5c2 = Color.m3060copywmQWz5c(r2, (r12 & 1) != 0 ? Color.m3064getAlphaimpl(r2) : 0.55f, (r12 & 2) != 0 ? Color.m3068getRedimpl(r2) : 0.0f, (r12 & 4) != 0 ? Color.m3067getGreenimpl(r2) : 0.0f, (r12 & 8) != 0 ? Color.m3065getBlueimpl($p.m6313getFallback0d7_KjU()) : 0.0f);
            DrawScope.m3636drawRectnJ9OG0$default(drawBackdrop, m3060copywmQWz5c2, 0L, 0L, 0.0f, null, null, 0, 126, null);
        } else {
            m3060copywmQWz5c = Color.m3060copywmQWz5c(r0, (r12 & 1) != 0 ? Color.m3064getAlphaimpl(r0) : Color.m3064getAlphaimpl($p.m6314getFilm0d7_KjU()) * 0.3f, (r12 & 2) != 0 ? Color.m3068getRedimpl(r0) : 0.0f, (r12 & 4) != 0 ? Color.m3067getGreenimpl(r0) : 0.0f, (r12 & 8) != 0 ? Color.m3065getBlueimpl($p.m6314getFilm0d7_KjU()) : 0.0f);
            DrawScope.m3636drawRectnJ9OG0$default(drawBackdrop, m3060copywmQWz5c, 0L, 0L, 0.0f, null, null, 0, 126, null);
        }
        return Unit.INSTANCE;
    }

    public static final void GlassSlider(final float value, final ClosedFloatingPointRange<Float> range, final Backdrop backdrop, final Function1<? super Float, Unit> onValueChange, Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
        Function0 function02;
        final Function0 onValueChangeFinished;
        boolean z;
        Function0 onValueChangeFinished2;
        Intrinsics.checkNotNullParameter(range, "range");
        Intrinsics.checkNotNullParameter(backdrop, "backdrop");
        Intrinsics.checkNotNullParameter(onValueChange, "onValueChange");
        Composer $composer2 = $composer.startRestartGroup(-1583691574);
        ComposerKt.sourceInformation($composer2, "C(GlassSlider)N(value,range,backdrop,onValueChange,onValueChangeFinished)744@26196L2,746@26228L7,751@26542L34,752@26594L267,765@26965L3682,761@26867L3780:Ui.kt#uui60x");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(value) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(range) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= ($changed & 512) == 0 ? $composer2.changed(backdrop) : $composer2.changedInstance(backdrop) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(onValueChange) ? 2048 : 1024;
        }
        int i2 = i & 16;
        if (i2 != 0) {
            $dirty |= 24576;
            function02 = function0;
        } else if (($changed & 24576) == 0) {
            function02 = function0;
            $dirty |= $composer2.changedInstance(function02) ? 16384 : 8192;
        } else {
            function02 = function0;
        }
        if ($composer2.shouldExecute(($dirty & 9363) != 9362, $dirty & 1)) {
            if (i2 != 0) {
                ComposerKt.sourceInformationMarkerStart($composer2, -1509174100, "CC(remember):Ui.kt#9igjgp");
                z = false;
                Object rememberedValue = $composer2.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    Object obj = new Function0() { // from class: com.db.glassauth.UiKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit unit;
                            unit = Unit.INSTANCE;
                            return unit;
                        }
                    };
                    $composer2.updateRememberedValue(obj);
                    rememberedValue = obj;
                }
                onValueChangeFinished2 = (Function0) rememberedValue;
                ComposerKt.sourceInformationMarkerEnd($composer2);
            } else {
                z = false;
                onValueChangeFinished2 = function02;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1583691574, $dirty, -1, "com.db.glassauth.GlassSlider (Ui.kt:745)");
            }
            ProvidableCompositionLocal<Palette> providableCompositionLocal = LocalPalette;
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = $composer2.consume(providableCompositionLocal);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Palette p = (Palette) consume;
            Float valueOf = Float.valueOf(range.getEndInclusive().floatValue() - range.getStart().floatValue());
            if (!(valueOf.floatValue() > 0.0f ? true : z)) {
                valueOf = null;
            }
            float span = valueOf != null ? valueOf.floatValue() : 1.0f;
            final float fraction = RangesKt.coerceIn((value - range.getStart().floatValue()) / span, 0.0f, 1.0f);
            final long track = ColorKt.Color(p.isLight() ? 856692259 : 1090519039);
            final long active = ColorKt.Color(p.isLight() ? 4278879487L : 4283210495L);
            ComposerKt.sourceInformationMarkerStart($composer2, -1509162996, "CC(remember):Ui.kt#9igjgp");
            Object rememberedValue2 = $composer2.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                Object mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z), null, 2, null);
                $composer2.updateRememberedValue(mutableStateOf$default);
                rememberedValue2 = mutableStateOf$default;
            }
            final MutableState pressed$delegate = (MutableState) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final State press$delegate = AnimateAsStateKt.animateFloatAsState(GlassSlider$lambda$3(pressed$delegate) ? 1.0f : 0.0f, AnimationSpecKt.spring$default(0.55f, 400.0f, null, 4, null), 0.0f, "glassSliderPress", null, $composer2, 3120, 20);
            final float span2 = span;
            final Function0 onValueChangeFinished3 = onValueChangeFinished2;
            BoxWithConstraintsKt.BoxWithConstraints(SizeKt.m1315height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C0781Dp.m5779constructorimpl(44)), null, false, ComposableLambdaKt.rememberComposableLambda(-224552780, true, new Function3() { // from class: com.db.glassauth.UiKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    Unit GlassSlider$lambda$6;
                    GlassSlider$lambda$6 = UiKt.GlassSlider$lambda$6(fraction, backdrop, press$delegate, span2, onValueChangeFinished3, range, onValueChange, track, active, pressed$delegate, (BoxWithConstraintsScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    return GlassSlider$lambda$6;
                }
            }, $composer2, 54), $composer2, 3078, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            onValueChangeFinished = onValueChangeFinished3;
        } else {
            $composer2.skipToGroupEnd();
            onValueChangeFinished = function02;
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.db.glassauth.UiKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    Unit GlassSlider$lambda$7;
                    GlassSlider$lambda$7 = UiKt.GlassSlider$lambda$7(value, range, backdrop, onValueChange, onValueChangeFinished, $changed, i, (Composer) obj2, ((Integer) obj3).intValue());
                    return GlassSlider$lambda$7;
                }
            });
        }
    }

    private static final boolean GlassSlider$lambda$3(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void GlassSlider$lambda$4(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final float GlassSlider$lambda$5(State<Float> state) {
        return ((Number) state.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:37:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0459  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit GlassSlider$lambda$6(final float r41, com.kyant.backdrop.Backdrop r42, final androidx.compose.runtime.State r43, final float r44, final kotlin.jvm.functions.Function0 r45, final kotlin.ranges.ClosedFloatingPointRange r46, final kotlin.jvm.functions.Function1 r47, long r48, long r50, final androidx.compose.runtime.MutableState r52, androidx.compose.foundation.layout.BoxWithConstraintsScope r53, androidx.compose.runtime.Composer r54, int r55) {
        /*
            Method dump skipped, instructions count: 1127
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.db.glassauth.UiKt.GlassSlider$lambda$6(float, com.kyant.backdrop.Backdrop, androidx.compose.runtime.State, float, kotlin.jvm.functions.Function0, kotlin.ranges.ClosedFloatingPointRange, kotlin.jvm.functions.Function1, long, long, androidx.compose.runtime.MutableState, androidx.compose.foundation.layout.BoxWithConstraintsScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntOffset GlassSlider$lambda$6$1$0(float $widthPx, float $fraction, Density offset) {
        Intrinsics.checkNotNullParameter(offset, "$this$offset");
        return IntOffset.m5898boximpl(IntOffset.m5901constructorimpl((((int) (($widthPx * $fraction) - offset.mo864toPx0680j_4(C0781Dp.m5779constructorimpl(20)))) << 32) | (0 & 4294967295L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GlassSlider$lambda$6$2$0(State $press$delegate, DrawScope rememberBackdrop, Function1 drawBackdrop) {
        Intrinsics.checkNotNullParameter(rememberBackdrop, "$this$rememberBackdrop");
        Intrinsics.checkNotNullParameter(drawBackdrop, "drawBackdrop");
        float sx = MathHelpersKt.lerp(0.6666667f, 1.0f, GlassSlider$lambda$5($press$delegate));
        float sy = MathHelpersKt.lerp(0.0f, 1.0f, GlassSlider$lambda$5($press$delegate));
        long mo3641getCenterF1C5BW0 = rememberBackdrop.mo3641getCenterF1C5BW0();
        DrawContext drawContext = rememberBackdrop.getDrawContext();
        long mo3563getSizeNHjbRc = drawContext.mo3563getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            drawContext.getTransform().mo3570scale0AR0LA0(sx, sy, mo3641getCenterF1C5BW0);
            drawBackdrop.invoke(rememberBackdrop);
            drawContext.getCanvas().restore();
            drawContext.mo3564setSizeuvyYCjk(mo3563getSizeNHjbRc);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            drawContext.getCanvas().restore();
            drawContext.mo3564setSizeuvyYCjk(mo3563getSizeNHjbRc);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Shape GlassSlider$lambda$6$3$0() {
        return new Capsule();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GlassSlider$lambda$6$4$0(State $press$delegate, BackdropEffectScope drawBackdrop) {
        Intrinsics.checkNotNullParameter(drawBackdrop, "$this$drawBackdrop");
        ColorFilterKt.vibrancy(drawBackdrop);
        BlurKt.m6454blur3YTHUZs$default(drawBackdrop, drawBackdrop.mo864toPx0680j_4(C0781Dp.m5779constructorimpl(5.0f - (GlassSlider$lambda$5($press$delegate) * 3.5f))), 0, 2, null);
        LensKt.lens$default(drawBackdrop, drawBackdrop.mo864toPx0680j_4(C0781Dp.m5779constructorimpl(12.0f)), drawBackdrop.mo864toPx0680j_4(C0781Dp.m5779constructorimpl(18.0f)), false, true, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Highlight GlassSlider$lambda$6$5$0() {
        return Highlight.INSTANCE.getDefault();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InnerShadow GlassSlider$lambda$6$7$0(State $press$delegate) {
        return new InnerShadow(C0781Dp.m5779constructorimpl(C0781Dp.m5779constructorimpl(5.0f) * GlassSlider$lambda$5($press$delegate)), 0L, 0L, GlassSlider$lambda$5($press$delegate) * 0.65f, 0, 22, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.kyant.backdrop.shadow.Shadow GlassSlider$lambda$6$6$0() {
        long m3060copywmQWz5c;
        float m5779constructorimpl = C0781Dp.m5779constructorimpl(7.0f);
        m3060copywmQWz5c = Color.m3060copywmQWz5c(r3, (r12 & 1) != 0 ? Color.m3064getAlphaimpl(r3) : 0.22f, (r12 & 2) != 0 ? Color.m3068getRedimpl(r3) : 0.0f, (r12 & 4) != 0 ? Color.m3067getGreenimpl(r3) : 0.0f, (r12 & 8) != 0 ? Color.m3065getBlueimpl(Color.INSTANCE.m3088getBlack0d7_KjU()) : 0.0f);
        return new com.kyant.backdrop.shadow.Shadow(m5779constructorimpl, 0L, m3060copywmQWz5c, 0.0f, 0, 26, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GlassSlider$lambda$6$8$0(State $press$delegate, GraphicsLayerScope drawBackdrop) {
        Intrinsics.checkNotNullParameter(drawBackdrop, "$this$drawBackdrop");
        drawBackdrop.setScaleX((GlassSlider$lambda$5($press$delegate) * 0.16f) + 1.0f);
        drawBackdrop.setScaleY(1.0f - (GlassSlider$lambda$5($press$delegate) * 0.06f));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GlassSlider$lambda$6$9$0(State $press$delegate, DrawScope drawBackdrop) {
        long m3060copywmQWz5c;
        Intrinsics.checkNotNullParameter(drawBackdrop, "$this$drawBackdrop");
        m3060copywmQWz5c = Color.m3060copywmQWz5c(r2, (r12 & 1) != 0 ? Color.m3064getAlphaimpl(r2) : 0.44f - (GlassSlider$lambda$5($press$delegate) * 0.26f), (r12 & 2) != 0 ? Color.m3068getRedimpl(r2) : 0.0f, (r12 & 4) != 0 ? Color.m3067getGreenimpl(r2) : 0.0f, (r12 & 8) != 0 ? Color.m3065getBlueimpl(Color.INSTANCE.m3099getWhite0d7_KjU()) : 0.0f);
        DrawScope.m3636drawRectnJ9OG0$default(drawBackdrop, m3060copywmQWz5c, 0L, 0L, 0.0f, null, null, 0, 126, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean LocalTv$lambda$0() {
        return false;
    }

    public static final ProvidableCompositionLocal<Boolean> getLocalTv() {
        return LocalTv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean LocalResumed$lambda$0() {
        return true;
    }

    public static final ProvidableCompositionLocal<Boolean> getLocalResumed() {
        return LocalResumed;
    }

    public static final Modifier tvRing(Modifier $this$tvRing, final float cornerDp, Composer $composer, int $changed, int i) {
        Intrinsics.checkNotNullParameter($this$tvRing, "<this>");
        $composer.startReplaceGroup(-161907615);
        ComposerKt.sourceInformation($composer, "C(tvRing)N(cornerDp)880@31191L7,881@31231L34,883@31306L25,884@31352L508:Ui.kt#uui60x");
        boolean z = true;
        if ((i & 1) != 0) {
            cornerDp = 18.0f;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-161907615, $changed, -1, "com.db.glassauth.tvRing (Ui.kt:879)");
        }
        ProvidableCompositionLocal<Boolean> providableCompositionLocal = LocalTv;
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object consume = $composer.consume(providableCompositionLocal);
        ComposerKt.sourceInformationMarkerEnd($composer);
        if (!((Boolean) consume).booleanValue()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            $composer.endReplaceGroup();
            return $this$tvRing;
        }
        ComposerKt.sourceInformationMarkerStart($composer, -974391741, "CC(remember):Ui.kt#9igjgp");
        Object rememberedValue = $composer.rememberedValue();
        if (rememberedValue == Composer.INSTANCE.getEmpty()) {
            Object mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
            $composer.updateRememberedValue(mutableStateOf$default);
            rememberedValue = mutableStateOf$default;
        }
        final MutableState focused$delegate = (MutableState) rememberedValue;
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerStart($composer, -974389350, "CC(remember):Ui.kt#9igjgp");
        Object rememberedValue2 = $composer.rememberedValue();
        if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            Object obj = new Function1() { // from class: com.db.glassauth.UiKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    Unit tvRing$lambda$3$0;
                    tvRing$lambda$3$0 = UiKt.tvRing$lambda$3$0(MutableState.this, (FocusState) obj2);
                    return tvRing$lambda$3$0;
                }
            };
            $composer.updateRememberedValue(obj);
            rememberedValue2 = obj;
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        Modifier onFocusChanged = FocusChangedModifierKt.onFocusChanged($this$tvRing, (Function1) rememberedValue2);
        ComposerKt.sourceInformationMarkerStart($composer, -974387395, "CC(remember):Ui.kt#9igjgp");
        if (((($changed & 112) ^ 48) <= 32 || !$composer.changed(cornerDp)) && ($changed & 48) != 32) {
            z = false;
        }
        Object rememberedValue3 = $composer.rememberedValue();
        if (z || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
            Object obj2 = new Function1() { // from class: com.db.glassauth.UiKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    Unit tvRing$lambda$4$0;
                    tvRing$lambda$4$0 = UiKt.tvRing$lambda$4$0(cornerDp, focused$delegate, (DrawScope) obj3);
                    return tvRing$lambda$4$0;
                }
            };
            $composer.updateRememberedValue(obj2);
            rememberedValue3 = obj2;
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        Modifier drawBehind = DrawModifierKt.drawBehind(onFocusChanged, (Function1) rememberedValue3);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return drawBehind;
    }

    private static final boolean tvRing$lambda$1(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void tvRing$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit tvRing$lambda$3$0(MutableState $focused$delegate, FocusState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        tvRing$lambda$2($focused$delegate, it.getHasFocus());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit tvRing$lambda$4$0(float $cornerDp, MutableState $focused$delegate, DrawScope drawBehind) {
        Intrinsics.checkNotNullParameter(drawBehind, "$this$drawBehind");
        if (!tvRing$lambda$1($focused$delegate)) {
            return Unit.INSTANCE;
        }
        float w = drawBehind.mo864toPx0680j_4(C0781Dp.m5779constructorimpl(2));
        long Color = ColorKt.Color(4283210495L);
        long m2810constructorimpl = Offset.m2810constructorimpl((Float.floatToRawIntBits(w / 2.0f) << 32) | (Float.floatToRawIntBits(w / 2.0f) & 4294967295L));
        float intBitsToFloat = Float.intBitsToFloat((int) (drawBehind.mo3642getSizeNHjbRc() >> 32)) - w;
        float intBitsToFloat2 = Float.intBitsToFloat((int) (drawBehind.mo3642getSizeNHjbRc() & 4294967295L)) - w;
        long m2878constructorimpl = Size.m2878constructorimpl((Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L));
        float f = drawBehind.mo864toPx0680j_4(C0781Dp.m5779constructorimpl($cornerDp));
        DrawScope.m3638drawRoundRectuAw5IA$default(drawBehind, Color, m2810constructorimpl, m2878constructorimpl, CornerRadius.m2772constructorimpl((Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f) & 4294967295L)), new Stroke(w, 0.0f, 0, 0, null, 30, null), 0.0f, null, 0, 224, null);
        return Unit.INSTANCE;
    }

    public static final Modifier tvKeys(Modifier $this$tvKeys, final Function0<Unit> onCenter, final Function0<Unit> function0, float cornerDp, Composer $composer, int $changed, int i) {
        Intrinsics.checkNotNullParameter($this$tvKeys, "<this>");
        Intrinsics.checkNotNullParameter(onCenter, "onCenter");
        $composer.startReplaceGroup(-1298537851);
        ComposerKt.sourceInformation($composer, "C(tvKeys)N(onCenter,onMenu,cornerDp)907@32093L7,910@32171L528,928@32709L16:Ui.kt#uui60x");
        if ((i & 2) != 0) {
            function0 = null;
        }
        if ((i & 4) != 0) {
            cornerDp = 18.0f;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1298537851, $changed, -1, "com.db.glassauth.tvKeys (Ui.kt:906)");
        }
        ProvidableCompositionLocal<Boolean> providableCompositionLocal = LocalTv;
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object consume = $composer.consume(providableCompositionLocal);
        ComposerKt.sourceInformationMarkerEnd($composer);
        if (((Boolean) consume).booleanValue()) {
            Modifier focusable$default = FocusableKt.focusable$default($this$tvKeys, false, null, 3, null);
            ComposerKt.sourceInformationMarkerStart($composer, 1940615765, "CC(remember):Ui.kt#9igjgp");
            boolean z = true;
            boolean z2 = ((($changed & 112) ^ 48) > 32 && $composer.changed(onCenter)) || ($changed & 48) == 32;
            if (((($changed & 896) ^ 384) <= 256 || !$composer.changed(function0)) && ($changed & 384) != 256) {
                z = false;
            }
            boolean z3 = z2 | z;
            Object rememberedValue = $composer.rememberedValue();
            if (z3 || rememberedValue == Composer.INSTANCE.getEmpty()) {
                Object obj = (Function1) new Function1<KeyEvent, Boolean>() { // from class: com.db.glassauth.UiKt$tvKeys$1$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Boolean invoke(KeyEvent keyEvent) {
                        return m6380invokeZmokQxo(keyEvent.m4198unboximpl());
                    }

                    /* renamed from: invoke-ZmokQxo, reason: not valid java name */
                    public final Boolean m6380invokeZmokQxo(android.view.KeyEvent event) {
                        Intrinsics.checkNotNullParameter(event, "event");
                        boolean z4 = false;
                        if (!KeyEventType.m4202equalsimpl0(KeyEvent_androidKt.m4210getTypeZmokQxo(event), KeyEventType.INSTANCE.m4207getKeyUpCS__XNY())) {
                            return false;
                        }
                        long m4209getKeyZmokQxo = KeyEvent_androidKt.m4209getKeyZmokQxo(event);
                        if (Key.m3901equalsimpl0(m4209getKeyZmokQxo, Key.INSTANCE.m3973getDirectionCenterEK5gGoQ()) || Key.m3901equalsimpl0(m4209getKeyZmokQxo, Key.INSTANCE.m3987getEnterEK5gGoQ())) {
                            onCenter.invoke();
                            z4 = true;
                        } else if (Key.m3901equalsimpl0(m4209getKeyZmokQxo, Key.INSTANCE.m4047getMenuEK5gGoQ()) && function0 != null) {
                            function0.invoke();
                            z4 = true;
                        }
                        return Boolean.valueOf(z4);
                    }
                };
                $composer.updateRememberedValue(obj);
                rememberedValue = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            Modifier tvRing = tvRing(KeyInputModifierKt.onKeyEvent(focusable$default, (Function1) rememberedValue), cornerDp, $composer, ($changed >> 6) & 112, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            $composer.endReplaceGroup();
            return tvRing;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return $this$tvKeys;
    }

    public static final Modifier tvSeek(Modifier $this$tvSeek, final Function0<Unit> onLeft, final Function0<Unit> onRight, float cornerDp, Composer $composer, int $changed, int i) {
        Intrinsics.checkNotNullParameter($this$tvSeek, "<this>");
        Intrinsics.checkNotNullParameter(onLeft, "onLeft");
        Intrinsics.checkNotNullParameter(onRight, "onRight");
        $composer.startReplaceGroup(237527937);
        ComposerKt.sourceInformation($composer, "C(tvSeek)N(onLeft,onRight,cornerDp)940@32923L7,943@33001L393,957@33404L16:Ui.kt#uui60x");
        if ((i & 4) != 0) {
            cornerDp = 22.0f;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(237527937, $changed, -1, "com.db.glassauth.tvSeek (Ui.kt:939)");
        }
        ProvidableCompositionLocal<Boolean> providableCompositionLocal = LocalTv;
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object consume = $composer.consume(providableCompositionLocal);
        ComposerKt.sourceInformationMarkerEnd($composer);
        if (((Boolean) consume).booleanValue()) {
            Modifier focusable$default = FocusableKt.focusable$default($this$tvSeek, false, null, 3, null);
            ComposerKt.sourceInformationMarkerStart($composer, 631087722, "CC(remember):Ui.kt#9igjgp");
            boolean z = true;
            boolean z2 = ((($changed & 112) ^ 48) > 32 && $composer.changed(onLeft)) || ($changed & 48) == 32;
            if (((($changed & 896) ^ 384) <= 256 || !$composer.changed(onRight)) && ($changed & 384) != 256) {
                z = false;
            }
            boolean z3 = z2 | z;
            Object rememberedValue = $composer.rememberedValue();
            if (z3 || rememberedValue == Composer.INSTANCE.getEmpty()) {
                Object obj = (Function1) new Function1<KeyEvent, Boolean>() { // from class: com.db.glassauth.UiKt$tvSeek$1$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Boolean invoke(KeyEvent keyEvent) {
                        return m6381invokeZmokQxo(keyEvent.m4198unboximpl());
                    }

                    /* renamed from: invoke-ZmokQxo, reason: not valid java name */
                    public final Boolean m6381invokeZmokQxo(android.view.KeyEvent event) {
                        Intrinsics.checkNotNullParameter(event, "event");
                        boolean z4 = false;
                        if (!KeyEventType.m4202equalsimpl0(KeyEvent_androidKt.m4210getTypeZmokQxo(event), KeyEventType.INSTANCE.m4207getKeyUpCS__XNY())) {
                            return false;
                        }
                        long m4209getKeyZmokQxo = KeyEvent_androidKt.m4209getKeyZmokQxo(event);
                        if (Key.m3901equalsimpl0(m4209getKeyZmokQxo, Key.INSTANCE.m3977getDirectionLeftEK5gGoQ())) {
                            onLeft.invoke();
                            z4 = true;
                        } else if (Key.m3901equalsimpl0(m4209getKeyZmokQxo, Key.INSTANCE.m3978getDirectionRightEK5gGoQ())) {
                            onRight.invoke();
                            z4 = true;
                        }
                        return Boolean.valueOf(z4);
                    }
                };
                $composer.updateRememberedValue(obj);
                rememberedValue = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            Modifier tvRing = tvRing(KeyInputModifierKt.onKeyEvent(focusable$default, (Function1) rememberedValue), cornerDp, $composer, ($changed >> 6) & 112, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            $composer.endReplaceGroup();
            return tvRing;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return $this$tvSeek;
    }
}
