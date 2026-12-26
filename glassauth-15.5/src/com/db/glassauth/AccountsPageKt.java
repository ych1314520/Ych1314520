package com.db.glassauth;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.net.Uri;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.animation.core.Animatable;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.text.BasicTextKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.geometry.CornerRadius;
import androidx.compose.p000ui.geometry.Size;
import androidx.compose.p000ui.graphics.AndroidPath_androidKt;
import androidx.compose.p000ui.graphics.Color;
import androidx.compose.p000ui.graphics.ColorKt;
import androidx.compose.p000ui.graphics.ColorProducer;
import androidx.compose.p000ui.graphics.GraphicsLayerScope;
import androidx.compose.p000ui.graphics.Path;
import androidx.compose.p000ui.graphics.Shadow;
import androidx.compose.p000ui.graphics.StrokeCap;
import androidx.compose.p000ui.graphics.StrokeJoin;
import androidx.compose.p000ui.graphics.drawscope.DrawScope;
import androidx.compose.p000ui.graphics.drawscope.DrawStyle;
import androidx.compose.p000ui.graphics.drawscope.Stroke;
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
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableLongState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.core.view.PointerIconCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.kyant.backdrop.Backdrop;
import com.kyant.backdrop.catalog.components.LiquidButtonKt;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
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

