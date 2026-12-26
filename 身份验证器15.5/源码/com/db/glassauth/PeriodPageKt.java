package com.db.glassauth;

import androidx.autofill.HintConstants;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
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
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.kyant.backdrop.Backdrop;
import com.kyant.backdrop.catalog.components.LiquidButtonKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PeriodPage.kt */
@Metadata(m338d1 = {"\u0000F\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u008c\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072K\u0010\b\u001aG\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00010\tH\u0001b\u0002\b\u0012b\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015¢\u0006\u0002\u0010\u0011\u001aG\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0003b\u0002\b\u0012b\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015¢\u0006\u0002\u0010\u001b¨\u0006\u001c²\u0006\f\u0010\u001d\u001a\u0004\u0018\u00010\u0005X\u008a\u008e\u0002²\u0006\n\u0010\u001e\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010\u000f\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010\u001f\u001a\u00020\nX\u008a\u008e\u0002"}, m339d2 = {"PeriodEditPage", "", "backdrop", "Lcom/kyant/backdrop/Backdrop;", "account", "Lcom/db/glassauth/Account;", "onDismiss", "Lkotlin/Function0;", "onSave", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "period", "", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "digits", "(Lcom/kyant/backdrop/Backdrop;Lcom/db/glassauth/Account;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "StepButton", "label", "modifier", "Landroidx/compose/ui/Modifier;", "onClick", "(Ljava/lang/String;Lcom/kyant/backdrop/Backdrop;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "GlassAuth:app_debug", "shown", "text", "charsDigits"}, m340k = 2, m341mv = {2, 4, 0}, m343xi = 48)
/* loaded from: classes3.dex */
public final class PeriodPageKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PeriodEditPage$lambda$15(Backdrop backdrop, Account account, Function0 function0, Function3 function3, int i, Composer composer, int i2) {
        PeriodEditPage(backdrop, account, function0, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepButton$lambda$1(String str, Backdrop backdrop, Modifier modifier, Function0 function0, int i, int i2, Composer composer, int i3) {
        StepButton(str, backdrop, modifier, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void PeriodEditPage(final Backdrop backdrop, final Account account, final Function0<Unit> onDismiss, final Function3<? super Integer, ? super String, ? super Integer, Unit> onSave, Composer $composer, final int $changed) {
        Composer $composer2;
        int period;
        MutableState shown$delegate;
        String type;
        Palette p;
        int digits;
        Intrinsics.checkNotNullParameter(backdrop, "backdrop");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(onSave, "onSave");
        Composer $composer3 = $composer.startRestartGroup(677513839);
        ComposerKt.sourceInformation($composer3, "C(PeriodEditPage)N(backdrop,account,onDismiss,onSave)46@1755L7,47@1780L43,49@1881L116,52@2014L106,56@2192L158,63@2510L21,64@2573L24,68@2725L11,69@2806L11,70@2824L7869,66@2603L8090:PeriodPage.kt#uui60x");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer3.changed(backdrop) : $composer3.changedInstance(backdrop) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= ($changed & 64) == 0 ? $composer3.changed(account) : $composer3.changedInstance(account) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(onDismiss) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(onSave) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if ($composer3.shouldExecute(($dirty2 & 1171) != 1170, $dirty2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(677513839, $dirty2, -1, "com.db.glassauth.PeriodEditPage (PeriodPage.kt:45)");
            }
            ProvidableCompositionLocal<Palette> localPalette = UiKt.getLocalPalette();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = $composer3.consume(localPalette);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Palette p2 = (Palette) consume;
            ComposerKt.sourceInformationMarkerStart($composer3, -1744222982, "CC(remember):PeriodPage.kt#9igjgp");
            Object rememberedValue = $composer3.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                Object mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(mutableStateOf$default);
                rememberedValue = mutableStateOf$default;
            }
            MutableState shown$delegate2 = (MutableState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            if (account != null) {
                shown$delegate2.setValue(account);
            }
            Account PeriodEditPage$lambda$1 = PeriodEditPage$lambda$1(shown$delegate2);
            Long valueOf = PeriodEditPage$lambda$1 != null ? Long.valueOf(PeriodEditPage$lambda$1.getId()) : null;
            Long valueOf2 = account != null ? Long.valueOf(account.getId()) : null;
            ComposerKt.sourceInformationMarkerStart($composer3, -1744219677, "CC(remember):PeriodPage.kt#9igjgp");
            boolean changed = $composer3.changed(valueOf) | $composer3.changed(valueOf2);
            Object rememberedValue2 = $composer3.rememberedValue();
            if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                if (account != null) {
                    period = account.getPeriod();
                } else {
                    Account PeriodEditPage$lambda$12 = PeriodEditPage$lambda$1(shown$delegate2);
                    period = PeriodEditPage$lambda$12 != null ? PeriodEditPage$lambda$12.getPeriod() : 30;
                }
                shown$delegate = shown$delegate2;
                Object mutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(String.valueOf(period), null, 2, null);
                $composer3.updateRememberedValue(mutableStateOf$default2);
                rememberedValue2 = mutableStateOf$default2;
            } else {
                shown$delegate = shown$delegate2;
            }
            final MutableState text$delegate = (MutableState) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Account PeriodEditPage$lambda$13 = PeriodEditPage$lambda$1(shown$delegate);
            Long valueOf3 = PeriodEditPage$lambda$13 != null ? Long.valueOf(PeriodEditPage$lambda$13.getId()) : null;
            Long valueOf4 = account != null ? Long.valueOf(account.getId()) : null;
            ComposerKt.sourceInformationMarkerStart($composer3, -1744215431, "CC(remember):PeriodPage.kt#9igjgp");
            boolean changed2 = $composer3.changed(valueOf3) | $composer3.changed(valueOf4);
            Object rememberedValue3 = $composer3.rememberedValue();
            if (changed2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                if (account == null || (type = account.getType()) == null) {
                    Account PeriodEditPage$lambda$14 = PeriodEditPage$lambda$1(shown$delegate);
                    type = PeriodEditPage$lambda$14 != null ? PeriodEditPage$lambda$14.getType() : DataKt.TYPE_TOTP;
                }
                String str = type;
                p = p2;
                Object mutableStateOf$default3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(str, null, 2, null);
                $composer3.updateRememberedValue(mutableStateOf$default3);
                rememberedValue3 = mutableStateOf$default3;
            } else {
                p = p2;
            }
            final MutableState type$delegate = (MutableState) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Account PeriodEditPage$lambda$15 = PeriodEditPage$lambda$1(shown$delegate);
            Long valueOf5 = PeriodEditPage$lambda$15 != null ? Long.valueOf(PeriodEditPage$lambda$15.getId()) : null;
            Long valueOf6 = account != null ? Long.valueOf(account.getId()) : null;
            ComposerKt.sourceInformationMarkerStart($composer3, -1744209683, "CC(remember):PeriodPage.kt#9igjgp");
            boolean changed3 = $composer3.changed(valueOf5) | $composer3.changed(valueOf6);
            Object rememberedValue4 = $composer3.rememberedValue();
            if (changed3 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                if (account != null) {
                    digits = account.getDigits();
                } else {
                    Account PeriodEditPage$lambda$16 = PeriodEditPage$lambda$1(shown$delegate);
                    digits = PeriodEditPage$lambda$16 != null ? PeriodEditPage$lambda$16.getDigits() : 8;
                }
                Object mutableStateOf$default4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Integer.valueOf(digits == 16 ? 16 : 8), null, 2, null);
                $composer3.updateRememberedValue(mutableStateOf$default4);
                rememberedValue4 = mutableStateOf$default4;
            }
            final MutableState charsDigits$delegate = (MutableState) rememberedValue4;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Long longOrNull = StringsKt.toLongOrNull(PeriodEditPage$lambda$4(text$delegate));
            final int parsed = longOrNull != null ? (int) RangesKt.coerceIn(longOrNull.longValue(), 1L, AccountsPageKt.getMAX_PERIOD()) : 30;
            final ScrollState scroll = ScrollKt.rememberScrollState(0, $composer3, 0, 1);
            ComposerKt.sourceInformationMarkerStart($composer3, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer3, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object rememberedValue5 = $composer3.rememberedValue();
            if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer3);
                $composer3.updateRememberedValue(rememberedValue5);
            }
            final CoroutineScope scope = (CoroutineScope) rememberedValue5;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            boolean z = account != null;
            EnterTransition fadeIn$default = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(180, 0, null, 6, null), 0.0f, 2, null);
            TweenSpec tween$default = AnimationSpecKt.tween$default(220, 0, null, 6, null);
            ComposerKt.sourceInformationMarkerStart($composer3, -1744192774, "CC(remember):PeriodPage.kt#9igjgp");
            Object rememberedValue6 = $composer3.rememberedValue();
            if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                Object obj = new Function1() { // from class: com.db.glassauth.PeriodPageKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        int PeriodEditPage$lambda$12$0;
                        PeriodEditPage$lambda$12$0 = PeriodPageKt.PeriodEditPage$lambda$12$0(((Integer) obj2).intValue());
                        return Integer.valueOf(PeriodEditPage$lambda$12$0);
                    }
                };
                $composer3.updateRememberedValue(obj);
                rememberedValue6 = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer3);
            EnterTransition plus = fadeIn$default.plus(EnterExitTransitionKt.slideInVertically(tween$default, (Function1) rememberedValue6));
            ExitTransition fadeOut$default = EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(140, 0, null, 6, null), 0.0f, 2, null);
            TweenSpec tween$default2 = AnimationSpecKt.tween$default(180, 0, null, 6, null);
            ComposerKt.sourceInformationMarkerStart($composer3, -1744190182, "CC(remember):PeriodPage.kt#9igjgp");
            Object rememberedValue7 = $composer3.rememberedValue();
            if (rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                Object obj2 = new Function1() { // from class: com.db.glassauth.PeriodPageKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        int PeriodEditPage$lambda$13$0;
                        PeriodEditPage$lambda$13$0 = PeriodPageKt.PeriodEditPage$lambda$13$0(((Integer) obj3).intValue());
                        return Integer.valueOf(PeriodEditPage$lambda$13$0);
                    }
                };
                $composer3.updateRememberedValue(obj2);
                rememberedValue7 = obj2;
            }
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Palette p3 = p;
            final MutableState shown$delegate3 = shown$delegate;
            $composer2 = $composer3;
            AnimatedVisibilityKt.AnimatedVisibility(z, (Modifier) null, plus, fadeOut$default.plus(EnterExitTransitionKt.slideOutVertically(tween$default2, (Function1) rememberedValue7)), (String) null, ComposableLambdaKt.rememberComposableLambda(-1249954153, true, new Function3() { // from class: com.db.glassauth.PeriodPageKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj3, Object obj4, Object obj5) {
                    Unit PeriodEditPage$lambda$142;
                    PeriodEditPage$lambda$142 = PeriodPageKt.PeriodEditPage$lambda$14(ScrollState.this, shown$delegate3, p3, backdrop, text$delegate, scope, onSave, parsed, type$delegate, charsDigits$delegate, onDismiss, (AnimatedVisibilityScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                    return PeriodEditPage$lambda$142;
                }
            }, $composer3, 54), $composer2, 200064, 18);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2 = $composer3;
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.db.glassauth.PeriodPageKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    Unit PeriodEditPage$lambda$152;
                    PeriodEditPage$lambda$152 = PeriodPageKt.PeriodEditPage$lambda$15(Backdrop.this, account, onDismiss, onSave, $changed, (Composer) obj3, ((Integer) obj4).intValue());
                    return PeriodEditPage$lambda$152;
                }
            });
        }
    }

    private static final Account PeriodEditPage$lambda$1(MutableState<Account> mutableState) {
        return mutableState.getValue();
    }

    private static final String PeriodEditPage$lambda$4(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String PeriodEditPage$lambda$7(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final int PeriodEditPage$lambda$10(MutableState<Integer> mutableState) {
        return mutableState.getValue().intValue();
    }

    private static final void PeriodEditPage$lambda$11(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int PeriodEditPage$lambda$12$0(int it) {
        return it / 12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int PeriodEditPage$lambda$13$0(int it) {
        return it / 12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:22:0x019d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit PeriodEditPage$lambda$14(final androidx.compose.foundation.ScrollState r44, androidx.compose.runtime.MutableState r45, final com.db.glassauth.Palette r46, final com.kyant.backdrop.Backdrop r47, final androidx.compose.runtime.MutableState r48, final kotlinx.coroutines.CoroutineScope r49, final kotlin.jvm.functions.Function3 r50, final int r51, final androidx.compose.runtime.MutableState r52, final androidx.compose.runtime.MutableState r53, final kotlin.jvm.functions.Function0 r54, androidx.compose.animation.AnimatedVisibilityScope r55, androidx.compose.runtime.Composer r56, int r57) {
        /*
            Method dump skipped, instructions count: 423
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.db.glassauth.PeriodPageKt.PeriodEditPage$lambda$14(androidx.compose.foundation.ScrollState, androidx.compose.runtime.MutableState, com.db.glassauth.Palette, com.kyant.backdrop.Backdrop, androidx.compose.runtime.MutableState, kotlinx.coroutines.CoroutineScope, kotlin.jvm.functions.Function3, int, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, kotlin.jvm.functions.Function0, androidx.compose.animation.AnimatedVisibilityScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0cd4, code lost:
    
        if (r14 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x08f4, code lost:
    
        if (r6 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L120;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0992  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0a55  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0a61  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0a98  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0b38  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0c0c  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0c49  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0ccc  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0d50  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0cd8  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0aae A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0a67  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0997  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x08f8  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x08c0  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0852  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0959  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x054e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0505  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x044c A[EDGE_INSN: B:43:0x044c->B:44:0x044c BREAK  A[LOOP:0: B:32:0x03ba->B:40:0x042f], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x04f3  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0538  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x05bc  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x068b  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x084f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x08bd  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x08ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit PeriodEditPage$lambda$14$0$0(final com.db.glassauth.Palette r92, final com.kyant.backdrop.Backdrop r93, com.db.glassauth.Account r94, final androidx.compose.runtime.MutableState r95, final kotlinx.coroutines.CoroutineScope r96, final androidx.compose.foundation.ScrollState r97, final kotlin.jvm.functions.Function3 r98, final int r99, final androidx.compose.runtime.MutableState r100, final androidx.compose.runtime.MutableState r101, kotlin.jvm.functions.Function0 r102, androidx.compose.foundation.layout.ColumnScope r103, androidx.compose.runtime.Composer r104, int r105) {
        /*
            Method dump skipped, instructions count: 3427
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.db.glassauth.PeriodPageKt.PeriodEditPage$lambda$14$0$0(com.db.glassauth.Palette, com.kyant.backdrop.Backdrop, com.db.glassauth.Account, androidx.compose.runtime.MutableState, kotlinx.coroutines.CoroutineScope, androidx.compose.foundation.ScrollState, kotlin.jvm.functions.Function3, int, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, kotlin.jvm.functions.Function0, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PeriodEditPage$lambda$14$0$0$0$0(Palette $p, RowScope LiquidButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(LiquidButton, "$this$LiquidButton");
        ComposerKt.sourceInformation($composer, "C89@3511L50:PeriodPage.kt#uui60x");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1893164675, $changed, -1, "com.db.glassauth.PeriodEditPage.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PeriodPage.kt:89)");
            }
            BasicTextKt.m1676BasicTextRWo7tUw("‹ 返回", (Modifier) null, TextStyleCompat.INSTANCE.body($p), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer, 6, PointerIconCompat.TYPE_ZOOM_IN);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PeriodEditPage$lambda$14$0$0$1$0$0$0(String $t, MutableState $type$delegate) {
        $type$delegate.setValue($t);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PeriodEditPage$lambda$14$0$0$2$0$0$0(String $t, MutableState $type$delegate) {
        $type$delegate.setValue($t);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PeriodEditPage$lambda$14$0$0$3$0$0(MutableState $charsDigits$delegate) {
        PeriodEditPage$lambda$11($charsDigits$delegate, 8);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PeriodEditPage$lambda$14$0$0$3$1$0(MutableState $charsDigits$delegate) {
        PeriodEditPage$lambda$11($charsDigits$delegate, 16);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x02e6, code lost:
    
        if (r4 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0492, code lost:
    
        if (r2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x04ef, code lost:
    
        if (r2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L72;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x04e7  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0534  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x04f3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0496  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x02ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit PeriodEditPage$lambda$14$0$0$4(final int r53, com.db.glassauth.Palette r54, com.kyant.backdrop.Backdrop r55, final androidx.compose.runtime.MutableState r56, androidx.compose.foundation.layout.ColumnScope r57, androidx.compose.runtime.Composer r58, int r59) {
        /*
            Method dump skipped, instructions count: 1342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.db.glassauth.PeriodPageKt.PeriodEditPage$lambda$14$0$0$4(int, com.db.glassauth.Palette, com.kyant.backdrop.Backdrop, androidx.compose.runtime.MutableState, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PeriodEditPage$lambda$14$0$0$4$0$0$0(int $parsed, MutableState $text$delegate) {
        $text$delegate.setValue(String.valueOf(RangesKt.coerceAtLeast($parsed - 1, 1)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PeriodEditPage$lambda$14$0$0$4$0$1$0(int $parsed, MutableState $text$delegate) {
        $text$delegate.setValue(String.valueOf(RangesKt.coerceAtMost($parsed + 1, (int) AccountsPageKt.getMAX_PERIOD())));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PeriodEditPage$lambda$14$0$0$4$1$0$0(int $parsed, MutableState $text$delegate) {
        $text$delegate.setValue(String.valueOf(RangesKt.coerceAtLeast($parsed - 5, 1)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PeriodEditPage$lambda$14$0$0$4$1$1$0(int $parsed, MutableState $text$delegate) {
        $text$delegate.setValue(String.valueOf(RangesKt.coerceAtMost($parsed + 5, (int) AccountsPageKt.getMAX_PERIOD())));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PeriodEditPage$lambda$14$0$0$5$0$0$0(int $preset, MutableState $text$delegate) {
        $text$delegate.setValue(String.valueOf($preset));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PeriodEditPage$lambda$14$0$0$6$0(MutableState $text$delegate, String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        String str = input;
        Appendable sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (Character.isDigit(charAt)) {
                sb.append(charAt);
            }
        }
        String sb2 = ((StringBuilder) sb).toString();
        if (!(sb2.length() == 0)) {
            Long v = StringsKt.toLongOrNull(sb2);
            if (v != null && v.longValue() <= AccountsPageKt.getMAX_PERIOD()) {
                $text$delegate.setValue(sb2);
            }
        } else {
            $text$delegate.setValue("");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PeriodEditPage$lambda$14$0$0$7$0(CoroutineScope $scope, ScrollState $scroll, boolean focused) {
        if (focused) {
            BuildersKt__Builders_commonKt.launch$default($scope, null, null, new PeriodPageKt$PeriodEditPage$3$1$1$8$1$1($scroll, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PeriodEditPage$lambda$14$0$0$8$0(Function3 $onSave, int $parsed, MutableState $type$delegate, MutableState $charsDigits$delegate) {
        $onSave.invoke(Integer.valueOf($parsed), PeriodEditPage$lambda$7($type$delegate), Integer.valueOf(Intrinsics.areEqual(PeriodEditPage$lambda$7($type$delegate), DataKt.TYPE_CHARS) ? PeriodEditPage$lambda$10($charsDigits$delegate) : 0));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PeriodEditPage$lambda$14$0$0$9(int $parsed, Palette $p, RowScope LiquidButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(LiquidButton, "$this$LiquidButton");
        ComposerKt.sourceInformation($composer, "C235@10161L182:PeriodPage.kt#uui60x");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-904498143, $changed, -1, "com.db.glassauth.PeriodEditPage.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PeriodPage.kt:235)");
            }
            String format = String.format(LocKt.m334S("s055"), Arrays.copyOf(new Object[]{Integer.valueOf($parsed)}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            BasicTextKt.m1676BasicTextRWo7tUw(format, (Modifier) null, TextStyle.m5254copyp1EtxEg$default(TextStyleCompat.INSTANCE.body($p), Color.INSTANCE.m3099getWhite0d7_KjU(), TextUnitKt.getSp(15), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer, 0, PointerIconCompat.TYPE_ZOOM_IN);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PeriodEditPage$lambda$14$0$0$10(Palette $p, RowScope LiquidButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(LiquidButton, "$this$LiquidButton");
        ComposerKt.sourceInformation($composer, "C245@10569L76:PeriodPage.kt#uui60x");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1504592502, $changed, -1, "com.db.glassauth.PeriodEditPage.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PeriodPage.kt:245)");
            }
            BasicTextKt.m1676BasicTextRWo7tUw(LocKt.m334S("s030"), (Modifier) null, TextStyle.m5254copyp1EtxEg$default(TextStyleCompat.INSTANCE.body($p), 0L, TextUnitKt.getSp(15), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777213, null), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer, 0, PointerIconCompat.TYPE_ZOOM_IN);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final void StepButton(final String label, final Backdrop backdrop, Modifier modifier, final Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        final Modifier modifier3;
        Modifier.Companion modifier4;
        Composer $composer2 = $composer.startRestartGroup(-1700974553);
        ComposerKt.sourceInformation($composer2, "C(StepButton)N(label,backdrop,modifier,onClick)259@10864L7,265@11004L238,260@10876L366:PeriodPage.kt#uui60x");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(label) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= ($changed & 64) == 0 ? $composer2.changed(backdrop) : $composer2.changedInstance(backdrop) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            modifier2 = modifier;
        } else if (($changed & 384) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 256 : 128;
        } else {
            modifier2 = modifier;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        if ($composer2.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
            if (i2 != 0) {
                modifier4 = Modifier.INSTANCE;
            } else {
                modifier4 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1700974553, $dirty, -1, "com.db.glassauth.StepButton (PeriodPage.kt:258)");
            }
            ProvidableCompositionLocal<Palette> localPalette = UiKt.getLocalPalette();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = $composer2.consume(localPalette);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final Palette p = (Palette) consume;
            int i3 = (($dirty >> 9) & 14) | 102236160 | ($dirty & 112) | ($dirty & 896);
            Modifier modifier5 = modifier4;
            LiquidButtonKt.m6434LiquidButtonFg7CxbU(function0, backdrop, modifier5, false, 0L, 0L, C0781Dp.m5779constructorimpl(46), 0.0f, ComposableLambdaKt.rememberComposableLambda(-246656516, true, new Function3() { // from class: com.db.glassauth.PeriodPageKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit StepButton$lambda$0;
                    StepButton$lambda$0 = PeriodPageKt.StepButton$lambda$0(label, p, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return StepButton$lambda$0;
                }
            }, $composer2, 54), $composer2, i3, 184);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier5;
        } else {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.db.glassauth.PeriodPageKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StepButton$lambda$1;
                    StepButton$lambda$1 = PeriodPageKt.StepButton$lambda$1(label, backdrop, modifier3, function0, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                    return StepButton$lambda$1;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepButton$lambda$0(String $label, Palette $p, RowScope LiquidButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(LiquidButton, "$this$LiquidButton");
        ComposerKt.sourceInformation($composer, "C266@11014L222:PeriodPage.kt#uui60x");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-246656516, $changed, -1, "com.db.glassauth.StepButton.<anonymous> (PeriodPage.kt:266)");
            }
            BasicTextKt.m1676BasicTextRWo7tUw($label, (Modifier) null, new TextStyle($p.m6312getBody0d7_KjU(), TextUnitKt.getSp(17), FontWeight.INSTANCE.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer, 0, PointerIconCompat.TYPE_ZOOM_IN);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
