package com.db.glassauth;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.view.Window;
import androidx.compose.animation.core.Animatable;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.text.BasicTextKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.graphics.Color;
import androidx.compose.p000ui.graphics.ColorFilter;
import androidx.compose.p000ui.graphics.ColorKt;
import androidx.compose.p000ui.graphics.ColorProducer;
import androidx.compose.p000ui.graphics.GraphicsLayerScope;
import androidx.compose.p000ui.graphics.Shadow;
import androidx.compose.p000ui.graphics.drawscope.DrawStyle;
import androidx.compose.p000ui.graphics.vector.ImageVector;
import androidx.compose.p000ui.graphics.vector.VectorPainter;
import androidx.compose.p000ui.graphics.vector.VectorPainterKt;
import androidx.compose.p000ui.layout.ContentScale;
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
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableLongState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.core.view.PointerIconCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.kyant.backdrop.Backdrop;
import com.kyant.backdrop.backdrops.CombinedBackdropKt;
import com.kyant.backdrop.backdrops.LayerBackdrop;
import com.kyant.backdrop.catalog.components.LiquidBottomTabKt;
import com.kyant.backdrop.catalog.components.LiquidBottomTabsKt;
import com.kyant.backdrop.catalog.components.LiquidButtonKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MainActivity.kt */
@Metadata(m338d1 = {"\u0000`\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0002\u001a\u000f\u0010\f\u001a\u0004\u0018\u00010\r*\u00020\u000eH\u0080\u0010\u001a\u001f\u0010\u000f\u001a\u00020\u0010H\u0003b\u0002\b\u0012b\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015¢\u0006\u0002\u0010\u0011\u001aO\u0010\u0016\u001a\u00020\u0010*\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u001b2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00100\u001dH\u0003b\u0002\b\u0012b\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015¢\u0006\u0002\u0010\u001e\"\u001a\u0010\u0000\u001a\u00020\u0001X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0004\b\u0004\u0010\u0005\"\u001a\u0010\u0006\u001a\u00020\u0007X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u001f²\u0006\n\u0010 \u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\n\u0010!\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\n\u0010\"\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\n\u0010#\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\f\u0010$\u001a\u0004\u0018\u00010\u001bX\u008a\u008e\u0002²\u0006\n\u0010%\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\n\u0010&\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\n\u0010'\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\n\u0010(\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\n\u0010)\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\n\u0010*\u001a\u00020+X\u008a\u008e\u0002²\u0006\n\u0010,\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\n\u0010-\u001a\u00020+X\u008a\u008e\u0002²\u0006\n\u0010.\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\n\u0010/\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\f\u00100\u001a\u0004\u0018\u00010\u001bX\u008a\u008e\u0002²\u0006\u0010\u00101\u001a\b\u0012\u0004\u0012\u00020302X\u008a\u008e\u0002²\u0006\n\u00104\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\f\u00105\u001a\u0004\u0018\u000103X\u008a\u008e\u0002²\u0006\n\u00106\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\n\u00107\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\f\u00108\u001a\u0004\u0018\u000103X\u008a\u008e\u0002²\u0006\f\u00109\u001a\u0004\u0018\u00010\u001bX\u008a\u008e\u0002²\u0006\n\u0010:\u001a\u00020;X\u008a\u008e\u0002²\u0006\n\u0010<\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\n\u0010=\u001a\u00020\u0007X\u008a\u008e\u0002"}, m339d2 = {"pendingTab", "", "getPendingTab", "()I", "setPendingTab", "(I)V", "skipLockOnce", "", "getSkipLockOnce", "()Z", "setSkipLockOnce", "(Z)V", "findActivity", "Landroid/app/Activity;", "Landroid/content/Context;", "AuthApp", "", "(Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "TabItem", "Landroidx/compose/foundation/layout/RowScope;", "index", "selected", "label", "", "onSelect", "Lkotlin/Function1;", "(Landroidx/compose/foundation/layout/RowScope;IILjava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "GlassAuth:app_debug", "tabTarget", "tab", "tabTick", "bgId", "customBg", "lastDarkBg", "hideCodes", "blockShots", "spaced", "groupSize", "glassBlur", "", "glassCorner", "glassOpacity", "unlockOnLaunch", "locked", "lockError", "accounts", "", "Lcom/db/glassauth/Account;", "showAdd", "pendingDelete", "subPage", "showScanner", "addSeed", "scanError", "now", "", "appResumed", "secureActive"}, m340k = 2, m341mv = {2, 4, 0}, m343xi = 48)
/* loaded from: classes3.dex */
public final class MainActivityKt {
    private static int pendingTab;
    private static boolean skipLockOnce;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthApp$lambda$90(int i, Composer composer, int i2) {
        AuthApp(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TabItem$lambda$2(RowScope rowScope, int i, int i2, String str, Function1 function1, int i3, Composer composer, int i4) {
        TabItem(rowScope, i, i2, str, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1));
        return Unit.INSTANCE;
    }

    public static final int getPendingTab() {
        return pendingTab;
    }

    public static final void setPendingTab(int i) {
        pendingTab = i;
    }

    public static final boolean getSkipLockOnce() {
        return skipLockOnce;
    }

    public static final void setSkipLockOnce(boolean z) {
        skipLockOnce = z;
    }

    public static final Activity findActivity(Context $this$findActivity) {
        Intrinsics.checkNotNullParameter($this$findActivity, "<this>");
        while (!($this$findActivity instanceof Activity)) {
            if (!($this$findActivity instanceof ContextWrapper)) {
                return null;
            }
            Context baseContext = ((ContextWrapper) $this$findActivity).getBaseContext();
            Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
            $this$findActivity = baseContext;
        }
        return (Activity) $this$findActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x073b, code lost:
    
        if (r6 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L163;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x07b3, code lost:
    
        if (r15 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L175;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x04ae, code lost:
    
        if (r12 != androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L108;
     */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0733  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0771  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x07ab  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x07fa  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0847  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x08b0  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0966  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0858  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x080d  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x07b7  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0788  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x073f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void AuthApp(androidx.compose.runtime.Composer r57, final int r58) {
        /*
            Method dump skipped, instructions count: 2428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.db.glassauth.MainActivityKt.AuthApp(androidx.compose.runtime.Composer, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int AuthApp$lambda$2(MutableIntState $tabTarget$delegate) {
        return $tabTarget$delegate.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int AuthApp$lambda$5(MutableIntState $tab$delegate) {
        return $tab$delegate.getIntValue();
    }

    private static final int AuthApp$lambda$8(MutableIntState $tabTick$delegate) {
        return $tabTick$delegate.getIntValue();
    }

    private static final int AuthApp$lambda$11(MutableState<Integer> mutableState) {
        return mutableState.getValue().intValue();
    }

    private static final void AuthApp$lambda$12(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    private static final String AuthApp$lambda$14(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final int AuthApp$lambda$17(MutableState<Integer> mutableState) {
        return mutableState.getValue().intValue();
    }

    private static final void AuthApp$lambda$18(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    private static final boolean AuthApp$lambda$20(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void AuthApp$lambda$21(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean AuthApp$lambda$23(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void AuthApp$lambda$24(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean AuthApp$lambda$26(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void AuthApp$lambda$27(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final int AuthApp$lambda$29(MutableState<Integer> mutableState) {
        return mutableState.getValue().intValue();
    }

    private static final void AuthApp$lambda$30(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float AuthApp$lambda$32(MutableState<Float> mutableState) {
        return mutableState.getValue().floatValue();
    }

    private static final void AuthApp$lambda$33(MutableState<Float> mutableState, float f) {
        mutableState.setValue(Float.valueOf(f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int AuthApp$lambda$35(MutableState<Integer> mutableState) {
        return mutableState.getValue().intValue();
    }

    private static final void AuthApp$lambda$36(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float AuthApp$lambda$38(MutableState<Float> mutableState) {
        return mutableState.getValue().floatValue();
    }

    private static final void AuthApp$lambda$39(MutableState<Float> mutableState, float f) {
        mutableState.setValue(Float.valueOf(f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean AuthApp$lambda$41(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void AuthApp$lambda$42(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean AuthApp$lambda$44(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AuthApp$lambda$45(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String AuthApp$lambda$47(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final List<Account> AuthApp$lambda$52(MutableState<List<Account>> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean AuthApp$lambda$55(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void AuthApp$lambda$56(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final Account AuthApp$lambda$58(MutableState<Account> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean AuthApp$lambda$61(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void AuthApp$lambda$62(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean AuthApp$lambda$64(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void AuthApp$lambda$65(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final Account AuthApp$lambda$67(MutableState<Account> mutableState) {
        return mutableState.getValue();
    }

    private static final String AuthApp$lambda$70(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final long AuthApp$lambda$73(MutableLongState $now$delegate) {
        return $now$delegate.getLongValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AuthApp$requestUnlock(MainActivity mainActivity, boolean authAvailable, final MutableState<String> mutableState, final MutableState<Boolean> mutableState2) {
        mutableState.setValue(null);
        if (mainActivity != null && authAvailable) {
            mainActivity.setSuppressNextStart(true);
            BioKt.promptIdentity(mainActivity, LocKt.m334S("s044"), LocKt.m334S("s099"), new Function0() { // from class: com.db.glassauth.MainActivityKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit AuthApp$requestUnlock$lambda$75;
                    AuthApp$requestUnlock$lambda$75 = MainActivityKt.AuthApp$requestUnlock$lambda$75(MutableState.this);
                    return AuthApp$requestUnlock$lambda$75;
                }
            }, new Function1() { // from class: com.db.glassauth.MainActivityKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit AuthApp$requestUnlock$lambda$76;
                    AuthApp$requestUnlock$lambda$76 = MainActivityKt.AuthApp$requestUnlock$lambda$76(MutableState.this, (String) obj);
                    return AuthApp$requestUnlock$lambda$76;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthApp$requestUnlock$lambda$75(MutableState $locked$delegate) {
        AuthApp$lambda$45($locked$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthApp$requestUnlock$lambda$76(MutableState $lockError$delegate, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        $lockError$delegate.setValue(message);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean AuthApp$lambda$80(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void AuthApp$lambda$81(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult AuthApp$lambda$82$0(Context $context, final MutableState $appResumed$delegate, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        ComponentCallbacks2 findActivity = findActivity($context);
        final LifecycleOwner owner = findActivity instanceof LifecycleOwner ? (LifecycleOwner) findActivity : null;
        if (owner != null) {
            final LifecycleEventObserver obs = new LifecycleEventObserver() { // from class: com.db.glassauth.MainActivityKt$$ExternalSyntheticLambda23
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    MainActivityKt.AuthApp$lambda$82$0$1(LifecycleOwner.this, $appResumed$delegate, lifecycleOwner, event);
                }
            };
            owner.getLifecycle().addObserver(obs);
            return new DisposableEffectResult() { // from class: com.db.glassauth.MainActivityKt$AuthApp$lambda$82$0$$inlined$onDispose$2
                @Override // androidx.compose.runtime.DisposableEffectResult
                public void dispose() {
                    LifecycleOwner.this.getLifecycle().removeObserver(obs);
                }
            };
        }
        return new DisposableEffectResult() { // from class: com.db.glassauth.MainActivityKt$AuthApp$lambda$82$0$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AuthApp$lambda$82$0$1(LifecycleOwner $owner, MutableState $appResumed$delegate, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "<unused var>");
        AuthApp$lambda$81($appResumed$delegate, $owner.getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED));
    }

    private static final boolean AuthApp$lambda$85(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void AuthApp$lambda$86(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthApp$lambda$87$0(View $view, boolean $light, MutableState $blockShots$delegate, final MutableState $secureActive$delegate) {
        Context context = $view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Activity activity = findActivity(context);
        if (activity == null) {
            return Unit.INSTANCE;
        }
        final Window window = activity.getWindow();
        if (activity instanceof MainActivity) {
            ((MainActivity) activity).setWantsSecure(AuthApp$lambda$23($blockShots$delegate));
        }
        if (AuthApp$lambda$23($blockShots$delegate)) {
            window.addFlags(8192);
        } else {
            window.clearFlags(8192);
        }
        boolean active = (window.getAttributes().flags & 8192) != 0;
        if (active != AuthApp$lambda$85($secureActive$delegate)) {
            AuthApp$lambda$86($secureActive$delegate, active);
        }
        $view.post(new Runnable() { // from class: com.db.glassauth.MainActivityKt$$ExternalSyntheticLambda49
            @Override // java.lang.Runnable
            public final void run() {
                MainActivityKt.AuthApp$lambda$87$0$0(window, $secureActive$delegate);
            }
        });
        WindowInsetsControllerCompat controller = WindowCompat.getInsetsController(window, $view);
        Intrinsics.checkNotNullExpressionValue(controller, "getInsetsController(...)");
        controller.setAppearanceLightStatusBars($light);
        controller.setAppearanceLightNavigationBars($light);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AuthApp$lambda$87$0$0(Window $window, MutableState $secureActive$delegate) {
        boolean again = ($window.getAttributes().flags & 8192) != 0;
        if (again != AuthApp$lambda$85($secureActive$delegate)) {
            AuthApp$lambda$86($secureActive$delegate, again);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthApp$lambda$88$0() {
        pendingTab = 0;
        skipLockOnce = false;
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0596, code lost:
    
        if (r11 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L107;
     */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0565  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x058e  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x059a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit AuthApp$lambda$89(final boolean r55, final com.kyant.backdrop.backdrops.LayerBackdrop r56, com.db.glassauth.BgPreset r57, boolean r58, final android.content.Context r59, final boolean r60, final com.db.glassauth.MainActivity r61, final androidx.compose.runtime.MutableState r62, final androidx.compose.runtime.MutableState r63, final androidx.compose.runtime.MutableState r64, final androidx.compose.runtime.MutableState r65, final androidx.compose.runtime.MutableState r66, final com.kyant.backdrop.backdrops.LayerBackdrop r67, final androidx.compose.runtime.MutableIntState r68, final androidx.compose.runtime.MutableState r69, final androidx.compose.runtime.MutableState r70, final androidx.compose.runtime.MutableLongState r71, final androidx.compose.runtime.MutableState r72, final androidx.compose.runtime.MutableState r73, final androidx.compose.runtime.MutableState r74, final androidx.compose.runtime.MutableState r75, final androidx.compose.runtime.MutableState r76, final androidx.compose.runtime.MutableState r77, final androidx.compose.runtime.MutableState r78, final androidx.compose.runtime.MutableState r79, final androidx.compose.runtime.MutableState r80, final androidx.compose.runtime.MutableState r81, final androidx.compose.runtime.MutableIntState r82, final androidx.compose.runtime.MutableIntState r83, androidx.compose.runtime.MutableState r84, androidx.compose.runtime.MutableState r85, androidx.compose.runtime.MutableState r86, final androidx.compose.runtime.MutableState r87, androidx.compose.runtime.Composer r88, int r89) {
        /*
            Method dump skipped, instructions count: 1540
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.db.glassauth.MainActivityKt.AuthApp$lambda$89(boolean, com.kyant.backdrop.backdrops.LayerBackdrop, com.db.glassauth.BgPreset, boolean, android.content.Context, boolean, com.db.glassauth.MainActivity, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, com.kyant.backdrop.backdrops.LayerBackdrop, androidx.compose.runtime.MutableIntState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableLongState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableIntState, androidx.compose.runtime.MutableIntState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x05c3, code lost:
    
        if (r9 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0099, code lost:
    
        if (r13 != androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00ea, code lost:
    
        if (r8 != androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x05bb  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x05f6  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x05c7  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x056d  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x053c  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0624  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x067b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x07cc  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x04ae  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x04ef  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x052e  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x055f  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0590  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit AuthApp$lambda$89$0$0(com.kyant.backdrop.backdrops.LayerBackdrop r69, androidx.compose.runtime.MutableIntState r70, final androidx.compose.runtime.MutableState r71, com.kyant.backdrop.backdrops.LayerBackdrop r72, final android.content.Context r73, final com.db.glassauth.MainActivity r74, final androidx.compose.runtime.MutableState r75, final androidx.compose.runtime.MutableLongState r76, final androidx.compose.runtime.MutableState r77, final androidx.compose.runtime.MutableState r78, final androidx.compose.runtime.MutableState r79, final androidx.compose.runtime.MutableState r80, final androidx.compose.runtime.MutableState r81, final androidx.compose.runtime.MutableState r82, final androidx.compose.runtime.MutableState r83, final androidx.compose.runtime.MutableState r84, final androidx.compose.runtime.MutableState r85, androidx.compose.runtime.MutableState r86, final androidx.compose.runtime.MutableState r87, final androidx.compose.runtime.MutableState r88, final androidx.compose.runtime.MutableState r89, final androidx.compose.runtime.MutableState r90, final androidx.compose.runtime.MutableState r91, androidx.compose.runtime.Composer r92, int r93) {
        /*
            Method dump skipped, instructions count: 2022
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.db.glassauth.MainActivityKt.AuthApp$lambda$89$0$0(com.kyant.backdrop.backdrops.LayerBackdrop, androidx.compose.runtime.MutableIntState, androidx.compose.runtime.MutableState, com.kyant.backdrop.backdrops.LayerBackdrop, android.content.Context, com.db.glassauth.MainActivity, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableLongState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthApp$lambda$89$0$0$2$0(Animatable $pageAlpha, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setAlpha(((Number) $pageAlpha.getValue()).floatValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthApp$lambda$89$0$0$3$0$0(Context $context, String code) {
        Intrinsics.checkNotNullParameter(code, "code");
        AccountsPageKt.copyCode($context, code);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthApp$lambda$89$0$0$3$1$0(MutableState $showAdd$delegate) {
        AuthApp$lambda$56($showAdd$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthApp$lambda$89$0$0$3$2$0(MutableState $pendingDelete$delegate, Account it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $pendingDelete$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthApp$lambda$89$0$0$3$4$0(MutableState $subPage$delegate, boolean it) {
        AuthApp$lambda$62($subPage$delegate, it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthApp$lambda$89$0$0$3$3$0(Context $context, MutableState $accounts$delegate, MutableLongState $now$delegate, Account updated) {
        Intrinsics.checkNotNullParameter(updated, "updated");
        Iterable<Account> AuthApp$lambda$52 = AuthApp$lambda$52($accounts$delegate);
        Collection arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(AuthApp$lambda$52, 10));
        for (Account account : AuthApp$lambda$52) {
            if (account.getId() == updated.getId()) {
                account = updated;
            }
            arrayList.add(account);
        }
        $accounts$delegate.setValue((List) arrayList);
        AuthStore.INSTANCE.save($context, AuthApp$lambda$52($accounts$delegate));
        $now$delegate.setLongValue(System.currentTimeMillis());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthApp$lambda$89$0$0$3$5$0(Context $context, MutableState $accounts$delegate, List imported) {
        Intrinsics.checkNotNullParameter(imported, "imported");
        Iterable<Account> AuthApp$lambda$52 = AuthApp$lambda$52($accounts$delegate);
        Collection arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(AuthApp$lambda$52, 10));
        for (Account account : AuthApp$lambda$52) {
            arrayList.add(TuplesKt.m346to(TuplesKt.m346to(account.getIssuer(), account.getAccount()), account.getSecret()));
        }
        Set existing = CollectionsKt.toSet((List) arrayList);
        Collection arrayList2 = new ArrayList();
        for (Object obj : imported) {
            Account account2 = (Account) obj;
            if (!existing.contains(TuplesKt.m346to(TuplesKt.m346to(account2.getIssuer(), account2.getAccount()), account2.getSecret()))) {
                arrayList2.add(obj);
            }
        }
        List fresh = (List) arrayList2;
        $accounts$delegate.setValue(CollectionsKt.plus((Collection) AuthApp$lambda$52($accounts$delegate), (Iterable) fresh));
        AuthStore.INSTANCE.save($context, AuthApp$lambda$52($accounts$delegate));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthApp$lambda$89$0$0$3$9$0(Context $context, MutableState $bgId$delegate, MutableState $lastDarkBg$delegate, int id) {
        AuthApp$lambda$12($bgId$delegate, id);
        Settings.INSTANCE.setBackground($context, id);
        if (!UiKt.presetOf(id).getLight()) {
            AuthApp$lambda$18($lastDarkBg$delegate, id);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthApp$lambda$89$0$0$3$10$0(Context $context, MutableState $customBg$delegate, MutableState $bgId$delegate, String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        $customBg$delegate.setValue(path);
        AuthApp$lambda$12($bgId$delegate, 99);
        Settings.INSTANCE.setBackground($context, 99);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthApp$lambda$89$0$0$3$11$0(Context $context, MutableState $hideCodes$delegate, boolean it) {
        AuthApp$lambda$21($hideCodes$delegate, it);
        Settings.INSTANCE.setHideCodes($context, it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthApp$lambda$89$0$0$3$12$0(Context $context, MutableState $blockShots$delegate, boolean it) {
        AuthApp$lambda$24($blockShots$delegate, it);
        Settings.INSTANCE.setBlockShots($context, it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthApp$lambda$89$0$0$3$13$0(Context $context, MutableState $unlockOnLaunch$delegate, boolean it) {
        AuthApp$lambda$42($unlockOnLaunch$delegate, it);
        Settings.INSTANCE.setUnlockOnLaunch($context, it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthApp$lambda$89$0$0$3$14$0(Context $context, MutableState $spaced$delegate, boolean it) {
        AuthApp$lambda$27($spaced$delegate, it);
        Settings.INSTANCE.setSpacedCodes($context, it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthApp$lambda$89$0$0$3$15$0(Context $context, MutableState $groupSize$delegate, int it) {
        AuthApp$lambda$30($groupSize$delegate, it);
        Settings.INSTANCE.setCodeGroup($context, it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthApp$lambda$89$0$0$3$16$0(Context $context, MainActivity $mainActivity, MutableState $locked$delegate, Lang picked) {
        Intrinsics.checkNotNullParameter(picked, "picked");
        Settings.INSTANCE.setLanguage($context, picked.getCode());
        Loc.INSTANCE.setCurrent(picked);
        pendingTab = 2;
        skipLockOnce = !AuthApp$lambda$44($locked$delegate);
        if ($mainActivity != null) {
            $mainActivity.recreate();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthApp$lambda$89$0$0$3$17$0(MutableState $glassBlur$delegate, float it) {
        AuthApp$lambda$33($glassBlur$delegate, it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthApp$lambda$89$0$0$3$18$0(MutableState $glassCorner$delegate, int it) {
        AuthApp$lambda$36($glassCorner$delegate, it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthApp$lambda$89$0$0$3$19$0(MutableState $glassOpacity$delegate, float it) {
        AuthApp$lambda$39($glassOpacity$delegate, it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthApp$lambda$89$0$0$3$20$0(Context $context, MutableState $glassBlur$delegate, MutableState $glassCorner$delegate, MutableState $glassOpacity$delegate) {
        Settings.INSTANCE.setGlassBlur($context, AuthApp$lambda$32($glassBlur$delegate));
        Settings.INSTANCE.setGlassCorner($context, AuthApp$lambda$35($glassCorner$delegate));
        Settings.INSTANCE.setGlassOpacity($context, AuthApp$lambda$38($glassOpacity$delegate));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthApp$lambda$89$0$0$3$21$0(MutableState $showAdd$delegate) {
        AuthApp$lambda$56($showAdd$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthApp$lambda$89$0$1$0(boolean $light, Context $context, MutableState $lastDarkBg$delegate, MutableState $bgId$delegate) {
        int target = $light ? AuthApp$lambda$17($lastDarkBg$delegate) : 4;
        AuthApp$lambda$12($bgId$delegate, target);
        Settings.INSTANCE.setBackground($context, target);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthApp$lambda$89$0$2(LayerBackdrop $backdrop, LayerBackdrop $pageBackdrop, BoxScope $this_Box, MutableState $subPage$delegate, final MutableIntState $tabTick$delegate, MutableState $glassBlur$delegate, final MutableIntState $tabTarget$delegate, final MutableIntState $tab$delegate, Composer $composer, int $changed) {
        long m3060copywmQWz5c;
        Function0 function0;
        ComposerKt.sourceInformation($composer, "C:MainActivity.kt#uui60x");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1906084663, $changed, -1, "com.db.glassauth.AuthApp.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:454)");
            }
            if (AuthApp$lambda$61($subPage$delegate)) {
                $composer.startReplaceGroup(-404298311);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-405508210);
                ComposerKt.sourceInformation($composer, "461@17904L48,455@17698L13,457@17792L83,475@18573L331,454@17645L1259");
                Backdrop rememberCombinedBackdrop = CombinedBackdropKt.rememberCombinedBackdrop($backdrop, $pageBackdrop, $composer, 0);
                int AuthApp$lambda$8 = AuthApp$lambda$8($tabTick$delegate);
                m3060copywmQWz5c = Color.m3060copywmQWz5c(r13, (r12 & 1) != 0 ? Color.m3064getAlphaimpl(r13) : 0.5f, (r12 & 2) != 0 ? Color.m3068getRedimpl(r13) : 0.0f, (r12 & 4) != 0 ? Color.m3067getGreenimpl(r13) : 0.0f, (r12 & 8) != 0 ? Color.m3065getBlueimpl(Color.INSTANCE.m3099getWhite0d7_KjU()) : 0.0f);
                float AuthApp$lambda$32 = AuthApp$lambda$32($glassBlur$delegate);
                Modifier m1278paddingVpY3zN4 = PaddingKt.m1278paddingVpY3zN4(WindowInsetsPadding_androidKt.navigationBarsPadding($this_Box.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter())), C0781Dp.m5779constructorimpl(18), C0781Dp.m5779constructorimpl(16));
                ComposerKt.sourceInformationMarkerStart($composer, -2091290442, "CC(remember):MainActivity.kt#9igjgp");
                Object rememberedValue = $composer.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    Object obj = new Function0() { // from class: com.db.glassauth.MainActivityKt$$ExternalSyntheticLambda50
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int AuthApp$lambda$2;
                            AuthApp$lambda$2 = MainActivityKt.AuthApp$lambda$2(MutableIntState.this);
                            return Integer.valueOf(AuthApp$lambda$2);
                        }
                    };
                    $composer.updateRememberedValue(obj);
                    rememberedValue = obj;
                }
                Function0 function02 = (Function0) rememberedValue;
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerStart($composer, -2091287364, "CC(remember):MainActivity.kt#9igjgp");
                Object rememberedValue2 = $composer.rememberedValue();
                if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    function0 = function02;
                    Object obj2 = new Function1() { // from class: com.db.glassauth.MainActivityKt$$ExternalSyntheticLambda51
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            Unit AuthApp$lambda$89$0$2$1$0;
                            AuthApp$lambda$89$0$2$1$0 = MainActivityKt.AuthApp$lambda$89$0$2$1$0(MutableIntState.this, $tab$delegate, ((Integer) obj3).intValue());
                            return AuthApp$lambda$89$0$2$1$0;
                        }
                    };
                    $composer.updateRememberedValue(obj2);
                    rememberedValue2 = obj2;
                } else {
                    function0 = function02;
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                LiquidBottomTabsKt.m6427LiquidBottomTabsdJGpISY(function0, (Function1) rememberedValue2, rememberCombinedBackdrop, 4, m1278paddingVpY3zN4, AuthApp$lambda$8, Color.m3052boximpl(m3060copywmQWz5c), AuthApp$lambda$32, 20.0f, true, ComposableLambdaKt.rememberComposableLambda(-1219599163, true, new Function3() { // from class: com.db.glassauth.MainActivityKt$$ExternalSyntheticLambda52
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj3, Object obj4, Object obj5) {
                        Unit AuthApp$lambda$89$0$2$2;
                        AuthApp$lambda$89$0$2$2 = MainActivityKt.AuthApp$lambda$89$0$2$2(MutableIntState.this, $tabTick$delegate, (RowScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                        return AuthApp$lambda$89$0$2$2;
                    }
                }, $composer, 54), $composer, 907545654, 6, 0);
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthApp$lambda$89$0$2$1$0(MutableIntState $tabTarget$delegate, MutableIntState $tab$delegate, int it) {
        $tabTarget$delegate.setIntValue(it);
        $tab$delegate.setIntValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthApp$lambda$89$0$2$2(final MutableIntState $tabTarget$delegate, final MutableIntState $tabTick$delegate, RowScope LiquidBottomTabs, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(LiquidBottomTabs, "$this$LiquidBottomTabs");
        ComposerKt.sourceInformation($composer, "C476@18624L29,476@18591L62,477@18703L29,477@18670L62,478@18782L29,478@18749L62,479@18861L29,479@18828L62:MainActivity.kt#uui60x");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(LiquidBottomTabs) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (!$composer.shouldExecute(($dirty2 & 19) != 18, $dirty2 & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1219599163, $dirty2, -1, "com.db.glassauth.AuthApp.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:476)");
            }
            int AuthApp$lambda$2 = AuthApp$lambda$2($tabTarget$delegate);
            String m334S = LocKt.m334S("s100");
            ComposerKt.sourceInformationMarkerStart($composer, 491277826, "CC(remember):MainActivity.kt#9igjgp");
            Object rememberedValue = $composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                Object obj = new Function1() { // from class: com.db.glassauth.MainActivityKt$$ExternalSyntheticLambda54
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        Unit AuthApp$lambda$89$0$2$2$0$0;
                        AuthApp$lambda$89$0$2$2$0$0 = MainActivityKt.AuthApp$lambda$89$0$2$2$0$0(MutableIntState.this, $tabTick$delegate, ((Integer) obj2).intValue());
                        return AuthApp$lambda$89$0$2$2$0$0;
                    }
                };
                $composer.updateRememberedValue(obj);
                rememberedValue = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            TabItem(LiquidBottomTabs, 0, AuthApp$lambda$2, m334S, (Function1) rememberedValue, $composer, ($dirty2 & 14) | 24624);
            int AuthApp$lambda$22 = AuthApp$lambda$2($tabTarget$delegate);
            String m334S2 = LocKt.m334S("s065");
            ComposerKt.sourceInformationMarkerStart($composer, 491280354, "CC(remember):MainActivity.kt#9igjgp");
            Object rememberedValue2 = $composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                Object obj2 = new Function1() { // from class: com.db.glassauth.MainActivityKt$$ExternalSyntheticLambda55
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        Unit AuthApp$lambda$89$0$2$2$1$0;
                        AuthApp$lambda$89$0$2$2$1$0 = MainActivityKt.AuthApp$lambda$89$0$2$2$1$0(MutableIntState.this, $tabTick$delegate, ((Integer) obj3).intValue());
                        return AuthApp$lambda$89$0$2$2$1$0;
                    }
                };
                $composer.updateRememberedValue(obj2);
                rememberedValue2 = obj2;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            TabItem(LiquidBottomTabs, 1, AuthApp$lambda$22, m334S2, (Function1) rememberedValue2, $composer, ($dirty2 & 14) | 24624);
            int AuthApp$lambda$23 = AuthApp$lambda$2($tabTarget$delegate);
            String m334S3 = LocKt.m334S("s101");
            ComposerKt.sourceInformationMarkerStart($composer, 491282882, "CC(remember):MainActivity.kt#9igjgp");
            Object rememberedValue3 = $composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                Object obj3 = new Function1() { // from class: com.db.glassauth.MainActivityKt$$ExternalSyntheticLambda56
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj4) {
                        Unit AuthApp$lambda$89$0$2$2$2$0;
                        AuthApp$lambda$89$0$2$2$2$0 = MainActivityKt.AuthApp$lambda$89$0$2$2$2$0(MutableIntState.this, $tabTick$delegate, ((Integer) obj4).intValue());
                        return AuthApp$lambda$89$0$2$2$2$0;
                    }
                };
                $composer.updateRememberedValue(obj3);
                rememberedValue3 = obj3;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            TabItem(LiquidBottomTabs, 2, AuthApp$lambda$23, m334S3, (Function1) rememberedValue3, $composer, ($dirty2 & 14) | 24624);
            int AuthApp$lambda$24 = AuthApp$lambda$2($tabTarget$delegate);
            String m334S4 = LocKt.m334S("s102");
            ComposerKt.sourceInformationMarkerStart($composer, 491285410, "CC(remember):MainActivity.kt#9igjgp");
            Object rememberedValue4 = $composer.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                Object obj4 = new Function1() { // from class: com.db.glassauth.MainActivityKt$$ExternalSyntheticLambda57
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj5) {
                        Unit AuthApp$lambda$89$0$2$2$3$0;
                        AuthApp$lambda$89$0$2$2$3$0 = MainActivityKt.AuthApp$lambda$89$0$2$2$3$0(MutableIntState.this, $tabTick$delegate, ((Integer) obj5).intValue());
                        return AuthApp$lambda$89$0$2$2$3$0;
                    }
                };
                $composer.updateRememberedValue(obj4);
                rememberedValue4 = obj4;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            TabItem(LiquidBottomTabs, 3, AuthApp$lambda$24, m334S4, (Function1) rememberedValue4, $composer, ($dirty2 & 14) | 24624);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthApp$lambda$89$0$2$2$0$0(MutableIntState $tabTarget$delegate, MutableIntState $tabTick$delegate, int it) {
        $tabTarget$delegate.setIntValue(it);
        $tabTick$delegate.setIntValue(AuthApp$lambda$8($tabTick$delegate) + 1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthApp$lambda$89$0$2$2$1$0(MutableIntState $tabTarget$delegate, MutableIntState $tabTick$delegate, int it) {
        $tabTarget$delegate.setIntValue(it);
        $tabTick$delegate.setIntValue(AuthApp$lambda$8($tabTick$delegate) + 1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthApp$lambda$89$0$2$2$2$0(MutableIntState $tabTarget$delegate, MutableIntState $tabTick$delegate, int it) {
        $tabTarget$delegate.setIntValue(it);
        $tabTick$delegate.setIntValue(AuthApp$lambda$8($tabTick$delegate) + 1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthApp$lambda$89$0$2$2$3$0(MutableIntState $tabTarget$delegate, MutableIntState $tabTick$delegate, int it) {
        $tabTarget$delegate.setIntValue(it);
        $tabTick$delegate.setIntValue(AuthApp$lambda$8($tabTick$delegate) + 1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthApp$lambda$89$0$3$0(MutableState $showAdd$delegate, MutableState $showScanner$delegate) {
        AuthApp$lambda$56($showAdd$delegate, false);
        AuthApp$lambda$65($showScanner$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthApp$lambda$89$0$4$0(MutableState $showAdd$delegate, MutableState $addSeed$delegate) {
        AuthApp$lambda$56($showAdd$delegate, false);
        $addSeed$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthApp$lambda$89$0$5$0(Context $context, MutableState $accounts$delegate, MutableState $showAdd$delegate, MutableState $addSeed$delegate, Account account) {
        Intrinsics.checkNotNullParameter(account, "account");
        $accounts$delegate.setValue(CollectionsKt.plus((Collection<? extends Account>) AuthApp$lambda$52($accounts$delegate), account));
        AuthStore.INSTANCE.save($context, AuthApp$lambda$52($accounts$delegate));
        AuthApp$lambda$56($showAdd$delegate, false);
        $addSeed$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthApp$lambda$89$0$6$0(MutableState $showScanner$delegate) {
        AuthApp$lambda$65($showScanner$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthApp$lambda$89$0$7$0(MutableState $showScanner$delegate, MutableState $scanError$delegate, MutableState $addSeed$delegate, MutableState $showAdd$delegate, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        Account parsed = DataKt.parseOtpAuth(text, System.currentTimeMillis());
        AuthApp$lambda$65($showScanner$delegate, false);
        if (parsed != null) {
            $addSeed$delegate.setValue(parsed);
            AuthApp$lambda$56($showAdd$delegate, true);
        } else {
            $scanError$delegate.setValue(LocKt.m334S("s103"));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthApp$lambda$89$0$8$0$0(MutableState $scanError$delegate) {
        $scanError$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthApp$lambda$89$0$8$1(String $text, LayerBackdrop $backdrop, final MutableState $scanError$delegate, ColumnScope GlassDialogFrame, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(GlassDialogFrame, "$this$GlassDialogFrame");
        ComposerKt.sourceInformation($composer, "C518@20232L7,519@20260L178,523@20459L29,524@20509L88,525@20618L30,527@20717L20,526@20669L372:MainActivity.kt#uui60x");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1727549973, $changed, -1, "com.db.glassauth.AuthApp.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:518)");
            }
            ProvidableCompositionLocal<Palette> localPalette = UiKt.getLocalPalette();
            ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = $composer.consume(localPalette);
            ComposerKt.sourceInformationMarkerEnd($composer);
            Palette p = (Palette) consume;
            BasicTextKt.m1676BasicTextRWo7tUw(LocKt.m334S("s104"), (Modifier) null, new TextStyle(p.m6317getTitle0d7_KjU(), TextUnitKt.getSp(18), FontWeight.INSTANCE.getSemiBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer, 0, PointerIconCompat.TYPE_ZOOM_IN);
            SpacerKt.Spacer(SizeKt.m1315height3ABfNKs(Modifier.INSTANCE, C0781Dp.m5779constructorimpl(8)), $composer, 6);
            BasicTextKt.m1676BasicTextRWo7tUw($text, (Modifier) null, new TextStyle(p.m6312getBody0d7_KjU(), TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(21), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646140, (DefaultConstructorMarker) null), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer, 0, PointerIconCompat.TYPE_ZOOM_IN);
            SpacerKt.Spacer(SizeKt.m1315height3ABfNKs(Modifier.INSTANCE, C0781Dp.m5779constructorimpl(14)), $composer, 6);
            long Color = ColorKt.Color(4278879487L);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart($composer, 1976836415, "CC(remember):MainActivity.kt#9igjgp");
            Object rememberedValue = $composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                Object obj = new Function0() { // from class: com.db.glassauth.MainActivityKt$$ExternalSyntheticLambda53
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit AuthApp$lambda$89$0$8$1$0$0;
                        AuthApp$lambda$89$0$8$1$0$0 = MainActivityKt.AuthApp$lambda$89$0$8$1$0$0(MutableState.this);
                        return AuthApp$lambda$89$0$8$1$0$0;
                    }
                };
                $composer.updateRememberedValue(obj);
                rememberedValue = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            LiquidButtonKt.m6434LiquidButtonFg7CxbU((Function0) rememberedValue, $backdrop, fillMaxWidth$default, false, Color, 0L, 0.0f, 0.0f, ComposableSingletons$MainActivityKt.INSTANCE.m6279getLambda$1777795904$GlassAuth_app_debug(), $composer, 100688262, 232);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthApp$lambda$89$0$8$1$0$0(MutableState $scanError$delegate) {
        $scanError$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthApp$lambda$89$0$9$0(MutableState $pendingDelete$delegate) {
        $pendingDelete$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthApp$lambda$89$0$10$0(Context $context, MutableState $pendingDelete$delegate, MutableState $accounts$delegate) {
        Account target = AuthApp$lambda$58($pendingDelete$delegate);
        if (target != null) {
            Iterable AuthApp$lambda$52 = AuthApp$lambda$52($accounts$delegate);
            Collection arrayList = new ArrayList();
            for (Object obj : AuthApp$lambda$52) {
                if (!(((Account) obj).getId() == target.getId())) {
                    arrayList.add(obj);
                }
            }
            $accounts$delegate.setValue((List) arrayList);
            AuthStore.INSTANCE.save($context, AuthApp$lambda$52($accounts$delegate));
        }
        $pendingDelete$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthApp$lambda$89$0$11$0(MainActivity $mainActivity, boolean $authAvailable, MutableState $lockError$delegate, MutableState $locked$delegate) {
        AuthApp$requestUnlock($mainActivity, $authAvailable, $lockError$delegate, $locked$delegate);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthApp$lambda$89$0$12$0(MutableState $locked$delegate) {
        AuthApp$lambda$45($locked$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthApp$lambda$89$0$13$0(MainActivity $mainActivity) {
        if ($mainActivity != null) {
            $mainActivity.finish();
        }
        return Unit.INSTANCE;
    }

    private static final void TabItem(final RowScope $this$TabItem, final int index, final int selected, final String label, final Function1<? super Integer, Unit> function1, Composer $composer, final int $changed) {
        RowScope rowScope;
        Composer $composer2 = $composer.startRestartGroup(-499885205);
        ComposerKt.sourceInformation($composer2, "C(TabItem)N(index,selected,label,onSelect)573@22158L7,574@22186L19,574@22207L809,574@22170L846:MainActivity.kt#uui60x");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            rowScope = $this$TabItem;
            $dirty |= $composer2.changed(rowScope) ? 4 : 2;
        } else {
            rowScope = $this$TabItem;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(index) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(selected) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(label) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 16384 : 8192;
        }
        int $dirty2 = $dirty;
        if (!$composer2.shouldExecute(($dirty2 & 9363) != 9362, $dirty2 & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-499885205, $dirty2, -1, "com.db.glassauth.TabItem (MainActivity.kt:572)");
            }
            ProvidableCompositionLocal<Palette> localPalette = UiKt.getLocalPalette();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = $composer2.consume(localPalette);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerStart($composer2, 646660318, "CC(remember):MainActivity.kt#9igjgp");
            boolean z = ((57344 & $dirty2) == 16384) | (($dirty2 & 112) == 32);
            Object rememberedValue = $composer2.rememberedValue();
            if (z || rememberedValue == Composer.INSTANCE.getEmpty()) {
                Object obj = new Function0() { // from class: com.db.glassauth.MainActivityKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit TabItem$lambda$0$0;
                        TabItem$lambda$0$0 = MainActivityKt.TabItem$lambda$0$0(Function1.this, index);
                        return TabItem$lambda$0$0;
                    }
                };
                $composer2.updateRememberedValue(obj);
                rememberedValue = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            LiquidBottomTabKt.LiquidBottomTab(rowScope, (Function0) rememberedValue, null, ComposableLambdaKt.rememberComposableLambda(554831098, true, new Function3() { // from class: com.db.glassauth.MainActivityKt$$ExternalSyntheticLambda33
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    Unit TabItem$lambda$1;
                    TabItem$lambda$1 = MainActivityKt.TabItem$lambda$1(index, selected, label, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    return TabItem$lambda$1;
                }
            }, $composer2, 54), $composer2, ($dirty2 & 14) | 3072, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.db.glassauth.MainActivityKt$$ExternalSyntheticLambda44
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    Unit TabItem$lambda$2;
                    TabItem$lambda$2 = MainActivityKt.TabItem$lambda$2(RowScope.this, index, selected, label, function1, $changed, (Composer) obj2, ((Integer) obj3).intValue());
                    return TabItem$lambda$2;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TabItem$lambda$0$0(Function1 $onSelect, int $index) {
        $onSelect.invoke(Integer.valueOf($index));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TabItem$lambda$1(int $index, int $selected, String $label, ColumnScope LiquidBottomTab, Composer $composer, int $changed) {
        ImageVector person;
        Intrinsics.checkNotNullParameter(LiquidBottomTab, "$this$LiquidBottomTab");
        ComposerKt.sourceInformation($composer, "C582@22457L27,581@22392L403,590@22804L206:MainActivity.kt#uui60x");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(554831098, $changed, -1, "com.db.glassauth.TabItem.<anonymous> (MainActivity.kt:575)");
            }
            switch ($index) {
                case 0:
                    person = TabIcons.INSTANCE.getPerson();
                    break;
                case 1:
                    person = TabIcons.INSTANCE.getShield();
                    break;
                case 2:
                    person = TabIcons.INSTANCE.getGear();
                    break;
                default:
                    person = TabIcons.INSTANCE.getInfo();
                    break;
            }
            ImageVector icon = person;
            ImageKt.Image(VectorPainterKt.rememberVectorPainter(icon, $composer, 0), $label, SizeKt.m1329size3ABfNKs(Modifier.INSTANCE, C0781Dp.m5779constructorimpl(23)), (Alignment) null, (ContentScale) null, 0.0f, ColorFilter.Companion.m3103tintxETnrds$default(ColorFilter.INSTANCE, $selected == $index ? ColorKt.Color(4278879487L) : ColorKt.Color(4282467919L), 0, 2, null), $composer, VectorPainter.$stable | 384, 56);
            BasicTextKt.m1676BasicTextRWo7tUw($label, (Modifier) null, new TextStyle($selected == $index ? ColorKt.Color(4278879487L) : ColorKt.Color(4282467919L), TextUnitKt.getSp(11), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer, 0, PointerIconCompat.TYPE_ZOOM_IN);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