/* compiled from: AccountsPage.kt */
@Metadata(m338d1 = {"\u0000Z\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b=\n\u0002\u0010\u0007\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0000\u001a³\u0001\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\u00162\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\u00142\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\u00142\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00010\u0014H\u0001b\u0002\b\u001bb\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e¢\u0006\u0002\u0010\u001a\u001a\u0085\u0001\u0010\u001f\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00142\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00010\u00162\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\u0014H\u0003b\u0002\b\u001bb\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e¢\u0006\u0002\u0010#\u001a\u0085\u0001\u0010$\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00142\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00010\u00162\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\u0014H\u0003b\u0002\b\u001bb\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e¢\u0006\u0002\u0010#\u001ai\u0010%\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010&\u001a\u00020\u000f2\b\u0010'\u001a\u0004\u0018\u00010\u000b2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00010\u00162\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00010\u00162\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\u0014H\u0001b\u0002\b\u001bb\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e¢\u0006\u0002\u0010+\u001aM\u0010,\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b2\b\u0010 \u001a\u0004\u0018\u00010\u000b2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00010\u00162\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00010\u0016H\u0001b\u0002\b\u001bb\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e¢\u0006\u0002\u0010-\u001a¡\u0001\u0010.\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b2\b\u0010 \u001a\u0004\u0018\u00010\u000b2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00010\u00162\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00010\u00162\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00010\u00162\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00010\u00162\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00010\u00162\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00010\u00162\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00010\u00162\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u00010\u0016H\u0003b\u0002\b\u001bb\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e¢\u0006\u0002\u00106\u001aS\u00107\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b2\b\u0010 \u001a\u0004\u0018\u00010\u000b2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00010\u00162\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0014H\u0003b\u0002\b\u001bb\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e¢\u0006\u0002\u00109\u001a?\u0010:\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b2\b\u0010 \u001a\u0004\u0018\u00010\u000b2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00010\u0016H\u0003b\u0002\b\u001bb\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e¢\u0006\u0002\u0010;\u001a\u0010\u0010<\u001a\u00020\u00052\u0006\u0010=\u001a\u00020\u0005H\u0002\u001a?\u0010>\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b2\b\u0010 \u001a\u0004\u0018\u00010\u000b2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00010\u0016H\u0003b\u0002\b\u001bb\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e¢\u0006\u0002\u0010;\u001a\u0018\u0010B\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010C\u001a\u00020\u0005H\u0000\"\u0014\u0010?\u001a\u00020\rX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b@\u0010A¨\u0006D²\u0006\f\u0010E\u001a\u0004\u0018\u00010\u000bX\u008a\u008e\u0002²\u0006\f\u0010F\u001a\u0004\u0018\u00010\u000bX\u008a\u008e\u0002²\u0006\f\u0010G\u001a\u0004\u0018\u00010\u000bX\u008a\u008e\u0002²\u0006\f\u0010H\u001a\u0004\u0018\u00010\u000bX\u008a\u008e\u0002²\u0006\f\u0010I\u001a\u0004\u0018\u00010\u000bX\u008a\u008e\u0002²\u0006\n\u0010J\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\n\u0010K\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\n\u0010L\u001a\u00020\u0005X\u008a\u0084\u0002²\u0006\n\u0010M\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010N\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010 \u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010=\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010O\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010P\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010Q\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010R\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010S\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010T\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010U\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010V\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\f\u0010W\u001a\u0004\u0018\u00010\u000bX\u008a\u008e\u0002²\u0006\n\u0010X\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\n\u0010Y\u001a\u00020ZX\u008a\u0084\u0002²\u0006\n\u0010C\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\f\u0010W\u001a\u0004\u0018\u00010\u000bX\u008a\u008e\u0002²\u0006\f\u0010W\u001a\u0004\u0018\u00010\u000bX\u008a\u008e\u0002²\u0006\n\u0010[\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\f\u0010U\u001a\u0004\u0018\u00010\u0005X\u008a\u008e\u0002²\u0006\n\u0010K\u001a\u00020\u000fX\u008a\u008e\u0002"}, m339d2 = {"copyCode", "", "context", "Landroid/content/Context;", "code", "", "AccountsPage", "backdrop", "Lcom/kyant/backdrop/Backdrop;", "accounts", "", "Lcom/db/glassauth/Account;", "now", "", "hideCodes", "", "spaced", "groupSize", "", "onCopy", "Lkotlin/Function1;", "onAdd", "Lkotlin/Function0;", "onDeleteRequest", "onEdit", "onSubPage", "(Lcom/kyant/backdrop/Backdrop;Ljava/util/List;JZZILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "AccountCard", "account", "onLongPress", "onAdvance", "(Lcom/kyant/backdrop/Backdrop;Lcom/db/glassauth/Account;JZZILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "AccountCardBody", "AddAccountDialog", "visible", "seed", "onRequestCamera", "onDismiss", "onConfirm", "(Lcom/kyant/backdrop/Backdrop;ZLcom/db/glassauth/Account;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "DeleteDialog", "(Lcom/kyant/backdrop/Backdrop;Lcom/db/glassauth/Account;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "AccountMenuDialog", "onShowQr", "onShowSecret", "onChangePeriod", "onToggleType", "onEditPin", "onResetCounter", "onDelete", "(Lcom/kyant/backdrop/Backdrop;Lcom/db/glassauth/Account;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "PinDialog", "onPick", "(Lcom/kyant/backdrop/Backdrop;Lcom/db/glassauth/Account;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "QrDialog", "(Lcom/kyant/backdrop/Backdrop;Lcom/db/glassauth/Account;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "maskSecret", "secret", "SecretDialog", "MAX_PERIOD", "getMAX_PERIOD", "()J", "copyText", "text", "GlassAuth:app_debug", "menuAccount", "qrAccount", "secretAccount", "pinDraft", "editAccount", "revealed", "copied", "latestCode", "prevStep", "issuer", "digits", "period", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "algorithm", "counter", "pin", "error", "scanning", "shown", "expanded", "arrowAngle", "", "unlocked"}, m340k = 2, m341mv = {2, 4, 0}, m343xi = 48)
/* loaded from: classes3.dex */
public final class AccountsPageKt {
    private static final long MAX_PERIOD = 10000000;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountCard$lambda$0(Backdrop backdrop, Account account, long j, boolean z, boolean z2, int i, Function1 function1, Function0 function0, Function1 function12, int i2, Composer composer, int i3) {
        AccountCard(backdrop, account, j, z, z2, i, function1, function0, function12, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountCardBody$lambda$18(Backdrop backdrop, Account account, long j, boolean z, boolean z2, int i, Function1 function1, Function0 function0, Function1 function12, int i2, Composer composer, int i3) {
        AccountCardBody(backdrop, account, j, z, z2, i, function1, function0, function12, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountMenuDialog$lambda$7(Backdrop backdrop, Account account, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05, Function0 function06, Function0 function07, Function0 function08, int i, Composer composer, int i2) {
        AccountMenuDialog(backdrop, account, function0, function02, function03, function04, function05, function06, function07, function08, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountsPage$lambda$18(Backdrop backdrop, List list, long j, boolean z, boolean z2, int i, Function1 function1, Function0 function0, Function1 function12, Function1 function13, Function1 function14, int i2, int i3, Composer composer, int i4) {
        AccountsPage(backdrop, list, j, z, z2, i, function1, function0, function12, function13, function14, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountsPage$lambda$32(Backdrop backdrop, List list, long j, boolean z, boolean z2, int i, Function1 function1, Function0 function0, Function1 function12, Function1 function13, Function1 function14, int i2, int i3, Composer composer, int i4) {
        AccountsPage(backdrop, list, j, z, z2, i, function1, function0, function12, function13, function14, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddAccountDialog$lambda$36(Backdrop backdrop, boolean z, Account account, Function0 function0, Function0 function02, Function1 function1, int i, Composer composer, int i2) {
        AddAccountDialog(backdrop, z, account, function0, function02, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DeleteDialog$lambda$1(Backdrop backdrop, Account account, Function0 function0, Function0 function02, int i, Composer composer, int i2) {
        DeleteDialog(backdrop, account, function0, function02, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PinDialog$lambda$5(Backdrop backdrop, Account account, Function0 function0, Function1 function1, int i, Composer composer, int i2) {
        PinDialog(backdrop, account, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QrDialog$lambda$4(Backdrop backdrop, Account account, Function0 function0, int i, Composer composer, int i2) {
        QrDialog(backdrop, account, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SecretDialog$lambda$17(Backdrop backdrop, Account account, Function0 function0, int i, Composer composer, int i2) {
        SecretDialog(backdrop, account, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void copyCode(Context context, String code) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(code, "code");
        Object systemService = context.getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ClipboardManager manager = (ClipboardManager) systemService;
        manager.setPrimaryClip(ClipData.newPlainText("otp", code));
    }

    /* JADX WARN: Code restructure failed: missing block: B:126:0x0324, code lost:
    
        if (r6 != androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x04e8, code lost:
    
        if (r11 != androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L199;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x058c, code lost:
    
        if (r2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L236;
     */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0573  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0584  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x05b4  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x061a  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x063a  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0689  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x06c3  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x06eb  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x06d1  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x05b6  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0590  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0575  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void AccountsPage(final com.kyant.backdrop.Backdrop r35, final java.util.List<com.db.glassauth.Account> r36, final long r37, final boolean r39, final boolean r40, final int r41, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r42, final kotlin.jvm.functions.Function0<kotlin.Unit> r43, final kotlin.jvm.functions.Function1<? super com.db.glassauth.Account, kotlin.Unit> r44, final kotlin.jvm.functions.Function1<? super com.db.glassauth.Account, kotlin.Unit> r45, final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r46, androidx.compose.runtime.Composer r47, final int r48, final int r49) {
        /*
            Method dump skipped, instructions count: 1831
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.db.glassauth.AccountsPageKt.AccountsPage(com.kyant.backdrop.Backdrop, java.util.List, long, boolean, boolean, int, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int):void");
    }

    private static final Account AccountsPage$lambda$1(MutableState<Account> mutableState) {
        return mutableState.getValue();
    }

    private static final Account AccountsPage$lambda$4(MutableState<Account> mutableState) {
        return mutableState.getValue();
    }

    private static final Account AccountsPage$lambda$7(MutableState<Account> mutableState) {
        return mutableState.getValue();
    }

    private static final Account AccountsPage$lambda$10(MutableState<Account> mutableState) {
        return mutableState.getValue();
    }

    private static final Account AccountsPage$lambda$13(MutableState<Account> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountsPage$lambda$16$0(MutableState $editAccount$delegate) {
        $editAccount$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountsPage$lambda$17$0(Function1 $onEdit, MutableState $editAccount$delegate, MutableState $pinDraft$delegate, int period, String type, int digits) {
        Account fresh;
        Account fresh2;
        Intrinsics.checkNotNullParameter(type, "type");
        Account fresh3 = AccountsPage$lambda$13($editAccount$delegate);
        $editAccount$delegate.setValue(null);
        if (fresh3 != null) {
            if (Intrinsics.areEqual(fresh3.getType(), type)) {
                fresh = fresh3;
                fresh2 = Account.copy$default(fresh, 0L, null, null, null, (!fresh3.isChars() || digits == 0) ? fresh3.getDigits() : digits, period, null, null, 0L, null, 975, null);
            } else {
                Triple<Integer, Integer, String> defaultsOf = DataKt.defaultsOf(type);
                int d = defaultsOf.component1().intValue();
                String alg = defaultsOf.component3();
                fresh = fresh3;
                fresh2 = Account.copy$default(fresh3, 0L, null, null, null, (!Intrinsics.areEqual(type, DataKt.TYPE_CHARS) || digits == 0) ? d : digits, period, type, alg, Intrinsics.areEqual(type, DataKt.TYPE_HOTP) ? fresh3.getCounter() : 0L, null, 527, null);
            }
            if ((fresh2.isYandex() || fresh2.isMotp()) && StringsKt.isBlank(fresh.getPin()) && !Intrinsics.areEqual(fresh.getType(), fresh2.getType())) {
                $pinDraft$delegate.setValue(fresh2);
            }
            $onEdit.invoke(fresh2);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:33:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x04a9  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x04ec  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x056b  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x04bb  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit AccountsPage$lambda$19(java.util.List r80, final com.kyant.backdrop.Backdrop r81, boolean r82, final kotlin.jvm.functions.Function0 r83, long r84, boolean r86, int r87, kotlin.jvm.functions.Function1 r88, kotlin.jvm.functions.Function1 r89, final androidx.compose.runtime.MutableState r90, androidx.compose.foundation.layout.ColumnScope r91, androidx.compose.runtime.Composer r92, int r93) {
        /*
            Method dump skipped, instructions count: 1754
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.db.glassauth.AccountsPageKt.AccountsPage$lambda$19(java.util.List, com.kyant.backdrop.Backdrop, boolean, kotlin.jvm.functions.Function0, long, boolean, int, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.MutableState, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountsPage$lambda$19$0(Function0 $onAdd, Backdrop $backdrop, ColumnScope GlassCard, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(GlassCard, "$this$GlassCard");
        ComposerKt.sourceInformation($composer, "C163@6752L11,163@6723L41,164@6781L29,167@6897L14,165@6827L102,169@6946L30,170@6993L399:AccountsPage.kt#uui60x");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-525282503, $changed, -1, "com.db.glassauth.AccountsPage.<anonymous>.<anonymous> (AccountsPage.kt:163)");
            }
            BasicTextKt.m1676BasicTextRWo7tUw(LocKt.m334S("s003"), (Modifier) null, UiKt.bodyStyle($composer, 0), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer, 0, PointerIconCompat.TYPE_ZOOM_IN);
            SpacerKt.Spacer(SizeKt.m1315height3ABfNKs(Modifier.INSTANCE, C0781Dp.m5779constructorimpl(6)), $composer, 6);
            BasicTextKt.m1676BasicTextRWo7tUw(LocKt.m334S("s004"), (Modifier) null, UiKt.captionStyle($composer, 0), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer, 0, PointerIconCompat.TYPE_ZOOM_IN);
            SpacerKt.Spacer(SizeKt.m1315height3ABfNKs(Modifier.INSTANCE, C0781Dp.m5779constructorimpl(14)), $composer, 6);
            LiquidButtonKt.m6434LiquidButtonFg7CxbU($onAdd, $backdrop, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, ColorKt.Color(4278879487L), 0L, 0.0f, 0.0f, ComposableSingletons$AccountsPageKt.INSTANCE.m6270getLambda$2131438780$GlassAuth_app_debug(), $composer, 100688256, 232);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountsPage$lambda$19$1$0$0$0$0(Account $account, MutableState $menuAccount$delegate) {
        $menuAccount$delegate.setValue($account);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountsPage$lambda$19$1$1$0$0$0(Account $account, MutableState $menuAccount$delegate) {
        $menuAccount$delegate.setValue($account);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountsPage$lambda$19$2$0$0(Account $account, MutableState $menuAccount$delegate) {
        $menuAccount$delegate.setValue($account);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountsPage$lambda$20$0(MutableState $menuAccount$delegate) {
        $menuAccount$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountsPage$lambda$21$0(MutableState $menuAccount$delegate, MutableState $qrAccount$delegate) {
        $qrAccount$delegate.setValue(AccountsPage$lambda$1($menuAccount$delegate));
        $menuAccount$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountsPage$lambda$22$0(MutableState $menuAccount$delegate, MutableState $secretAccount$delegate) {
        $secretAccount$delegate.setValue(AccountsPage$lambda$1($menuAccount$delegate));
        $menuAccount$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountsPage$lambda$23$0(MutableState $menuAccount$delegate, MutableState $editAccount$delegate) {
        Account target = AccountsPage$lambda$1($menuAccount$delegate);
        $menuAccount$delegate.setValue(null);
        if (target != null) {
            $editAccount$delegate.setValue(target);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountsPage$lambda$27$0(Function1 $onDeleteRequest, MutableState $menuAccount$delegate) {
        Account target = AccountsPage$lambda$1($menuAccount$delegate);
        $menuAccount$delegate.setValue(null);
        if (target != null) {
            $onDeleteRequest.invoke(target);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountsPage$lambda$24$0(List $accounts, Function1 $onEdit, MutableState $menuAccount$delegate) {
        Account AccountsPage$lambda$1 = AccountsPage$lambda$1($menuAccount$delegate);
        Object obj = null;
        Long id = AccountsPage$lambda$1 != null ? Long.valueOf(AccountsPage$lambda$1.getId()) : null;
        $menuAccount$delegate.setValue(null);
        Iterator it = $accounts.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (id != null && ((Account) next).getId() == id.longValue()) {
                obj = next;
                break;
            }
        }
        Account fresh = (Account) obj;
        if (fresh != null) {
            Triple<Integer, Integer, String> defaultsOf = DataKt.defaultsOf(fresh.isSteam() ? DataKt.TYPE_TOTP : DataKt.TYPE_STEAM);
            int d = defaultsOf.component1().intValue();
            int per = defaultsOf.component2().intValue();
            String alg = defaultsOf.component3();
            $onEdit.invoke(Account.copy$default(fresh, 0L, null, null, null, d, per, fresh.isSteam() ? DataKt.TYPE_TOTP : DataKt.TYPE_STEAM, alg, 0L, null, 527, null));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountsPage$lambda$25$0(List $accounts, MutableState $menuAccount$delegate, MutableState $pinDraft$delegate) {
        Object obj;
        Iterator it = $accounts.iterator();
        while (true) {
            if (it.hasNext()) {
                obj = it.next();
                Account account = (Account) obj;
                Account AccountsPage$lambda$1 = AccountsPage$lambda$1($menuAccount$delegate);
                boolean z = false;
                if (AccountsPage$lambda$1 != null && account.getId() == AccountsPage$lambda$1.getId()) {
                    z = true;
                }
                if (z) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        $pinDraft$delegate.setValue((Account) obj);
        $menuAccount$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountsPage$lambda$26$0(List $accounts, Function1 $onEdit, MutableState $menuAccount$delegate) {
        Account AccountsPage$lambda$1 = AccountsPage$lambda$1($menuAccount$delegate);
        Object obj = null;
        Long id = AccountsPage$lambda$1 != null ? Long.valueOf(AccountsPage$lambda$1.getId()) : null;
        $menuAccount$delegate.setValue(null);
        Iterator it = $accounts.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (id != null && ((Account) next).getId() == id.longValue()) {
                obj = next;
                break;
            }
        }
        Account fresh = (Account) obj;
        if (fresh != null) {
            $onEdit.invoke(Account.copy$default(fresh, 0L, null, null, null, 0, 0, null, null, 0L, null, 767, null));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountsPage$lambda$28$0(MutableState $pinDraft$delegate) {
        $pinDraft$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountsPage$lambda$29$0(Function1 $onEdit, MutableState $pinDraft$delegate, String pin) {
        Intrinsics.checkNotNullParameter(pin, "pin");
        Account target = AccountsPage$lambda$10($pinDraft$delegate);
        $pinDraft$delegate.setValue(null);
        if (target != null) {
            $onEdit.invoke(Account.copy$default(target, 0L, null, null, null, 0, 0, null, null, 0L, pin, 511, null));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountsPage$lambda$30$0(MutableState $secretAccount$delegate) {
        $secretAccount$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountsPage$lambda$31$0(MutableState $qrAccount$delegate) {
        $qrAccount$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    private static final void AccountCard(final Backdrop backdrop, final Account account, final long now, final boolean hideCodes, final boolean spaced, final int groupSize, final Function1<? super String, Unit> function1, final Function0<Unit> function0, final Function1<? super Account, Unit> function12, Composer $composer, final int $changed) {
        long j;
        boolean z;
        boolean z2;
        int i;
        Function1<? super String, Unit> function13;
        Function0<Unit> function02;
        Function1<? super Account, Unit> function14;
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(-1557212541);
        ComposerKt.sourceInformation($composer3, "C(AccountCard)N(backdrop,account,now,hideCodes,spaced,groupSize,onCopy,onLongPress,onAdvance):AccountsPage.kt#uui60x");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer3.changed(backdrop) : $composer3.changedInstance(backdrop) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= ($changed & 64) == 0 ? $composer3.changed(account) : $composer3.changedInstance(account) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            j = now;
            $dirty |= $composer3.changed(j) ? 256 : 128;
        } else {
            j = now;
        }
        if (($changed & 3072) == 0) {
            z = hideCodes;
            $dirty |= $composer3.changed(z) ? 2048 : 1024;
        } else {
            z = hideCodes;
        }
        if (($changed & 24576) == 0) {
            z2 = spaced;
            $dirty |= $composer3.changed(z2) ? 16384 : 8192;
        } else {
            z2 = spaced;
        }
        if ((196608 & $changed) == 0) {
            i = groupSize;
            $dirty |= $composer3.changed(i) ? 131072 : 65536;
        } else {
            i = groupSize;
        }
        if ((1572864 & $changed) == 0) {
            function13 = function1;
            $dirty |= $composer3.changedInstance(function13) ? 1048576 : 524288;
        } else {
            function13 = function1;
        }
        if ((12582912 & $changed) == 0) {
            function02 = function0;
            $dirty |= $composer3.changedInstance(function02) ? 8388608 : 4194304;
        } else {
            function02 = function0;
        }
        if ((100663296 & $changed) == 0) {
            function14 = function12;
            $dirty |= $composer3.changedInstance(function14) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
        } else {
            function14 = function12;
        }
        int $dirty2 = $dirty;
        if (!$composer3.shouldExecute((38347923 & $dirty2) != 38347922, $dirty2 & 1)) {
            $composer2 = $composer3;
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1557212541, $dirty2, -1, "com.db.glassauth.AccountCard (AccountsPage.kt:339)");
            }
            $composer3.startMovableGroup(-1832620782, $composer3.joinKey($composer3.joinKey($composer3.joinKey($composer3.joinKey($composer3.joinKey($composer3.joinKey(Long.valueOf(account.getId()), account.getType()), Integer.valueOf(account.getDigits())), account.getAlgorithm()), Integer.valueOf(account.getPeriod())), Long.valueOf(account.getCounter())), account.getPin()));
            ComposerKt.sourceInformation($composer3, "347@12896L314");
            boolean z3 = z2;
            AccountCardBody(backdrop, account, j, z, z3, i, function13, function02, function14, $composer3, ($dirty2 & 14) | (Account.$stable << 3) | ($dirty2 & 112) | ($dirty2 & 896) | ($dirty2 & 7168) | (57344 & $dirty2) | (458752 & $dirty2) | (3670016 & $dirty2) | (29360128 & $dirty2) | (234881024 & $dirty2));
            $composer2 = $composer3;
            $composer2.endMovableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.db.glassauth.AccountsPageKt$$ExternalSyntheticLambda66
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AccountCard$lambda$0;
                    AccountCard$lambda$0 = AccountsPageKt.AccountCard$lambda$0(Backdrop.this, account, now, hideCodes, spaced, groupSize, function1, function0, function12, $changed, (Composer) obj, ((Integer) obj2).intValue());
                    return AccountCard$lambda$0;
                }
            });
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:134:0x03e7, code lost:
    
        if (r6 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L166;
     */
    /* JADX WARN: Removed duplicated region for block: B:133:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x05df  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x04f8  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0501  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void AccountCardBody(final com.kyant.backdrop.Backdrop r46, final com.db.glassauth.Account r47, final long r48, final boolean r50, final boolean r51, final int r52, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r53, final kotlin.jvm.functions.Function0<kotlin.Unit> r54, final kotlin.jvm.functions.Function1<? super com.db.glassauth.Account, kotlin.Unit> r55, androidx.compose.runtime.Composer r56, final int r57) {
        /*
            Method dump skipped, instructions count: 1549
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.db.glassauth.AccountsPageKt.AccountCardBody(com.kyant.backdrop.Backdrop, com.db.glassauth.Account, long, boolean, boolean, int, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean AccountCardBody$lambda$1(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AccountCardBody$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean AccountCardBody$lambda$4(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AccountCardBody$lambda$5(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String AccountCardBody$lambda$9(State<String> state) {
        return (String) state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long AccountCardBody$lambda$12(MutableLongState $prevStep$delegate) {
        return $prevStep$delegate.getLongValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0b04, code lost:
    
        if (r2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L176;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0a5c  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0a73  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0a9f  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0afc  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0bc2  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0da3  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0e8c  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0db1  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0df9  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0b08  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0ab0  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0ab3  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0aac  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0a7a  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0a66  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0a57  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x09fd A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x09b4  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0795  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0736  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x071b  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0524  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0425 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0522  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0527  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x072d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0789  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x087b  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x08d6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x090e  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x09a2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x09ae  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x09e7  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0a50  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit AccountCardBody$lambda$17(boolean r113, kotlin.jvm.functions.Function0 r114, kotlin.jvm.functions.Function1 r115, androidx.compose.runtime.State r116, final com.db.glassauth.Account r117, final com.db.glassauth.Palette r118, int r119, final androidx.compose.runtime.MutableFloatState r120, final androidx.compose.runtime.MutableState r121, final androidx.compose.runtime.MutableState r122, boolean r123, java.lang.String r124, final androidx.compose.animation.core.Animatable r125, com.kyant.backdrop.Backdrop r126, final android.content.Context r127, final kotlin.jvm.functions.Function1 r128, androidx.compose.foundation.layout.ColumnScope r129, androidx.compose.runtime.Composer r130, int r131) {
        /*
            Method dump skipped, instructions count: 3743
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.db.glassauth.AccountsPageKt.AccountCardBody$lambda$17(boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.State, com.db.glassauth.Account, com.db.glassauth.Palette, int, androidx.compose.runtime.MutableFloatState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, boolean, java.lang.String, androidx.compose.animation.core.Animatable, com.kyant.backdrop.Backdrop, android.content.Context, kotlin.jvm.functions.Function1, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountCardBody$lambda$17$2$0(boolean $masked, Function1 $onCopy, MutableState $revealed$delegate, State $latestCode$delegate, MutableState $copied$delegate) {
        if ($masked) {
            AccountCardBody$lambda$2($revealed$delegate, true);
        } else {
            $onCopy.invoke(AccountCardBody$lambda$9($latestCode$delegate));
            AccountCardBody$lambda$5($copied$delegate, true);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountCardBody$lambda$17$3$0(Function0 $onLongPress) {
        $onLongPress.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountCardBody$lambda$17$4$0$0(Animatable $blink, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setAlpha(((Number) $blink.getValue()).floatValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountCardBody$lambda$17$5$0$0(Context $hapticContext, Function1 $onAdvance, Account $account) {
        Haptics.INSTANCE.tick($hapticContext);
        $onAdvance.invoke(Account.copy$default($account, 0L, null, null, null, 0, 0, null, null, $account.getCounter() + 1, null, 767, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountCardBody$lambda$17$6$0(Palette $p, int $remaining, MutableFloatState $progress, DrawScope Canvas) {
        long fill;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        long track = ColorKt.Color($p.isLight() ? 336598563 : 587202559);
        float intBitsToFloat = Float.intBitsToFloat((int) (Canvas.mo3642getSizeNHjbRc() & 4294967295L)) / 2.0f;
        DrawScope.m3638drawRoundRectuAw5IA$default(Canvas, track, 0L, 0L, CornerRadius.m2772constructorimpl((Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat) & 4294967295L)), null, 0.0f, null, 0, 246, null);
        if ($remaining <= 5) {
            fill = ColorKt.Color(4294929259L);
        } else {
            fill = $p.isLight() ? ColorKt.Color(4278879487L) : ColorKt.Color(4283210495L);
        }
        float w = Float.intBitsToFloat((int) (Canvas.mo3642getSizeNHjbRc() >> 32)) * RangesKt.coerceIn($progress.getFloatValue(), 0.0f, 1.0f);
        if (w > 0.0f) {
            long m2878constructorimpl = Size.m2878constructorimpl((Float.floatToRawIntBits(w) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo3642getSizeNHjbRc() & 4294967295L))) & 4294967295L));
            float intBitsToFloat2 = Float.intBitsToFloat((int) (Canvas.mo3642getSizeNHjbRc() & 4294967295L)) / 2.0f;
            DrawScope.m3638drawRoundRectuAw5IA$default(Canvas, fill, 0L, m2878constructorimpl, CornerRadius.m2772constructorimpl((Float.floatToRawIntBits(intBitsToFloat2) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L)), null, 0.0f, null, 0, 242, null);
        }
        return Unit.INSTANCE;
    }

    public static final void AddAccountDialog(final Backdrop backdrop, final boolean visible, final Account seed, final Function0<Unit> onRequestCamera, final Function0<Unit> onDismiss, final Function1<? super Account, Unit> onConfirm, Composer $composer, final int $changed) {
        boolean z;
        Composer $composer2;
        CoroutineScope scope;
        Composer $composer3;
        int $dirty;
        String str;
        MutableState counter$delegate;
        MutableState counter$delegate2;
        MutableState pin$delegate;
        Context context;
        MutableState error$delegate;
        MutableState period$delegate;
        MutableState period$delegate2;
        Account account;
        final MutableState digits$delegate;
        final MutableState secret$delegate;
        final Context context2;
        Intrinsics.checkNotNullParameter(backdrop, "backdrop");
        Intrinsics.checkNotNullParameter(onRequestCamera, "onRequestCamera");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
        Composer $composer4 = $composer.startRestartGroup(-958367778);
        ComposerKt.sourceInformation($composer4, "C(AddAccountDialog)N(backdrop,visible,seed,onRequestCamera,onDismiss,onConfirm)671@24663L7,672@24689L31,673@24740L31,674@24790L31,675@24840L30,676@24889L31,677@24937L38,678@24997L37,679@25054L32,680@25102L31,681@25151L31,682@25199L24,683@25244L34,685@25314L615,685@25284L645,702@26023L1004,702@25951L1076,731@27080L8859,731@27033L8906:AccountsPage.kt#uui60x");
        int $dirty2 = $changed;
        if (($changed & 6) == 0) {
            $dirty2 |= ($changed & 8) == 0 ? $composer4.changed(backdrop) : $composer4.changedInstance(backdrop) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            z = visible;
            $dirty2 |= $composer4.changed(z) ? 32 : 16;
        } else {
            z = visible;
        }
        if (($changed & 384) == 0) {
            $dirty2 |= ($changed & 512) == 0 ? $composer4.changed(seed) : $composer4.changedInstance(seed) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty2 |= $composer4.changedInstance(onRequestCamera) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty2 |= $composer4.changedInstance(onDismiss) ? 16384 : 8192;
        }
        if ((196608 & $changed) == 0) {
            $dirty2 |= $composer4.changedInstance(onConfirm) ? 131072 : 65536;
        }
        if ($composer4.shouldExecute((74899 & $dirty2) != 74898, $dirty2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-958367778, $dirty2, -1, "com.db.glassauth.AddAccountDialog (AccountsPage.kt:670)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer4, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = $composer4.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            Context context3 = (Context) consume;
            ComposerKt.sourceInformationMarkerStart($composer4, -1868425539, "CC(remember):AccountsPage.kt#9igjgp");
            Object rememberedValue = $composer4.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                Object mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer4.updateRememberedValue(mutableStateOf$default);
                rememberedValue = mutableStateOf$default;
            }
            final MutableState issuer$delegate = (MutableState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerStart($composer4, -1868423907, "CC(remember):AccountsPage.kt#9igjgp");
            Object rememberedValue2 = $composer4.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                Object mutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer4.updateRememberedValue(mutableStateOf$default2);
                rememberedValue2 = mutableStateOf$default2;
            }
            final MutableState account$delegate = (MutableState) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerStart($composer4, -1868422307, "CC(remember):AccountsPage.kt#9igjgp");
            Object rememberedValue3 = $composer4.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                Object mutableStateOf$default3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer4.updateRememberedValue(mutableStateOf$default3);
                rememberedValue3 = mutableStateOf$default3;
            }
            MutableState secret$delegate2 = (MutableState) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerStart($composer4, -1868420708, "CC(remember):AccountsPage.kt#9igjgp");
            Object rememberedValue4 = $composer4.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                Object mutableStateOf$default4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(6, null, 2, null);
                $composer4.updateRememberedValue(mutableStateOf$default4);
                rememberedValue4 = mutableStateOf$default4;
            }
            MutableState digits$delegate2 = (MutableState) rememberedValue4;
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerStart($composer4, -1868419139, "CC(remember):AccountsPage.kt#9igjgp");
            Object rememberedValue5 = $composer4.rememberedValue();
            if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                Object mutableStateOf$default5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(30, null, 2, null);
                $composer4.updateRememberedValue(mutableStateOf$default5);
                rememberedValue5 = mutableStateOf$default5;
            }
            MutableState period$delegate3 = (MutableState) rememberedValue5;
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerStart($composer4, -1868417596, "CC(remember):AccountsPage.kt#9igjgp");
            Object rememberedValue6 = $composer4.rememberedValue();
            if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                Object mutableStateOf$default6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(DataKt.TYPE_TOTP, null, 2, null);
                $composer4.updateRememberedValue(mutableStateOf$default6);
                rememberedValue6 = mutableStateOf$default6;
            }
            final MutableState type$delegate = (MutableState) rememberedValue6;
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerStart($composer4, -1868415677, "CC(remember):AccountsPage.kt#9igjgp");
            Object rememberedValue7 = $composer4.rememberedValue();
            if (rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                Object mutableStateOf$default7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(DataKt.ALG_SHA1, null, 2, null);
                $composer4.updateRememberedValue(mutableStateOf$default7);
                rememberedValue7 = mutableStateOf$default7;
            }
            MutableState algorithm$delegate = (MutableState) rememberedValue7;
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerStart($composer4, -1868413858, "CC(remember):AccountsPage.kt#9igjgp");
            Object rememberedValue8 = $composer4.rememberedValue();
            if (rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                Object mutableStateOf$default8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("0", null, 2, null);
                $composer4.updateRememberedValue(mutableStateOf$default8);
                rememberedValue8 = mutableStateOf$default8;
            }
            MutableState counter$delegate3 = (MutableState) rememberedValue8;
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerStart($composer4, -1868412323, "CC(remember):AccountsPage.kt#9igjgp");
            Object rememberedValue9 = $composer4.rememberedValue();
            if (rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                Object mutableStateOf$default9 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer4.updateRememberedValue(mutableStateOf$default9);
                rememberedValue9 = mutableStateOf$default9;
            }
            MutableState pin$delegate2 = (MutableState) rememberedValue9;
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerStart($composer4, -1868410755, "CC(remember):AccountsPage.kt#9igjgp");
            Object rememberedValue10 = $composer4.rememberedValue();
            if (rememberedValue10 == Composer.INSTANCE.getEmpty()) {
                Object mutableStateOf$default10 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer4.updateRememberedValue(mutableStateOf$default10);
                rememberedValue10 = mutableStateOf$default10;
            }
            MutableState error$delegate2 = (MutableState) rememberedValue10;
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerStart($composer4, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer4, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object rememberedValue11 = $composer4.rememberedValue();
            if (rememberedValue11 == Composer.INSTANCE.getEmpty()) {
                rememberedValue11 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer4);
                $composer4.updateRememberedValue(rememberedValue11);
            }
            CoroutineScope scope2 = (CoroutineScope) rememberedValue11;
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerStart($composer4, -1868407776, "CC(remember):AccountsPage.kt#9igjgp");
            Object rememberedValue12 = $composer4.rememberedValue();
            if (rememberedValue12 == Composer.INSTANCE.getEmpty()) {
                Object mutableStateOf$default11 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer4.updateRememberedValue(mutableStateOf$default11);
                rememberedValue12 = mutableStateOf$default11;
            }
            MutableState scanning$delegate = (MutableState) rememberedValue12;
            ComposerKt.sourceInformationMarkerEnd($composer4);
            Boolean valueOf = Boolean.valueOf(z);
            ComposerKt.sourceInformationMarkerStart($composer4, -1868404955, "CC(remember):AccountsPage.kt#9igjgp");
            boolean z2 = (($dirty2 & 112) == 32) | (($dirty2 & 896) == 256 || (($dirty2 & 512) != 0 && $composer4.changedInstance(seed)));
            Object rememberedValue13 = $composer4.rememberedValue();
            if (z2 || rememberedValue13 == Composer.INSTANCE.getEmpty()) {
                scope = scope2;
                $composer3 = $composer4;
                $dirty = $dirty2;
                str = "CC(remember):AccountsPage.kt#9igjgp";
                counter$delegate = counter$delegate3;
                counter$delegate2 = pin$delegate2;
                pin$delegate = error$delegate2;
                context = context3;
                error$delegate = scanning$delegate;
                boolean z3 = z;
                period$delegate = period$delegate3;
                period$delegate2 = algorithm$delegate;
                account = seed;
                digits$delegate = digits$delegate2;
                secret$delegate = secret$delegate2;
                rememberedValue13 = new AccountsPageKt$AddAccountDialog$1$1(z3, seed, issuer$delegate, account$delegate, secret$delegate2, digits$delegate2, period$delegate, type$delegate, period$delegate2, counter$delegate, counter$delegate2, pin$delegate, error$delegate, null);
                $composer4.updateRememberedValue(rememberedValue13);
            } else {
                scope = scope2;
                account = seed;
                $composer3 = $composer4;
                $dirty = $dirty2;
                period$delegate = period$delegate3;
                str = "CC(remember):AccountsPage.kt#9igjgp";
                counter$delegate = counter$delegate3;
                counter$delegate2 = pin$delegate2;
                pin$delegate = error$delegate2;
                context = context3;
                secret$delegate = secret$delegate2;
                digits$delegate = digits$delegate2;
                period$delegate2 = algorithm$delegate;
                error$delegate = scanning$delegate;
            }
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Composer $composer5 = $composer3;
            EffectsKt.LaunchedEffect(valueOf, account, (Function2) rememberedValue13, $composer5, (($dirty >> 3) & 14) | (Account.$stable << 3) | (($dirty >> 3) & 112));
            ActivityResultContracts.GetContent getContent = new ActivityResultContracts.GetContent();
            ComposerKt.sourceInformationMarkerStart($composer5, -1868381878, str);
            Context context4 = context;
            boolean changedInstance = $composer5.changedInstance(scope) | $composer5.changedInstance(context4);
            Object rememberedValue14 = $composer5.rememberedValue();
            if (changedInstance || rememberedValue14 == Composer.INSTANCE.getEmpty()) {
                context2 = context4;
                final MutableState secret$delegate3 = secret$delegate;
                final MutableState period$delegate4 = period$delegate;
                final MutableState digits$delegate3 = digits$delegate;
                final MutableState algorithm$delegate2 = period$delegate2;
                final MutableState counter$delegate4 = counter$delegate;
                final MutableState pin$delegate3 = counter$delegate2;
                final MutableState error$delegate3 = pin$delegate;
                final MutableState scanning$delegate2 = error$delegate;
                final CoroutineScope scope3 = scope;
                Object obj = new Function1() { // from class: com.db.glassauth.AccountsPageKt$$ExternalSyntheticLambda49
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        Unit AddAccountDialog$lambda$34$0;
                        AddAccountDialog$lambda$34$0 = AccountsPageKt.AddAccountDialog$lambda$34$0(CoroutineScope.this, scanning$delegate2, error$delegate3, context2, issuer$delegate, account$delegate, secret$delegate3, digits$delegate3, period$delegate4, type$delegate, algorithm$delegate2, counter$delegate4, pin$delegate3, (Uri) obj2);
                        return AddAccountDialog$lambda$34$0;
                    }
                };
                $composer5.updateRememberedValue(obj);
                rememberedValue14 = obj;
            } else {
                context2 = context4;
            }
            ComposerKt.sourceInformationMarkerEnd($composer5);
            final ManagedActivityResultLauncher pickImage = ActivityResultRegistryKt.rememberLauncherForActivityResult(getContent, (Function1) rememberedValue14, $composer5, 0);
            final MutableState scanning$delegate3 = error$delegate;
            final Context context5 = context2;
            final MutableState scanning$delegate4 = pin$delegate;
            final MutableState error$delegate4 = counter$delegate2;
            final MutableState pin$delegate4 = counter$delegate;
            final MutableState counter$delegate5 = period$delegate2;
            final MutableState algorithm$delegate3 = period$delegate;
            UiKt.GlassDialogFrame(backdrop, visible, onDismiss, ComposableLambdaKt.rememberComposableLambda(-2131702923, true, new Function3() { // from class: com.db.glassauth.AccountsPageKt$$ExternalSyntheticLambda50
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    Unit AddAccountDialog$lambda$35;
                    AddAccountDialog$lambda$35 = AccountsPageKt.AddAccountDialog$lambda$35(Backdrop.this, onRequestCamera, onConfirm, onDismiss, scanning$delegate3, issuer$delegate, account$delegate, secret$delegate, type$delegate, digits$delegate, algorithm$delegate3, counter$delegate5, pin$delegate4, error$delegate4, scanning$delegate4, context5, pickImage, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    return AddAccountDialog$lambda$35;
                }
            }, $composer5, 54), $composer5, ($dirty & 14) | 3072 | ($dirty & 112) | (($dirty >> 6) & 896));
            $composer2 = $composer5;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2 = $composer4;
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.db.glassauth.AccountsPageKt$$ExternalSyntheticLambda51
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    Unit AddAccountDialog$lambda$36;
                    AddAccountDialog$lambda$36 = AccountsPageKt.AddAccountDialog$lambda$36(Backdrop.this, visible, seed, onRequestCamera, onDismiss, onConfirm, $changed, (Composer) obj2, ((Integer) obj3).intValue());
                    return AddAccountDialog$lambda$36;
                }
            });
        }
    }

    private static final String AddAccountDialog$lambda$1(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String AddAccountDialog$lambda$4(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String AddAccountDialog$lambda$7(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final int AddAccountDialog$lambda$10(MutableState<Integer> mutableState) {
        return mutableState.getValue().intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AddAccountDialog$lambda$11(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    private static final int AddAccountDialog$lambda$13(MutableState<Integer> mutableState) {
        return mutableState.getValue().intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AddAccountDialog$lambda$14(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    private static final String AddAccountDialog$lambda$16(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String AddAccountDialog$lambda$19(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String AddAccountDialog$lambda$22(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String AddAccountDialog$lambda$25(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String AddAccountDialog$lambda$28(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean AddAccountDialog$lambda$31(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AddAccountDialog$lambda$32(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddAccountDialog$lambda$34$0(CoroutineScope $scope, MutableState $scanning$delegate, MutableState $error$delegate, Context $context, MutableState $issuer$delegate, MutableState $account$delegate, MutableState $secret$delegate, MutableState $digits$delegate, MutableState $period$delegate, MutableState $type$delegate, MutableState $algorithm$delegate, MutableState $counter$delegate, MutableState $pin$delegate, Uri uri) {
        if (uri == null) {
            return Unit.INSTANCE;
        }
        AddAccountDialog$lambda$32($scanning$delegate, true);
        $error$delegate.setValue("");
        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new AccountsPageKt$AddAccountDialog$pickImage$1$1$1($context, uri, $scanning$delegate, $error$delegate, $issuer$delegate, $account$delegate, $secret$delegate, $digits$delegate, $period$delegate, $type$delegate, $algorithm$delegate, $counter$delegate, $pin$delegate, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:103:0x10db  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x1197  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x1291  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x132c  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x107b  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x1039  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0f94  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0f0b  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0ec1  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0ed1  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0e4e  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x07a6  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0cda  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0d11  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0d4c  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0d81  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0d91  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0d4f  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0d21  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0cdd  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0a2d  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x05d4  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x058f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x057f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x058b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x05be  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0642  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0758  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0dd5  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0e66  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0f08  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0f0e  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x1029  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x1035  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x1067  */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r13v29, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v35 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit AddAccountDialog$lambda$35(com.kyant.backdrop.Backdrop r94, kotlin.jvm.functions.Function0 r95, final kotlin.jvm.functions.Function1 r96, kotlin.jvm.functions.Function0 r97, androidx.compose.runtime.MutableState r98, final androidx.compose.runtime.MutableState r99, final androidx.compose.runtime.MutableState r100, final androidx.compose.runtime.MutableState r101, final androidx.compose.runtime.MutableState r102, final androidx.compose.runtime.MutableState r103, final androidx.compose.runtime.MutableState r104, final androidx.compose.runtime.MutableState r105, final androidx.compose.runtime.MutableState r106, final androidx.compose.runtime.MutableState r107, final androidx.compose.runtime.MutableState r108, final android.content.Context r109, final androidx.activity.compose.ManagedActivityResultLauncher r110, androidx.compose.foundation.layout.ColumnScope r111, androidx.compose.runtime.Composer r112, int r113) {
        /*
            Method dump skipped, instructions count: 4918
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.db.glassauth.AccountsPageKt.AddAccountDialog$lambda$35(com.kyant.backdrop.Backdrop, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, android.content.Context, androidx.activity.compose.ManagedActivityResultLauncher, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddAccountDialog$lambda$35$0$0(MutableState $issuer$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $issuer$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddAccountDialog$lambda$35$1$0(MutableState $account$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $account$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddAccountDialog$lambda$35$2$0(MutableState $secret$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $secret$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddAccountDialog$lambda$35$3$0$0$0(String $value, MutableState $type$delegate, MutableState $digits$delegate, MutableState $period$delegate, MutableState $algorithm$delegate) {
        $type$delegate.setValue($value);
        Triple<Integer, Integer, String> defaultsOf = DataKt.defaultsOf($value);
        int d = defaultsOf.component1().intValue();
        int per = defaultsOf.component2().intValue();
        String alg = defaultsOf.component3();
        AddAccountDialog$lambda$11($digits$delegate, d);
        AddAccountDialog$lambda$14($period$delegate, per);
        $algorithm$delegate.setValue(alg);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddAccountDialog$lambda$35$4$0$0$0(String $value, MutableState $type$delegate, MutableState $digits$delegate, MutableState $period$delegate, MutableState $algorithm$delegate) {
        $type$delegate.setValue($value);
        Triple<Integer, Integer, String> defaultsOf = DataKt.defaultsOf($value);
        int d = defaultsOf.component1().intValue();
        int per = defaultsOf.component2().intValue();
        String alg = defaultsOf.component3();
        AddAccountDialog$lambda$11($digits$delegate, d);
        AddAccountDialog$lambda$14($period$delegate, per);
        $algorithm$delegate.setValue(alg);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddAccountDialog$lambda$35$5$0$0$0(String $value, MutableState $algorithm$delegate) {
        $algorithm$delegate.setValue($value);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddAccountDialog$lambda$35$6$0$0(MutableState $digits$delegate) {
        AddAccountDialog$lambda$11($digits$delegate, 6);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddAccountDialog$lambda$35$6$1$0(MutableState $digits$delegate) {
        AddAccountDialog$lambda$11($digits$delegate, 8);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddAccountDialog$lambda$35$7$0(MutableState $counter$delegate, String input) {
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
        $counter$delegate.setValue(StringsKt.take(((StringBuilder) sb).toString(), 12));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddAccountDialog$lambda$35$8$0(MutableState $pin$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String str = it;
        Appendable sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (Character.isLetterOrDigit(charAt)) {
                sb.append(charAt);
            }
        }
        $pin$delegate.setValue(StringsKt.take(((StringBuilder) sb).toString(), 16));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddAccountDialog$lambda$35$9$0$0(Context $context, MutableState $error$delegate, MutableState $issuer$delegate, MutableState $account$delegate, MutableState $secret$delegate, MutableState $digits$delegate, MutableState $period$delegate, MutableState $type$delegate, MutableState $algorithm$delegate, MutableState $counter$delegate, MutableState $pin$delegate) {
        ClipData.Item itemAt;
        CharSequence text;
        Object systemService = $context.getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ClipData primaryClip = ((ClipboardManager) systemService).getPrimaryClip();
        String clip = (primaryClip == null || (itemAt = primaryClip.getItemAt(0)) == null || (text = itemAt.getText()) == null) ? null : text.toString();
        if (clip == null) {
            clip = "";
        }
        Account parsed = DataKt.parseOtpAuth(clip, System.currentTimeMillis());
        if (parsed == null) {
            $error$delegate.setValue(LocKt.m334S("s023"));
        } else {
            $issuer$delegate.setValue(parsed.getIssuer());
            $account$delegate.setValue(parsed.getAccount());
            $secret$delegate.setValue(parsed.getSecret());
            AddAccountDialog$lambda$11($digits$delegate, parsed.getDigits());
            AddAccountDialog$lambda$14($period$delegate, parsed.getPeriod());
            $type$delegate.setValue(parsed.getType());
            $algorithm$delegate.setValue(parsed.getAlgorithm());
            $counter$delegate.setValue(String.valueOf(parsed.getCounter()));
            $pin$delegate.setValue(parsed.getPin());
            $error$delegate.setValue("");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddAccountDialog$lambda$35$9$1(Palette $p, RowScope LiquidButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(LiquidButton, "$this$LiquidButton");
        ComposerKt.sourceInformation($composer, "C872@33033L73:AccountsPage.kt#uui60x");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(129057454, $changed, -1, "com.db.glassauth.AddAccountDialog.<anonymous>.<anonymous>.<anonymous> (AccountsPage.kt:872)");
            }
            BasicTextKt.m1676BasicTextRWo7tUw(LocKt.m334S("s024"), (Modifier) null, new TextStyle($p.m6312getBody0d7_KjU(), TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer, 0, PointerIconCompat.TYPE_ZOOM_IN);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddAccountDialog$lambda$35$9$2$0(ManagedActivityResultLauncher $pickImage) {
        $pickImage.launch("image/*");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddAccountDialog$lambda$35$9$3(Palette $p, RowScope LiquidButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(LiquidButton, "$this$LiquidButton");
        ComposerKt.sourceInformation($composer, "C879@33322L73:AccountsPage.kt#uui60x");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1946954711, $changed, -1, "com.db.glassauth.AddAccountDialog.<anonymous>.<anonymous>.<anonymous> (AccountsPage.kt:879)");
            }
            BasicTextKt.m1676BasicTextRWo7tUw(LocKt.m334S("s025"), (Modifier) null, new TextStyle($p.m6312getBody0d7_KjU(), TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer, 0, PointerIconCompat.TYPE_ZOOM_IN);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddAccountDialog$lambda$35$10(Palette $p, RowScope LiquidButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(LiquidButton, "$this$LiquidButton");
        ComposerKt.sourceInformation($composer, "C888@33624L73:AccountsPage.kt#uui60x");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(803501322, $changed, -1, "com.db.glassauth.AddAccountDialog.<anonymous>.<anonymous> (AccountsPage.kt:888)");
            }
            BasicTextKt.m1676BasicTextRWo7tUw(LocKt.m334S("s026"), (Modifier) null, new TextStyle($p.m6312getBody0d7_KjU(), TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer, 0, PointerIconCompat.TYPE_ZOOM_IN);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static final Unit AddAccountDialog$lambda$35$11$0(Function1 $onConfirm, MutableState $secret$delegate, MutableState $error$delegate, MutableState $type$delegate, MutableState $pin$delegate, MutableState $issuer$delegate, MutableState $account$delegate, MutableState $digits$delegate, MutableState $period$delegate, MutableState $algorithm$delegate, MutableState $counter$delegate) {
        int AddAccountDialog$lambda$10;
        int AddAccountDialog$lambda$13;
        String AddAccountDialog$lambda$19;
        String cleaned = StringsKt.replace$default(AddAccountDialog$lambda$7($secret$delegate), " ", "", false, 4, (Object) null).toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(cleaned, "toUpperCase(...)");
        if (!(cleaned.length() == 0)) {
            if (Intrinsics.areEqual(AddAccountDialog$lambda$16($type$delegate), DataKt.TYPE_MOTP) || DataKt.isBase32(cleaned)) {
                if ((!Intrinsics.areEqual(AddAccountDialog$lambda$16($type$delegate), DataKt.TYPE_YANDEX) && !Intrinsics.areEqual(AddAccountDialog$lambda$16($type$delegate), DataKt.TYPE_MOTP)) || !StringsKt.isBlank(AddAccountDialog$lambda$25($pin$delegate))) {
                    long currentTimeMillis = System.currentTimeMillis();
                    String AddAccountDialog$lambda$1 = AddAccountDialog$lambda$1($issuer$delegate);
                    if (StringsKt.isBlank(AddAccountDialog$lambda$1)) {
                        AddAccountDialog$lambda$1 = LocKt.m334S("s010");
                    }
                    String str = AddAccountDialog$lambda$1;
                    String AddAccountDialog$lambda$4 = AddAccountDialog$lambda$4($account$delegate);
                    if (StringsKt.isBlank(AddAccountDialog$lambda$4)) {
                        AddAccountDialog$lambda$4 = LocKt.m334S("s011");
                    }
                    String str2 = AddAccountDialog$lambda$4;
                    String AddAccountDialog$lambda$16 = AddAccountDialog$lambda$16($type$delegate);
                    switch (AddAccountDialog$lambda$16.hashCode()) {
                        case -737882127:
                            if (AddAccountDialog$lambda$16.equals(DataKt.TYPE_YANDEX)) {
                                AddAccountDialog$lambda$10 = 8;
                                break;
                            }
                            AddAccountDialog$lambda$10 = AddAccountDialog$lambda$10($digits$delegate);
                            break;
                        case 3357598:
                            if (AddAccountDialog$lambda$16.equals(DataKt.TYPE_MOTP)) {
                                AddAccountDialog$lambda$10 = 6;
                                break;
                            }
                            AddAccountDialog$lambda$10 = AddAccountDialog$lambda$10($digits$delegate);
                            break;
                        case 109760848:
                            if (AddAccountDialog$lambda$16.equals(DataKt.TYPE_STEAM)) {
                                AddAccountDialog$lambda$10 = 5;
                                break;
                            }
                            AddAccountDialog$lambda$10 = AddAccountDialog$lambda$10($digits$delegate);
                            break;
                        default:
                            AddAccountDialog$lambda$10 = AddAccountDialog$lambda$10($digits$delegate);
                            break;
                    }
                    String AddAccountDialog$lambda$162 = AddAccountDialog$lambda$16($type$delegate);
                    if (Intrinsics.areEqual(AddAccountDialog$lambda$162, DataKt.TYPE_YANDEX)) {
                        AddAccountDialog$lambda$13 = 30;
                    } else {
                        AddAccountDialog$lambda$13 = Intrinsics.areEqual(AddAccountDialog$lambda$162, DataKt.TYPE_MOTP) ? 10 : AddAccountDialog$lambda$13($period$delegate);
                    }
                    String AddAccountDialog$lambda$163 = AddAccountDialog$lambda$16($type$delegate);
                    String AddAccountDialog$lambda$164 = AddAccountDialog$lambda$16($type$delegate);
                    if (Intrinsics.areEqual(AddAccountDialog$lambda$164, DataKt.TYPE_STEAM)) {
                        AddAccountDialog$lambda$19 = DataKt.ALG_SHA1;
                    } else {
                        AddAccountDialog$lambda$19 = Intrinsics.areEqual(AddAccountDialog$lambda$164, DataKt.TYPE_YANDEX) ? DataKt.ALG_SHA256 : AddAccountDialog$lambda$19($algorithm$delegate);
                    }
                    Long longOrNull = StringsKt.toLongOrNull(AddAccountDialog$lambda$22($counter$delegate));
                    $onConfirm.invoke(new Account(currentTimeMillis, str, str2, cleaned, AddAccountDialog$lambda$10, AddAccountDialog$lambda$13, AddAccountDialog$lambda$163, AddAccountDialog$lambda$19, longOrNull != null ? longOrNull.longValue() : 0L, AddAccountDialog$lambda$25($pin$delegate)));
                } else {
                    $error$delegate.setValue(LocKt.m334S("s233"));
                }
            } else {
                $error$delegate.setValue(LocKt.m334S("s028"));
            }
        } else {
            $error$delegate.setValue(LocKt.m334S("s027"));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddAccountDialog$lambda$35$12(Palette $p, RowScope LiquidButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(LiquidButton, "$this$LiquidButton");
        ComposerKt.sourceInformation($composer, "C936@35850L73:AccountsPage.kt#uui60x");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-320087214, $changed, -1, "com.db.glassauth.AddAccountDialog.<anonymous>.<anonymous> (AccountsPage.kt:936)");
            }
            BasicTextKt.m1676BasicTextRWo7tUw(LocKt.m334S("s030"), (Modifier) null, new TextStyle($p.m6312getBody0d7_KjU(), TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer, 0, PointerIconCompat.TYPE_ZOOM_IN);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void DeleteDialog(final Backdrop backdrop, final Account account, final Function0<Unit> onDismiss, final Function0<Unit> onConfirm, Composer $composer, final int $changed) {
        Intrinsics.checkNotNullParameter(backdrop, "backdrop");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
        Composer $composer2 = $composer.startRestartGroup(-1435039674);
        ComposerKt.sourceInformation($composer2, "C(DeleteDialog)N(backdrop,account,onDismiss,onConfirm)950@36196L7,951@36263L1029,951@36208L1084:AccountsPage.kt#uui60x");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(backdrop) : $composer2.changedInstance(backdrop) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= ($changed & 64) == 0 ? $composer2.changed(account) : $composer2.changedInstance(account) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(onDismiss) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(onConfirm) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (!$composer2.shouldExecute(($dirty2 & 1171) != 1170, $dirty2 & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1435039674, $dirty2, -1, "com.db.glassauth.DeleteDialog (AccountsPage.kt:949)");
            }
            ProvidableCompositionLocal<Palette> localPalette = UiKt.getLocalPalette();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = $composer2.consume(localPalette);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final Palette p = (Palette) consume;
            UiKt.GlassDialogFrame(backdrop, account != null, onDismiss, ComposableLambdaKt.rememberComposableLambda(-1658181859, true, new Function3() { // from class: com.db.glassauth.AccountsPageKt$$ExternalSyntheticLambda52
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit DeleteDialog$lambda$0;
                    DeleteDialog$lambda$0 = AccountsPageKt.DeleteDialog$lambda$0(Palette.this, account, onDismiss, backdrop, onConfirm, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return DeleteDialog$lambda$0;
                }
            }, $composer2, 54), $composer2, ($dirty2 & 14) | 3072 | ($dirty2 & 896));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.db.glassauth.AccountsPageKt$$ExternalSyntheticLambda53
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit DeleteDialog$lambda$1;
                    DeleteDialog$lambda$1 = AccountsPageKt.DeleteDialog$lambda$1(Backdrop.this, account, onDismiss, onConfirm, $changed, (Composer) obj, ((Integer) obj2).intValue());
                    return DeleteDialog$lambda$1;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:32:0x02ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit DeleteDialog$lambda$0(final com.db.glassauth.Palette r49, com.db.glassauth.Account r50, kotlin.jvm.functions.Function0 r51, com.kyant.backdrop.Backdrop r52, kotlin.jvm.functions.Function0 r53, androidx.compose.foundation.layout.ColumnScope r54, androidx.compose.runtime.Composer r55, int r56) {
        /*
            Method dump skipped, instructions count: 760
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.db.glassauth.AccountsPageKt.DeleteDialog$lambda$0(com.db.glassauth.Palette, com.db.glassauth.Account, kotlin.jvm.functions.Function0, com.kyant.backdrop.Backdrop, kotlin.jvm.functions.Function0, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DeleteDialog$lambda$0$0$0(Palette $p, RowScope LiquidButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(LiquidButton, "$this$LiquidButton");
        ComposerKt.sourceInformation($composer, "C964@36875L73:AccountsPage.kt#uui60x");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(132114894, $changed, -1, "com.db.glassauth.DeleteDialog.<anonymous>.<anonymous>.<anonymous> (AccountsPage.kt:964)");
            }
            BasicTextKt.m1676BasicTextRWo7tUw(LocKt.m334S("s030"), (Modifier) null, new TextStyle($p.m6312getBody0d7_KjU(), TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer, 0, PointerIconCompat.TYPE_ZOOM_IN);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final void AccountMenuDialog(final Backdrop backdrop, final Account account, final Function0<Unit> function0, final Function0<Unit> function02, final Function0<Unit> function03, final Function0<Unit> function04, final Function0<Unit> function05, final Function0<Unit> function06, final Function0<Unit> function07, final Function0<Unit> function08, Composer $composer, final int $changed) {
        final Function0<Unit> function09;
        final Function0<Unit> function010;
        Function0<Unit> function011;
        Function0<Unit> function012;
        Function0<Unit> function013;
        Function0<Unit> function014;
        Composer $composer2;
        MutableState shown$delegate;
        Composer $composer3 = $composer.startRestartGroup(-2107818973);
        ComposerKt.sourceInformation($composer3, "C(AccountMenuDialog)N(backdrop,account,onDismiss,onShowQr,onShowSecret,onChangePeriod,onToggleType,onEditPin,onResetCounter,onDelete)993@37734L7,994@37759L43,996@37864L47,998@37972L4584,998@37917L4639:AccountsPage.kt#uui60x");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer3.changed(backdrop) : $composer3.changedInstance(backdrop) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= ($changed & 64) == 0 ? $composer3.changed(account) : $composer3.changedInstance(account) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            function09 = function0;
            $dirty |= $composer3.changedInstance(function09) ? 256 : 128;
        } else {
            function09 = function0;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(function02) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            function010 = function03;
            $dirty |= $composer3.changedInstance(function010) ? 16384 : 8192;
        } else {
            function010 = function03;
        }
        if ((196608 & $changed) == 0) {
            function011 = function04;
            $dirty |= $composer3.changedInstance(function011) ? 131072 : 65536;
        } else {
            function011 = function04;
        }
        if ((12582912 & $changed) == 0) {
            function012 = function06;
            $dirty |= $composer3.changedInstance(function012) ? 8388608 : 4194304;
        } else {
            function012 = function06;
        }
        if ((100663296 & $changed) == 0) {
            function013 = function07;
            $dirty |= $composer3.changedInstance(function013) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
        } else {
            function013 = function07;
        }
        if ((805306368 & $changed) == 0) {
            function014 = function08;
            $dirty |= $composer3.changedInstance(function014) ? 536870912 : 268435456;
        } else {
            function014 = function08;
        }
        int $dirty2 = $dirty;
        if (!$composer3.shouldExecute((306259091 & $dirty2) != 306259090, $dirty2 & 1)) {
            $composer2 = $composer3;
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2107818973, $dirty2, -1, "com.db.glassauth.AccountMenuDialog (AccountsPage.kt:992)");
            }
            ProvidableCompositionLocal<Palette> localPalette = UiKt.getLocalPalette();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = $composer3.consume(localPalette);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Palette p = (Palette) consume;
            ComposerKt.sourceInformationMarkerStart($composer3, 1610541998, "CC(remember):AccountsPage.kt#9igjgp");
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
            Long valueOf = account != null ? Long.valueOf(account.getId()) : null;
            ComposerKt.sourceInformationMarkerStart($composer3, 1610545362, "CC(remember):AccountsPage.kt#9igjgp");
            boolean changed = $composer3.changed(valueOf);
            Object rememberedValue2 = $composer3.rememberedValue();
            if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                shown$delegate = shown$delegate2;
                Object mutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(mutableStateOf$default2);
                rememberedValue2 = mutableStateOf$default2;
            } else {
                shown$delegate = shown$delegate2;
            }
            final MutableState expanded$delegate = (MutableState) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Function0<Unit> function015 = function014;
            final Function0<Unit> function016 = function013;
            final Function0<Unit> function017 = function012;
            final Function0<Unit> function018 = function011;
            final MutableState shown$delegate3 = shown$delegate;
            UiKt.GlassDialogFrame(backdrop, account != null, function0, ComposableLambdaKt.rememberComposableLambda(-1108791252, true, new Function3() { // from class: com.db.glassauth.AccountsPageKt$$ExternalSyntheticLambda73
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit AccountMenuDialog$lambda$6;
                    AccountMenuDialog$lambda$6 = AccountsPageKt.AccountMenuDialog$lambda$6(Palette.this, function02, backdrop, expanded$delegate, function09, shown$delegate3, function010, function018, function017, function016, function015, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return AccountMenuDialog$lambda$6;
                }
            }, $composer3, 54), $composer3, ($dirty2 & 14) | 3072 | ($dirty2 & 896));
            $composer2 = $composer3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.db.glassauth.AccountsPageKt$$ExternalSyntheticLambda74
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AccountMenuDialog$lambda$7;
                    AccountMenuDialog$lambda$7 = AccountsPageKt.AccountMenuDialog$lambda$7(Backdrop.this, account, function0, function02, function03, function04, function05, function06, function07, function08, $changed, (Composer) obj, ((Integer) obj2).intValue());
                    return AccountMenuDialog$lambda$7;
                }
            });
        }
    }

    private static final Account AccountMenuDialog$lambda$1(MutableState<Account> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean AccountMenuDialog$lambda$4(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AccountMenuDialog$lambda$5(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0428, code lost:
    
        if (r2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0461, code lost:
    
        if (r6 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L121;
     */
    /* JADX WARN: Removed duplicated region for block: B:49:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0523  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0465  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x03bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit AccountMenuDialog$lambda$6(final com.db.glassauth.Palette r58, kotlin.jvm.functions.Function0 r59, final com.kyant.backdrop.Backdrop r60, androidx.compose.runtime.MutableState r61, kotlin.jvm.functions.Function0 r62, androidx.compose.runtime.MutableState r63, final kotlin.jvm.functions.Function0 r64, final kotlin.jvm.functions.Function0 r65, final kotlin.jvm.functions.Function0 r66, final kotlin.jvm.functions.Function0 r67, final kotlin.jvm.functions.Function0 r68, androidx.compose.foundation.layout.ColumnScope r69, androidx.compose.runtime.Composer r70, int r71) {
        /*
            Method dump skipped, instructions count: 1327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.db.glassauth.AccountsPageKt.AccountMenuDialog$lambda$6(com.db.glassauth.Palette, kotlin.jvm.functions.Function0, com.kyant.backdrop.Backdrop, androidx.compose.runtime.MutableState, kotlin.jvm.functions.Function0, androidx.compose.runtime.MutableState, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    private static final float AccountMenuDialog$lambda$6$0(State<Float> state) {
        return ((Number) state.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountMenuDialog$lambda$6$2$0$0(State $arrowAngle$delegate, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setRotationZ(AccountMenuDialog$lambda$6$0($arrowAngle$delegate));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountMenuDialog$lambda$6$2$1$0(Palette $p, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float w = Float.intBitsToFloat((int) (Canvas.mo3642getSizeNHjbRc() >> 32));
        float h = Float.intBitsToFloat((int) (4294967295L & Canvas.mo3642getSizeNHjbRc()));
        Path path = AndroidPath_androidKt.Path();
        path.moveTo(0.0f, h * 0.28f);
        path.lineTo(0.5f * w, 0.74f * h);
        path.lineTo(w, 0.28f * h);
        DrawScope.m3632drawPathLG529CI$default(Canvas, path, $p.m6315getLabel0d7_KjU(), 0.0f, new Stroke(w * 0.16f, 0.0f, StrokeCap.INSTANCE.m3434getRoundKaPHkGw(), StrokeJoin.INSTANCE.m3445getRoundLxFBmk8(), null, 18, null), null, 0, 52, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:26:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit AccountMenuDialog$lambda$6$3(kotlin.jvm.functions.Function0 r44, com.kyant.backdrop.Backdrop r45, com.db.glassauth.Account r46, kotlin.jvm.functions.Function0 r47, kotlin.jvm.functions.Function0 r48, kotlin.jvm.functions.Function0 r49, kotlin.jvm.functions.Function0 r50, final com.db.glassauth.Palette r51, androidx.compose.animation.AnimatedVisibilityScope r52, androidx.compose.runtime.Composer r53, int r54) {
        /*
            Method dump skipped, instructions count: 852
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.db.glassauth.AccountsPageKt.AccountMenuDialog$lambda$6$3(kotlin.jvm.functions.Function0, com.kyant.backdrop.Backdrop, com.db.glassauth.Account, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, com.db.glassauth.Palette, androidx.compose.animation.AnimatedVisibilityScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountMenuDialog$lambda$6$3$0$0(Palette $p, RowScope LiquidButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(LiquidButton, "$this$LiquidButton");
        ComposerKt.sourceInformation($composer, "C1072@40759L73:AccountsPage.kt#uui60x");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-182970555, $changed, -1, "com.db.glassauth.AccountMenuDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AccountsPage.kt:1072)");
            }
            BasicTextKt.m1676BasicTextRWo7tUw(LocKt.m334S("s036"), (Modifier) null, new TextStyle($p.m6312getBody0d7_KjU(), TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer, 0, PointerIconCompat.TYPE_ZOOM_IN);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountMenuDialog$lambda$6$3$0$1(Palette $p, RowScope LiquidButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(LiquidButton, "$this$LiquidButton");
        ComposerKt.sourceInformation($composer, "C1081@41108L73:AccountsPage.kt#uui60x");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-747641184, $changed, -1, "com.db.glassauth.AccountMenuDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AccountsPage.kt:1081)");
            }
            BasicTextKt.m1676BasicTextRWo7tUw(LocKt.m334S("s037"), (Modifier) null, new TextStyle($p.m6312getBody0d7_KjU(), TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer, 0, PointerIconCompat.TYPE_ZOOM_IN);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountMenuDialog$lambda$6$3$0$2(Palette $p, RowScope LiquidButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(LiquidButton, "$this$LiquidButton");
        ComposerKt.sourceInformation($composer, "C1091@41499L73:AccountsPage.kt#uui60x");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1305522921, $changed, -1, "com.db.glassauth.AccountMenuDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AccountsPage.kt:1091)");
            }
            BasicTextKt.m1676BasicTextRWo7tUw(LocKt.m334S("s240"), (Modifier) null, new TextStyle($p.m6312getBody0d7_KjU(), TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer, 0, PointerIconCompat.TYPE_ZOOM_IN);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountMenuDialog$lambda$6$3$0$3(Palette $p, RowScope LiquidButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(LiquidButton, "$this$LiquidButton");
        ComposerKt.sourceInformation($composer, "C1101@41866L73:AccountsPage.kt#uui60x");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1287096168, $changed, -1, "com.db.glassauth.AccountMenuDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AccountsPage.kt:1101)");
            }
            BasicTextKt.m1676BasicTextRWo7tUw(LocKt.m334S("s241"), (Modifier) null, new TextStyle($p.m6312getBody0d7_KjU(), TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer, 0, PointerIconCompat.TYPE_ZOOM_IN);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountMenuDialog$lambda$6$4(Palette $p, RowScope LiquidButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(LiquidButton, "$this$LiquidButton");
        ComposerKt.sourceInformation($composer, "C1118@42467L73:AccountsPage.kt#uui60x");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2034271058, $changed, -1, "com.db.glassauth.AccountMenuDialog.<anonymous>.<anonymous> (AccountsPage.kt:1118)");
            }
            BasicTextKt.m1676BasicTextRWo7tUw(LocKt.m334S("s030"), (Modifier) null, new TextStyle($p.m6312getBody0d7_KjU(), TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer, 0, PointerIconCompat.TYPE_ZOOM_IN);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final void PinDialog(final Backdrop backdrop, final Account account, final Function0<Unit> function0, final Function1<? super String, Unit> function1, Composer $composer, final int $changed) {
        Function0<Unit> function02;
        Function1<? super String, Unit> function12;
        Palette p;
        Composer $composer2 = $composer.startRestartGroup(-950778125);
        ComposerKt.sourceInformation($composer2, "C(PinDialog)N(backdrop,account,onDismiss,onPick)1130@42727L7,1131@42751L31,1132@42815L55,1132@42787L83,1136@42931L1149,1136@42876L1204:AccountsPage.kt#uui60x");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(backdrop) : $composer2.changedInstance(backdrop) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= ($changed & 64) == 0 ? $composer2.changed(account) : $composer2.changedInstance(account) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            function02 = function0;
            $dirty |= $composer2.changedInstance(function02) ? 256 : 128;
        } else {
            function02 = function0;
        }
        if (($changed & 3072) == 0) {
            function12 = function1;
            $dirty |= $composer2.changedInstance(function12) ? 2048 : 1024;
        } else {
            function12 = function1;
        }
        int $dirty2 = $dirty;
        if (!$composer2.shouldExecute(($dirty2 & 1171) != 1170, $dirty2 & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-950778125, $dirty2, -1, "com.db.glassauth.PinDialog (AccountsPage.kt:1129)");
            }
            ProvidableCompositionLocal<Palette> localPalette = UiKt.getLocalPalette();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = $composer2.consume(localPalette);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Palette p2 = (Palette) consume;
            ComposerKt.sourceInformationMarkerStart($composer2, 1130261426, "CC(remember):AccountsPage.kt#9igjgp");
            Object rememberedValue = $composer2.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                Object mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer2.updateRememberedValue(mutableStateOf$default);
                rememberedValue = mutableStateOf$default;
            }
            final MutableState text$delegate = (MutableState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Long valueOf = account != null ? Long.valueOf(account.getId()) : null;
            ComposerKt.sourceInformationMarkerStart($composer2, 1130263498, "CC(remember):AccountsPage.kt#9igjgp");
            boolean z = ($dirty2 & 112) == 32 || (($dirty2 & 64) != 0 && $composer2.changedInstance(account));
            Object rememberedValue2 = $composer2.rememberedValue();
            if (z || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                p = p2;
                Object obj = (Function2) new AccountsPageKt$PinDialog$1$1(account, text$delegate, null);
                $composer2.updateRememberedValue(obj);
                rememberedValue2 = obj;
            } else {
                p = p2;
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            EffectsKt.LaunchedEffect(valueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue2, $composer2, 0);
            final Function0<Unit> function03 = function02;
            final Function1<? super String, Unit> function13 = function12;
            final Palette p3 = p;
            UiKt.GlassDialogFrame(backdrop, account != null, function0, ComposableLambdaKt.rememberComposableLambda(1020161916, true, new Function3() { // from class: com.db.glassauth.AccountsPageKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    Unit PinDialog$lambda$4;
                    PinDialog$lambda$4 = AccountsPageKt.PinDialog$lambda$4(Palette.this, backdrop, function13, function03, text$delegate, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    return PinDialog$lambda$4;
                }
            }, $composer2, 54), $composer2, ($dirty2 & 14) | 3072 | ($dirty2 & 896));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.db.glassauth.AccountsPageKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    Unit PinDialog$lambda$5;
                    PinDialog$lambda$5 = AccountsPageKt.PinDialog$lambda$5(Backdrop.this, account, function0, function1, $changed, (Composer) obj2, ((Integer) obj3).intValue());
                    return PinDialog$lambda$5;
                }
            });
        }
    }

    private static final String PinDialog$lambda$1(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PinDialog$lambda$4(final Palette $p, Backdrop $backdrop, final Function1 $onPick, Function0 $onDismiss, final MutableState $text$delegate, ColumnScope GlassDialogFrame, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(GlassDialogFrame, "$this$GlassDialogFrame");
        ComposerKt.sourceInformation($composer, "C1137@42941L142,1141@43092L29,1142@43159L14,1142@43130L44,1143@43183L30,1147@43319L58,1144@43222L262,1152@43493L30,1154@43568L39,1153@43532L307,1161@43848L29,1162@43977L97,1162@43886L188:AccountsPage.kt#uui60x");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1020161916, $changed, -1, "com.db.glassauth.PinDialog.<anonymous> (AccountsPage.kt:1137)");
            }
            BasicTextKt.m1676BasicTextRWo7tUw(LocKt.m334S("s229"), (Modifier) null, new TextStyle($p.m6317getTitle0d7_KjU(), TextUnitKt.getSp(19), FontWeight.INSTANCE.getSemiBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer, 0, PointerIconCompat.TYPE_ZOOM_IN);
            SpacerKt.Spacer(SizeKt.m1315height3ABfNKs(Modifier.INSTANCE, C0781Dp.m5779constructorimpl(4)), $composer, 6);
            BasicTextKt.m1676BasicTextRWo7tUw(LocKt.m334S("s242"), (Modifier) null, UiKt.captionStyle($composer, 0), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer, 0, PointerIconCompat.TYPE_ZOOM_IN);
            SpacerKt.Spacer(SizeKt.m1315height3ABfNKs(Modifier.INSTANCE, C0781Dp.m5779constructorimpl(14)), $composer, 6);
            String m334S = LocKt.m334S("s229");
            String PinDialog$lambda$1 = PinDialog$lambda$1($text$delegate);
            ComposerKt.sourceInformationMarkerStart($composer, 1123070262, "CC(remember):AccountsPage.kt#9igjgp");
            Object rememberedValue = $composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                Object obj = new Function1() { // from class: com.db.glassauth.AccountsPageKt$$ExternalSyntheticLambda25
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        Unit PinDialog$lambda$4$0$0;
                        PinDialog$lambda$4$0$0 = AccountsPageKt.PinDialog$lambda$4$0$0(MutableState.this, (String) obj2);
                        return PinDialog$lambda$4$0$0;
                    }
                };
                $composer.updateRememberedValue(obj);
                rememberedValue = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            UiKt.GlassField(m334S, PinDialog$lambda$1, (Function1) rememberedValue, "1234", $backdrop, true, false, false, null, null, $composer, 200064, 960);
            SpacerKt.Spacer(SizeKt.m1315height3ABfNKs(Modifier.INSTANCE, C0781Dp.m5779constructorimpl(14)), $composer, 6);
            long Color = ColorKt.Color(4278879487L);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart($composer, 1123078211, "CC(remember):AccountsPage.kt#9igjgp");
            boolean changed = $composer.changed($onPick);
            Object rememberedValue2 = $composer.rememberedValue();
            if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                Object obj2 = new Function0() { // from class: com.db.glassauth.AccountsPageKt$$ExternalSyntheticLambda26
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit PinDialog$lambda$4$1$0;
                        PinDialog$lambda$4$1$0 = AccountsPageKt.PinDialog$lambda$4$1$0(Function1.this, $text$delegate);
                        return PinDialog$lambda$4$1$0;
                    }
                };
                $composer.updateRememberedValue(obj2);
                rememberedValue2 = obj2;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            LiquidButtonKt.m6434LiquidButtonFg7CxbU((Function0) rememberedValue2, $backdrop, fillMaxWidth$default, false, Color, 0L, 0.0f, 0.0f, ComposableSingletons$AccountsPageKt.INSTANCE.getLambda$773304391$GlassAuth_app_debug(), $composer, 100688256, 232);
            SpacerKt.Spacer(SizeKt.m1315height3ABfNKs(Modifier.INSTANCE, C0781Dp.m5779constructorimpl(8)), $composer, 6);
            LiquidButtonKt.m6434LiquidButtonFg7CxbU($onDismiss, $backdrop, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, 0L, 0L, 0.0f, 0.0f, ComposableLambdaKt.rememberComposableLambda(1893752062, true, new Function3() { // from class: com.db.glassauth.AccountsPageKt$$ExternalSyntheticLambda27
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj3, Object obj4, Object obj5) {
                    Unit PinDialog$lambda$4$2;
                    PinDialog$lambda$4$2 = AccountsPageKt.PinDialog$lambda$4$2(Palette.this, (RowScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                    return PinDialog$lambda$4$2;
                }
            }, $composer, 54), $composer, 100663680, 248);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PinDialog$lambda$4$0$0(MutableState $text$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String str = it;
        Appendable sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (Character.isLetterOrDigit(charAt)) {
                sb.append(charAt);
            }
        }
        $text$delegate.setValue(StringsKt.take(((StringBuilder) sb).toString(), 16));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PinDialog$lambda$4$1$0(Function1 $onPick, MutableState $text$delegate) {
        if (!StringsKt.isBlank(PinDialog$lambda$1($text$delegate))) {
            $onPick.invoke(PinDialog$lambda$1($text$delegate));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PinDialog$lambda$4$2(Palette $p, RowScope LiquidButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(LiquidButton, "$this$LiquidButton");
        ComposerKt.sourceInformation($composer, "C1163@43991L73:AccountsPage.kt#uui60x");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1893752062, $changed, -1, "com.db.glassauth.PinDialog.<anonymous>.<anonymous> (AccountsPage.kt:1163)");
            }
            BasicTextKt.m1676BasicTextRWo7tUw(LocKt.m334S("s030"), (Modifier) null, new TextStyle($p.m6312getBody0d7_KjU(), TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer, 0, PointerIconCompat.TYPE_ZOOM_IN);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final void QrDialog(final Backdrop backdrop, final Account account, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(765325640);
        ComposerKt.sourceInformation($composer2, "C(QrDialog)N(backdrop,account,onDismiss)1174@44220L7,1175@44245L43,1178@44390L1486,1178@44335L1541:AccountsPage.kt#uui60x");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(backdrop) : $composer2.changedInstance(backdrop) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= ($changed & 64) == 0 ? $composer2.changed(account) : $composer2.changedInstance(account) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (!$composer2.shouldExecute(($dirty2 & BuildConfig.VERSION_CODE) != 146, $dirty2 & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(765325640, $dirty2, -1, "com.db.glassauth.QrDialog (AccountsPage.kt:1173)");
            }
            ProvidableCompositionLocal<Palette> localPalette = UiKt.getLocalPalette();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = $composer2.consume(localPalette);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final Palette p = (Palette) consume;
            ComposerKt.sourceInformationMarkerStart($composer2, 1038536979, "CC(remember):AccountsPage.kt#9igjgp");
            Object rememberedValue = $composer2.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                Object mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer2.updateRememberedValue(mutableStateOf$default);
                rememberedValue = mutableStateOf$default;
            }
            final MutableState shown$delegate = (MutableState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (account != null) {
                shown$delegate.setValue(account);
            }
            UiKt.GlassDialogFrame(backdrop, account != null, function0, ComposableLambdaKt.rememberComposableLambda(1892140127, true, new Function3() { // from class: com.db.glassauth.AccountsPageKt$$ExternalSyntheticLambda56
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit QrDialog$lambda$3;
                    QrDialog$lambda$3 = AccountsPageKt.QrDialog$lambda$3(Palette.this, function0, backdrop, shown$delegate, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return QrDialog$lambda$3;
                }
            }, $composer2, 54), $composer2, ($dirty2 & 14) | 3072 | ($dirty2 & 896));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.db.glassauth.AccountsPageKt$$ExternalSyntheticLambda57
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit QrDialog$lambda$4;
                    QrDialog$lambda$4 = AccountsPageKt.QrDialog$lambda$4(Backdrop.this, account, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                    return QrDialog$lambda$4;
                }
            });
        }
    }

    private static final Account QrDialog$lambda$1(MutableState<Account> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:22:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x020a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit QrDialog$lambda$3(final com.db.glassauth.Palette r82, kotlin.jvm.functions.Function0 r83, com.kyant.backdrop.Backdrop r84, androidx.compose.runtime.MutableState r85, androidx.compose.foundation.layout.ColumnScope r86, androidx.compose.runtime.Composer r87, int r88) {
        /*
            Method dump skipped, instructions count: 1004
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.db.glassauth.AccountsPageKt.QrDialog$lambda$3(com.db.glassauth.Palette, kotlin.jvm.functions.Function0, com.kyant.backdrop.Backdrop, androidx.compose.runtime.MutableState, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QrDialog$lambda$3$1(Palette $p, RowScope LiquidButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(LiquidButton, "$this$LiquidButton");
        ComposerKt.sourceInformation($composer, "C1217@45787L73:AccountsPage.kt#uui60x");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-799075212, $changed, -1, "com.db.glassauth.QrDialog.<anonymous>.<anonymous> (AccountsPage.kt:1217)");
            }
            BasicTextKt.m1676BasicTextRWo7tUw(LocKt.m334S("s043"), (Modifier) null, new TextStyle($p.m6312getBody0d7_KjU(), TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer, 0, PointerIconCompat.TYPE_ZOOM_IN);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final String maskSecret(String secret) {
        if (secret.length() <= 8) {
            String head = StringsKt.take(secret, 4);
            return head + StringsKt.repeat("•", RangesKt.coerceAtLeast(secret.length() - head.length(), 0));
        }
        return StringsKt.take(secret, 4) + StringsKt.repeat("•", secret.length() - 8) + StringsKt.takeLast(secret, 4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x01c2, code lost:
    
        if (r10 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L81;
     */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void SecretDialog(final com.kyant.backdrop.Backdrop r24, com.db.glassauth.Account r25, final kotlin.jvm.functions.Function0<kotlin.Unit> r26, androidx.compose.runtime.Composer r27, final int r28) {
        /*
            Method dump skipped, instructions count: 688
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.db.glassauth.AccountsPageKt.SecretDialog(com.kyant.backdrop.Backdrop, com.db.glassauth.Account, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):void");
    }

    private static final Account SecretDialog$lambda$1(MutableState<Account> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean SecretDialog$lambda$4(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SecretDialog$lambda$5(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String SecretDialog$lambda$7(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean SecretDialog$lambda$10(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SecretDialog$lambda$11(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SecretDialog$requestAuth(boolean authAvailable, FragmentActivity activity, final MutableState<String> mutableState, final MutableState<Boolean> mutableState2) {
        mutableState.setValue(null);
        if (!authAvailable || activity == null) {
            SecretDialog$lambda$5(mutableState2, true);
        } else {
            BioKt.promptIdentity(activity, LocKt.m334S("s044"), LocKt.m334S("s045"), new Function0() { // from class: com.db.glassauth.AccountsPageKt$$ExternalSyntheticLambda71
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit SecretDialog$requestAuth$lambda$13;
                    SecretDialog$requestAuth$lambda$13 = AccountsPageKt.SecretDialog$requestAuth$lambda$13(MutableState.this);
                    return SecretDialog$requestAuth$lambda$13;
                }
            }, new Function1() { // from class: com.db.glassauth.AccountsPageKt$$ExternalSyntheticLambda72
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit SecretDialog$requestAuth$lambda$14;
                    SecretDialog$requestAuth$lambda$14 = AccountsPageKt.SecretDialog$requestAuth$lambda$14(MutableState.this, (String) obj);
                    return SecretDialog$requestAuth$lambda$14;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SecretDialog$requestAuth$lambda$13(MutableState $unlocked$delegate) {
        SecretDialog$lambda$5($unlocked$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SecretDialog$requestAuth$lambda$14(MutableState $error$delegate, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        $error$delegate.setValue(message);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:40:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x054c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0471  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0387  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit SecretDialog$lambda$16(final com.db.glassauth.Palette r86, final boolean r87, final android.content.Context r88, final androidx.compose.runtime.MutableState r89, com.kyant.backdrop.Backdrop r90, final androidx.compose.runtime.MutableState r91, final androidx.fragment.app.FragmentActivity r92, final androidx.compose.runtime.MutableState r93, kotlin.jvm.functions.Function0 r94, androidx.compose.runtime.MutableState r95, androidx.compose.foundation.layout.ColumnScope r96, androidx.compose.runtime.Composer r97, int r98) {
        /*
            Method dump skipped, instructions count: 1368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.db.glassauth.AccountsPageKt.SecretDialog$lambda$16(com.db.glassauth.Palette, boolean, android.content.Context, androidx.compose.runtime.MutableState, com.kyant.backdrop.Backdrop, androidx.compose.runtime.MutableState, androidx.fragment.app.FragmentActivity, androidx.compose.runtime.MutableState, kotlin.jvm.functions.Function0, androidx.compose.runtime.MutableState, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SecretDialog$lambda$16$1$0(Context $ctx, String $secret, MutableState $copied$delegate) {
        copyText($ctx, $secret);
        SecretDialog$lambda$11($copied$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SecretDialog$lambda$16$2(MutableState $copied$delegate, RowScope LiquidButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(LiquidButton, "$this$LiquidButton");
        ComposerKt.sourceInformation($composer, "C1338@49399L163:AccountsPage.kt#uui60x");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-863185528, $changed, -1, "com.db.glassauth.SecretDialog.<anonymous>.<anonymous> (AccountsPage.kt:1338)");
            }
            BasicTextKt.m1676BasicTextRWo7tUw(LocKt.m334S(SecretDialog$lambda$10($copied$delegate) ? "s008" : "s050"), (Modifier) null, new TextStyle(Color.INSTANCE.m3099getWhite0d7_KjU(), TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer, 384, PointerIconCompat.TYPE_ZOOM_IN);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SecretDialog$lambda$16$3$0(boolean $authAvailable, FragmentActivity $activity, MutableState $error$delegate, MutableState $unlocked$delegate) {
        SecretDialog$requestAuth($authAvailable, $activity, $error$delegate, $unlocked$delegate);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SecretDialog$lambda$16$4(Palette $p, RowScope LiquidButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(LiquidButton, "$this$LiquidButton");
        ComposerKt.sourceInformation($composer, "C1357@50147L73:AccountsPage.kt#uui60x");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1134517757, $changed, -1, "com.db.glassauth.SecretDialog.<anonymous>.<anonymous> (AccountsPage.kt:1357)");
            }
            BasicTextKt.m1676BasicTextRWo7tUw(LocKt.m334S("s043"), (Modifier) null, new TextStyle($p.m6312getBody0d7_KjU(), TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer, 0, PointerIconCompat.TYPE_ZOOM_IN);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final long getMAX_PERIOD() {
        return MAX_PERIOD;
    }

    public static final void copyText(Context context, String text) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        Object systemService = context.getSystemService("clipboard");
        ClipboardManager cm = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
        if (cm == null) {
            return;
        }
        cm.setPrimaryClip(ClipData.newPlainText("secret", text));
    }
}
