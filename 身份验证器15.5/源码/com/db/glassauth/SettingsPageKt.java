package com.db.glassauth;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.text.BasicTextKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.geometry.Offset;
import androidx.compose.p000ui.graphics.Color;
import androidx.compose.p000ui.graphics.ColorKt;
import androidx.compose.p000ui.graphics.ColorProducer;
import androidx.compose.p000ui.graphics.Shadow;
import androidx.compose.p000ui.graphics.StrokeCap;
import androidx.compose.p000ui.graphics.drawscope.DrawScope;
import androidx.compose.p000ui.graphics.drawscope.DrawStyle;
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
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.core.view.PointerIconCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.kyant.backdrop.Backdrop;
import com.kyant.backdrop.catalog.components.LiquidButtonKt;
import java.util.Arrays;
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
import kotlin.math.MathKt;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SettingsPage.kt */
@Metadata(m338d1 = {"\u0000\u0084\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u009b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0016\u001a\u00020\u00052\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00182\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u00182\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\u00182\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\u00182\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\u00182\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\u00182\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00182\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\u00182\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00010\u00182\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00182\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00010\u00182\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00010\u00122\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00010\u0012H\u0001b\u0002\b&b\f\b'\u0012\b\b(\u0012\u0004\b\b()¢\u0006\u0002\u0010%\u001a\u0011\u0010*\u001a\u00020+H\u0003b\u0002\b&¢\u0006\u0002\u0010,\u001a'\u0010-\u001a\u00020\u00012\u0006\u0010.\u001a\u00020\u0007H\u0003b\u0002\b&b\f\b'\u0012\b\b(\u0012\u0004\b\b()¢\u0006\u0002\u0010/\u001a\u001f\u00100\u001a\u00020\u0001H\u0003b\u0002\b&b\f\b'\u0012\b\b(\u0012\u0004\b\b()¢\u0006\u0002\u00101\u001aO\u00102\u001a\u00020\u00012\u0006\u0010.\u001a\u00020\u00072\u0006\u00103\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u00104\u001a\u0002052\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00010\u0012H\u0003b\u0002\b&b\f\b'\u0012\b\b(\u0012\u0004\b\b()¢\u0006\u0002\u00107\u001aS\u00108\u001a\u00020\u00012\u0006\u00109\u001a\u00020\u00072\u0006\u0010:\u001a\u00020\u00072\u0006\u0010;\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\u0018H\u0003b\u0002\b&b\f\b'\u0012\b\b(\u0012\u0004\b\b()¢\u0006\u0002\u0010=\u001a'\u0010>\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001b\u0002\b&b\f\b'\u0012\b\b(\u0012\u0004\b\b()¢\u0006\u0002\u0010?\u001a\u0010\u0010C\u001a\u00020\t2\u0006\u0010D\u001a\u00020EH\u0002\u001a\u0018\u0010F\u001a\u00020\u00012\u0006\u0010D\u001a\u00020E2\u0006\u0010G\u001a\u00020BH\u0002\u001a\u0018\u0010H\u001a\u00020\u00012\u0006\u0010D\u001a\u00020E2\u0006\u0010I\u001a\u00020\u0007H\u0002\u001aY\u0010J\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010K\u001a\u00020\t2\u0006\u0010L\u001a\u00020\u00102\f\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00010\u00122\u0012\u0010N\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\u0018H\u0003b\u0002\b&b\f\b'\u0012\b\b(\u0012\u0004\b\b()¢\u0006\u0002\u0010O\u001aa\u0010P\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010L\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0012\u0010N\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00182\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u0018H\u0003b\u0002\b&b\f\b'\u0012\b\b(\u0012\u0004\b\b()¢\u0006\u0002\u0010Q\u001a\u0089\u0001\u0010R\u001a\u00020\u00012\u0006\u00109\u001a\u00020\u00072\u0006\u0010:\u001a\u00020\u00072\f\u0010S\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00130U2\u0012\u0010V\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00070\u00182\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00010\u00182\f\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00010\u0012H\u0003b\u0002\b&b\f\b'\u0012\b\b(\u0012\u0004\b\b()¢\u0006\u0002\u0010X\u001a\u0010\u0010]\u001a\u00020\u00012\u0006\u0010D\u001a\u00020EH\u0002\u001a\u0018\u0010^\u001a\u00020\u00012\u0006\u0010D\u001a\u00020E2\u0006\u0010_\u001a\u00020\u0007H\u0002\u001a\u0010\u0010`\u001a\u00020\u00012\u0006\u0010D\u001a\u00020EH\u0002\u001aG\u0010a\u001a\u00020\u00012\u0006\u0010b\u001a\u00020c2\u0006\u00103\u001a\u00020\t2\b\b\u0002\u00104\u001a\u0002052\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00010\u0012H\u0003b\u0002\b&b\f\b'\u0012\b\b(\u0012\u0004\b\b()¢\u0006\u0002\u0010d\"\u0014\u0010@\u001a\b\u0012\u0004\u0012\u00020B0AX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010Y\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000\"\u0014\u0010Z\u001a\b\u0012\u0004\u0012\u00020[0AX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\\\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006e²\u0006\n\u0010f\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010g\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010h\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010i\u001a\u00020\u0013X\u008a\u0084\u0002"}, m339d2 = {"SettingsPage", "", "backdrop", "Lcom/kyant/backdrop/Backdrop;", "bgId", "", "customBg", "", "hideCodes", "", "blockShots", "unlockOnLaunch", "secureActive", "spaced", "groupSize", "lang", "Lcom/db/glassauth/Lang;", "glassBlur", "Lkotlin/Function0;", "", "glassCorner", "glassOpacity", "accountCount", "onBackground", "Lkotlin/Function1;", "onCustomBg", "onHideCodes", "onBlockShots", "onUnlockOnLaunch", "onSpaced", "onGroupSize", "onLanguage", "onGlassBlur", "onGlassCorner", "onGlassOpacity", "onGlassCommit", "onAdd", "(Lcom/kyant/backdrop/Backdrop;ILjava/lang/String;ZZZZZILcom/db/glassauth/Lang;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;III)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "groupTagStyle", "Landroidx/compose/ui/text/TextStyle;", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/text/TextStyle;", "SectionLabel", "text", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "Divider", "(Landroidx/compose/runtime/Composer;I)V", "GroupChip", "selected", "modifier", "Landroidx/compose/ui/Modifier;", "onClick", "(Ljava/lang/String;ZLcom/kyant/backdrop/Backdrop;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "ToggleRow", "title", "desc", "checked", "onChange", "(Ljava/lang/String;Ljava/lang/String;ZLcom/kyant/backdrop/Backdrop;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "AboutPage", "(Lcom/kyant/backdrop/Backdrop;Landroidx/compose/runtime/Composer;I)V", "qqGroups", "", "Lcom/db/glassauth/QqGroup;", "isQqInstalled", "context", "Landroid/content/Context;", "openQqGroup", "group", "copyGroupCode", "code", "LangDialog", "visible", "current", "onDismiss", "onPick", "(Lcom/kyant/backdrop/Backdrop;ZLcom/db/glassauth/Lang;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "BackgroundPicker", "(Lcom/kyant/backdrop/Backdrop;ILjava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "SliderRow", "value", "range", "Lkotlin/ranges/ClosedFloatingPointRange;", "format", "onCommit", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/ranges/ClosedFloatingPointRange;Lkotlin/jvm/functions/Function1;Lcom/kyant/backdrop/Backdrop;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "CHANNEL_URL", "dingGroups", "Lcom/db/glassauth/DingGroup;", "FACEBOOK_URL", "openFacebook", "openDingTalk", "url", "openTencentChannel", "PresetDot", "preset", "Lcom/db/glassauth/BgPreset;", "(Lcom/db/glassauth/BgPreset;ZLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "GlassAuth:app_debug", "langOpen", "loading", "expanded", "arrow"}, m340k = 2, m341mv = {2, 4, 0}, m343xi = 48)
/* loaded from: classes3.dex */
public final class SettingsPageKt {
    private static final String CHANNEL_URL = "https://pd.qq.com/s/3165nfqtc6?b=9";
    private static final String FACEBOOK_URL = "https://www.facebook.com/share/g/1Cc6pAQh4Z/";
    private static final List<QqGroup> qqGroups = CollectionsKt.listOf((Object[]) new QqGroup[]{new QqGroup("s194", "1063807305", "https://qun.qq.com/universal-share/share?ac=1&authKey=%2FGieH0XmUzbqGYwB3PENZ%2BY1tApX%2FjeW6TrGScGwq4X6VTqkaMMCIsDPhnKw0YxQ&busi_data=eyJncm91cENvZGUiOiIxMDYzODA3MzA1IiwidG9rZW4iOiJLMEZRTFhoVmQxTWlnWkFGSzBiMWN6Mi9mZi80RDFJNWhEUWlya2Z3dzFBK0JmTlE0NmZaL2hjVTlBckw3eWpiIiwidWluIjoiMzc5NzE5Nzg4NCJ9&data=NXlrMhjVgcLCu5mUxenuqpegcZsH6JlpZUKheu92yjo5o5fYhk8ziWwaUShLpzDfJFFImoiVorE-i_toUdu1SA&svctype=4&tempid=h5_group_info"), new QqGroup("s195", "901252597", "https://qun.qq.com/universal-share/share?ac=1&authKey=KuBWXVLdH2RS5nzo47h8kgRt%2FZ0DgbooYHY64ZASkWZ5GQzPSCJv7ip91aGcJezG&busi_data=eyJncm91cENvZGUiOiI5MDEyNTI1OTciLCJ0b2tlbiI6IjZXUHVGWGRXSXZvdG4wSHQ1eE9rTkw1TkY3bjdxYlVkc0NnbGE0Z0NyOUpQWlZNci90NzAwMnlUZWN6czR1WU0iLCJ1aW4iOiIzNzk3MTk3ODg0In0%3D&data=3wqfCh6CJ5S1qtR-OF0jtb0VrbW7j7qfnAlJJxr72D0VYWBHkddyq72hOn0U_bOYeasq0nGleBX2Kfco4tZmBw&svctype=4&tempid=h5_group_info")});
    private static final List<DingGroup> dingGroups = CollectionsKt.listOf((Object[]) new DingGroup[]{new DingGroup("s196", "https://qr.dingtalk.com/action/joingroup?code=v1,k1,f7jtwFye7imqEwz7p5rZxilOXE5TU9QM8/jPHoeoZVduRVJIwrSsXmL8oFqU5ajJ&_dt_no_comment=1&origin=11"), new DingGroup("s197", "https://qr.dingtalk.com/action/joingroup?code=v1,k1,lOd7wDZD/lvPd3iOPfFqLClOXE5TU9QMCs3Cj6J0N9NuRVJIwrSsXmL8oFqU5ajJ&_dt_no_comment=1&origin=11"), new DingGroup("s198", "https://qr.dingtalk.com/action/joingroup?code=v1,k1,8cYH/BcSFwBckuyRvhR1sSlOXE5TU9QMOKET8C0Yfx1uRVJIwrSsXmL8oFqU5ajJ&_dt_no_comment=1&origin=11"), new DingGroup("s199", "https://qr.dingtalk.com/action/joingroup?code=v1,k1,XunXgSvTa8U9IvKSpRb1yClOXE5TU9QMkxfI7SHjLy5uRVJIwrSsXmL8oFqU5ajJ&_dt_no_comment=1&origin=11"), new DingGroup("s200", "https://qr.dingtalk.com/action/joingroup?code=v1,k1,poO8LxG/QMJwDbasHop7VilOXE5TU9QMAWv1QXLRvWFuRVJIwrSsXmL8oFqU5ajJ&_dt_no_comment=1&origin=11")});

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AboutPage$lambda$1(Backdrop backdrop, int i, Composer composer, int i2) {
        AboutPage(backdrop, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackgroundPicker$lambda$8(Backdrop backdrop, int i, String str, Function1 function1, Function1 function12, int i2, Composer composer, int i3) {
        BackgroundPicker(backdrop, i, str, function1, function12, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Divider$lambda$0(int i, Composer composer, int i2) {
        Divider(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GroupChip$lambda$0(String str, boolean z, Backdrop backdrop, Modifier modifier, Function0 function0, int i, int i2, Composer composer, int i3) {
        GroupChip(str, z, backdrop, modifier, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LangDialog$lambda$1(Backdrop backdrop, boolean z, Lang lang, Function0 function0, Function1 function1, int i, Composer composer, int i2) {
        LangDialog(backdrop, z, lang, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PresetDot$lambda$2(BgPreset bgPreset, boolean z, Modifier modifier, Function0 function0, int i, int i2, Composer composer, int i3) {
        PresetDot(bgPreset, z, modifier, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SectionLabel$lambda$0(String str, int i, Composer composer, int i2) {
        SectionLabel(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsPage$lambda$6(Backdrop backdrop, int i, String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i2, Lang lang, Function0 function0, Function0 function02, Function0 function03, int i3, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function1 function15, Function1 function16, Function1 function17, Function1 function18, Function1 function19, Function1 function110, Function1 function111, Function0 function04, Function0 function05, int i4, int i5, int i6, Composer composer, int i7) {
        SettingsPage(backdrop, i, str, z, z2, z3, z4, z5, i2, lang, function0, function02, function03, i3, function1, function12, function13, function14, function15, function16, function17, function18, function19, function110, function111, function04, function05, composer, RecomposeScopeImplKt.updateChangedFlags(i4 | 1), RecomposeScopeImplKt.updateChangedFlags(i5), RecomposeScopeImplKt.updateChangedFlags(i6));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SliderRow$lambda$3(String str, String str2, Function0 function0, ClosedFloatingPointRange closedFloatingPointRange, Function1 function1, Backdrop backdrop, Function1 function12, Function0 function02, int i, Composer composer, int i2) {
        SliderRow(str, str2, function0, closedFloatingPointRange, function1, backdrop, function12, function02, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ToggleRow$lambda$1(String str, String str2, boolean z, Backdrop backdrop, Function1 function1, int i, Composer composer, int i2) {
        ToggleRow(str, str2, z, backdrop, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void SettingsPage(final Backdrop backdrop, final int bgId, final String customBg, final boolean hideCodes, final boolean blockShots, final boolean unlockOnLaunch, final boolean secureActive, final boolean spaced, final int groupSize, final Lang lang, final Function0<Float> glassBlur, final Function0<Integer> glassCorner, final Function0<Float> glassOpacity, final int accountCount, final Function1<? super Integer, Unit> onBackground, final Function1<? super String, Unit> onCustomBg, final Function1<? super Boolean, Unit> onHideCodes, final Function1<? super Boolean, Unit> onBlockShots, final Function1<? super Boolean, Unit> onUnlockOnLaunch, final Function1<? super Boolean, Unit> onSpaced, final Function1<? super Integer, Unit> onGroupSize, Function1<? super Lang, Unit> onLanguage, final Function1<? super Float, Unit> onGlassBlur, final Function1<? super Integer, Unit> onGlassCorner, final Function1<? super Float, Unit> onGlassOpacity, final Function0<Unit> onGlassCommit, final Function0<Unit> onAdd, Composer $composer, final int $changed, final int $changed1, final int $changed2) {
        int $dirty;
        Composer $composer2;
        final Function1<? super Lang, Unit> function1;
        int $dirty2;
        Composer $composer3;
        Intrinsics.checkNotNullParameter(backdrop, "backdrop");
        Intrinsics.checkNotNullParameter(lang, "lang");
        Intrinsics.checkNotNullParameter(glassBlur, "glassBlur");
        Intrinsics.checkNotNullParameter(glassCorner, "glassCorner");
        Intrinsics.checkNotNullParameter(glassOpacity, "glassOpacity");
        Intrinsics.checkNotNullParameter(onBackground, "onBackground");
        Intrinsics.checkNotNullParameter(onCustomBg, "onCustomBg");
        Intrinsics.checkNotNullParameter(onHideCodes, "onHideCodes");
        Intrinsics.checkNotNullParameter(onBlockShots, "onBlockShots");
        Intrinsics.checkNotNullParameter(onUnlockOnLaunch, "onUnlockOnLaunch");
        Intrinsics.checkNotNullParameter(onSpaced, "onSpaced");
        Intrinsics.checkNotNullParameter(onGroupSize, "onGroupSize");
        Intrinsics.checkNotNullParameter(onLanguage, "onLanguage");
        Intrinsics.checkNotNullParameter(onGlassBlur, "onGlassBlur");
        Intrinsics.checkNotNullParameter(onGlassCorner, "onGlassCorner");
        Intrinsics.checkNotNullParameter(onGlassOpacity, "onGlassOpacity");
        Intrinsics.checkNotNullParameter(onGlassCommit, "onGlassCommit");
        Intrinsics.checkNotNullParameter(onAdd, "onAdd");
        Composer $composer4 = $composer.startRestartGroup(2070661666);
        ComposerKt.sourceInformation($composer4, "C(SettingsPage)N(backdrop,bgId,customBg,hideCodes,blockShots,unlockOnLaunch,secureActive,spaced,groupSize,lang,glassBlur,glassCorner,glassOpacity,accountCount,onBackground,onCustomBg,onHideCodes,onBlockShots,onUnlockOnLaunch,onSpaced,onGroupSize,onLanguage,onGlassBlur,onGlassCorner,onGlassOpacity,onGlassCommit,onAdd)104@4091L34,106@4142L6116,106@4131L6127,288@10410L20,289@10449L67,284@10297L225:SettingsPage.kt#uui60x");
        int $dirty1 = $changed1;
        int $dirty22 = $changed2;
        if (($changed & 6) == 0) {
            $dirty = $changed | (($changed & 8) == 0 ? $composer4.changed(backdrop) : $composer4.changedInstance(backdrop) ? 4 : 2);
        } else {
            $dirty = $changed;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer4.changed(bgId) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer4.changed(customBg) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer4.changed(hideCodes) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer4.changed(blockShots) ? 16384 : 8192;
        }
        if (($changed & ProfileVerifier.CompilationStatus.f213xf2722a21) == 0) {
            $dirty |= $composer4.changed(unlockOnLaunch) ? 131072 : 65536;
        }
        if (($changed & 1572864) == 0) {
            $dirty |= $composer4.changed(secureActive) ? 1048576 : 524288;
        }
        if (($changed & 12582912) == 0) {
            $dirty |= $composer4.changed(spaced) ? 8388608 : 4194304;
        }
        if (($changed & 100663296) == 0) {
            $dirty |= $composer4.changed(groupSize) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
        }
        if (($changed & 805306368) == 0) {
            $dirty |= $composer4.changed(lang.ordinal()) ? 536870912 : 268435456;
        }
        int $dirty3 = $dirty;
        if (($changed1 & 6) == 0) {
            $dirty1 |= $composer4.changedInstance(glassBlur) ? 4 : 2;
        }
        if (($changed1 & 48) == 0) {
            $dirty1 |= $composer4.changedInstance(glassCorner) ? 32 : 16;
        }
        if (($changed1 & 384) == 0) {
            $dirty1 |= $composer4.changedInstance(glassOpacity) ? 256 : 128;
        }
        if (($changed1 & 3072) == 0) {
            $dirty1 |= $composer4.changed(accountCount) ? 2048 : 1024;
        }
        if (($changed1 & 24576) == 0) {
            $dirty1 |= $composer4.changedInstance(onBackground) ? 16384 : 8192;
        }
        if (($changed1 & ProfileVerifier.CompilationStatus.f213xf2722a21) == 0) {
            $dirty1 |= $composer4.changedInstance(onCustomBg) ? 131072 : 65536;
        }
        if (($changed1 & 1572864) == 0) {
            $dirty1 |= $composer4.changedInstance(onHideCodes) ? 1048576 : 524288;
        }
        if ((12582912 & $changed1) == 0) {
            $dirty1 |= $composer4.changedInstance(onBlockShots) ? 8388608 : 4194304;
        }
        if ((100663296 & $changed1) == 0) {
            $dirty1 |= $composer4.changedInstance(onUnlockOnLaunch) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
        }
        if ((805306368 & $changed1) == 0) {
            $dirty1 |= $composer4.changedInstance(onSpaced) ? 536870912 : 268435456;
        }
        int $dirty12 = $dirty1;
        if (($changed2 & 6) == 0) {
            $dirty22 |= $composer4.changedInstance(onGroupSize) ? 4 : 2;
        }
        if (($changed2 & 48) == 0) {
            $dirty22 |= $composer4.changedInstance(onLanguage) ? 32 : 16;
        }
        if (($changed2 & 384) == 0) {
            $dirty22 |= $composer4.changedInstance(onGlassBlur) ? 256 : 128;
        }
        if (($changed2 & 3072) == 0) {
            $dirty22 |= $composer4.changedInstance(onGlassCorner) ? 2048 : 1024;
        }
        if (($changed2 & 24576) == 0) {
            $dirty22 |= $composer4.changedInstance(onGlassOpacity) ? 16384 : 8192;
        }
        if (($changed2 & ProfileVerifier.CompilationStatus.f213xf2722a21) == 0) {
            $dirty22 |= $composer4.changedInstance(onGlassCommit) ? 131072 : 65536;
        }
        if (($changed2 & 1572864) == 0) {
            $dirty22 |= $composer4.changedInstance(onAdd) ? 1048576 : 524288;
        }
        int $dirty23 = $dirty22;
        if ($composer4.shouldExecute((($dirty3 & 306783379) == 306783378 && (306783379 & $dirty12) == 306783378 && ($dirty23 & 599187) == 599186) ? false : true, $dirty3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2070661666, $dirty3, $dirty12, "com.db.glassauth.SettingsPage (SettingsPage.kt:103)");
            }
            ComposerKt.sourceInformationMarkerStart($composer4, 1336028996, "CC(remember):SettingsPage.kt#9igjgp");
            Object rememberedValue = $composer4.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                $dirty2 = $dirty3;
                $composer3 = $composer4;
                Object mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer4.updateRememberedValue(mutableStateOf$default);
                rememberedValue = mutableStateOf$default;
            } else {
                $dirty2 = $dirty3;
                $composer3 = $composer4;
            }
            final MutableState langOpen$delegate = (MutableState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            int $dirty4 = $dirty2;
            Composer $composer5 = $composer3;
            UiKt.PageColumn(0, null, null, ComposableLambdaKt.rememberComposableLambda(95835869, true, new Function3() { // from class: com.db.glassauth.SettingsPageKt$$ExternalSyntheticLambda37
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit SettingsPage$lambda$3;
                    SettingsPage$lambda$3 = SettingsPageKt.SettingsPage$lambda$3(Backdrop.this, bgId, customBg, onBackground, onCustomBg, unlockOnLaunch, onUnlockOnLaunch, hideCodes, onHideCodes, blockShots, onBlockShots, secureActive, lang, langOpen$delegate, glassBlur, onGlassBlur, onGlassCommit, glassCorner, onGlassCorner, glassOpacity, onGlassOpacity, spaced, onSpaced, groupSize, onGroupSize, onAdd, accountCount, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return SettingsPage$lambda$3;
                }
            }, $composer5, 54), $composer5, 3072, 7);
            boolean SettingsPage$lambda$1 = SettingsPage$lambda$1(langOpen$delegate);
            ComposerKt.sourceInformationMarkerStart($composer5, 1336231190, "CC(remember):SettingsPage.kt#9igjgp");
            Object rememberedValue2 = $composer5.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                Object obj = new Function0() { // from class: com.db.glassauth.SettingsPageKt$$ExternalSyntheticLambda38
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit SettingsPage$lambda$4$0;
                        SettingsPage$lambda$4$0 = SettingsPageKt.SettingsPage$lambda$4$0(MutableState.this);
                        return SettingsPage$lambda$4$0;
                    }
                };
                $composer5.updateRememberedValue(obj);
                rememberedValue2 = obj;
            }
            Function0 function0 = (Function0) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd($composer5);
            ComposerKt.sourceInformationMarkerStart($composer5, 1336232485, "CC(remember):SettingsPage.kt#9igjgp");
            boolean z = ($dirty23 & 112) == 32;
            Object rememberedValue3 = $composer5.rememberedValue();
            if (z || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                function1 = onLanguage;
                Object obj2 = new Function1() { // from class: com.db.glassauth.SettingsPageKt$$ExternalSyntheticLambda39
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        Unit SettingsPage$lambda$5$0;
                        SettingsPage$lambda$5$0 = SettingsPageKt.SettingsPage$lambda$5$0(Function1.this, langOpen$delegate, (Lang) obj3);
                        return SettingsPage$lambda$5$0;
                    }
                };
                $composer5.updateRememberedValue(obj2);
                rememberedValue3 = obj2;
            } else {
                function1 = onLanguage;
            }
            ComposerKt.sourceInformationMarkerEnd($composer5);
            LangDialog(backdrop, SettingsPage$lambda$1, lang, function0, (Function1) rememberedValue3, $composer5, ($dirty4 & 14) | 3072 | (($dirty4 >> 21) & 896));
            $composer2 = $composer5;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2 = $composer4;
            function1 = onLanguage;
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            final Function1<? super Lang, Unit> function12 = function1;
            endRestartGroup.updateScope(new Function2() { // from class: com.db.glassauth.SettingsPageKt$$ExternalSyntheticLambda40
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    Unit SettingsPage$lambda$6;
                    SettingsPage$lambda$6 = SettingsPageKt.SettingsPage$lambda$6(Backdrop.this, bgId, customBg, hideCodes, blockShots, unlockOnLaunch, secureActive, spaced, groupSize, lang, glassBlur, glassCorner, glassOpacity, accountCount, onBackground, onCustomBg, onHideCodes, onBlockShots, onUnlockOnLaunch, onSpaced, onGroupSize, function12, onGlassBlur, onGlassCorner, onGlassOpacity, onGlassCommit, onAdd, $changed, $changed1, $changed2, (Composer) obj3, ((Integer) obj4).intValue());
                    return SettingsPage$lambda$6;
                }
            });
        }
    }

    private static final boolean SettingsPage$lambda$1(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SettingsPage$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsPage$lambda$3(final Backdrop $backdrop, int $bgId, String $customBg, Function1 $onBackground, Function1 $onCustomBg, final boolean $unlockOnLaunch, final Function1 $onUnlockOnLaunch, final boolean $hideCodes, final Function1 $onHideCodes, final boolean $blockShots, final Function1 $onBlockShots, final boolean $secureActive, final Lang $lang, final MutableState $langOpen$delegate, final Function0 $glassBlur, final Function1 $onGlassBlur, final Function0 $onGlassCommit, final Function0 $glassCorner, final Function1 $onGlassCorner, final Function0 $glassOpacity, final Function1 $onGlassOpacity, final boolean $spaced, final Function1 $onSpaced, final int $groupSize, final Function1 $onGroupSize, final Function0 $onAdd, final int $accountCount, ColumnScope PageColumn, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(PageColumn, "$this$PageColumn");
        ComposerKt.sourceInformation($composer, "C107@4181L12,107@4152L42,108@4232L15,108@4203L45,110@4258L23,111@4310L1567,111@4290L1587,159@5887L23,160@5919L192,168@6121L23,169@6173L990,169@6153L1010,195@7173L23,196@7225L1139,196@7205L1159,232@8374L23,233@8426L908,233@8406L928,259@9344L23,260@9396L856,260@9376L876:SettingsPage.kt#uui60x");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(95835869, $changed, -1, "com.db.glassauth.SettingsPage.<anonymous> (SettingsPage.kt:107)");
            }
            BasicTextKt.m1676BasicTextRWo7tUw(LocKt.m334S("s101"), (Modifier) null, UiKt.titleStyle($composer, 0), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer, 0, PointerIconCompat.TYPE_ZOOM_IN);
            BasicTextKt.m1676BasicTextRWo7tUw(LocKt.m334S("s113"), (Modifier) null, UiKt.subtitleStyle($composer, 0), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer, 0, PointerIconCompat.TYPE_ZOOM_IN);
            SectionLabel(LocKt.m334S("s114"), $composer, 0);
            UiKt.GlassCard($backdrop, 0, ComposableLambdaKt.rememberComposableLambda(-882333170, true, new Function3() { // from class: com.db.glassauth.SettingsPageKt$$ExternalSyntheticLambda48
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit SettingsPage$lambda$3$0;
                    SettingsPage$lambda$3$0 = SettingsPageKt.SettingsPage$lambda$3$0($unlockOnLaunch, $backdrop, $onUnlockOnLaunch, $hideCodes, $onHideCodes, $blockShots, $onBlockShots, $secureActive, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return SettingsPage$lambda$3$0;
                }
            }, $composer, 54), $composer, 384, 2);
            SectionLabel(LocKt.m334S("s127"), $composer, 0);
            BackgroundPicker($backdrop, $bgId, $customBg, $onBackground, $onCustomBg, $composer, 0);
            SectionLabel(LocKt.m334S("s128"), $composer, 0);
            UiKt.GlassCard($backdrop, 0, ComposableLambdaKt.rememberComposableLambda(571606327, true, new Function3() { // from class: com.db.glassauth.SettingsPageKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit SettingsPage$lambda$3$1;
                    SettingsPage$lambda$3$1 = SettingsPageKt.SettingsPage$lambda$3$1(Lang.this, $langOpen$delegate, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return SettingsPage$lambda$3$1;
                }
            }, $composer, 54), $composer, 384, 2);
            SectionLabel(LocKt.m334S("s131"), $composer, 0);
            UiKt.GlassCard($backdrop, 0, ComposableLambdaKt.rememberComposableLambda(-1895861930, true, new Function3() { // from class: com.db.glassauth.SettingsPageKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit SettingsPage$lambda$3$2;
                    SettingsPage$lambda$3$2 = SettingsPageKt.SettingsPage$lambda$3$2(Function0.this, $backdrop, $onGlassBlur, $onGlassCommit, $glassCorner, $onGlassCorner, $glassOpacity, $onGlassOpacity, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return SettingsPage$lambda$3$2;
                }
            }, $composer, 54), $composer, 384, 2);
            SectionLabel(LocKt.m334S("s138"), $composer, 0);
            UiKt.GlassCard($backdrop, 0, ComposableLambdaKt.rememberComposableLambda(-68362891, true, new Function3() { // from class: com.db.glassauth.SettingsPageKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit SettingsPage$lambda$3$3;
                    SettingsPage$lambda$3$3 = SettingsPageKt.SettingsPage$lambda$3$3($spaced, $backdrop, $onSpaced, $groupSize, $onGroupSize, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return SettingsPage$lambda$3$3;
                }
            }, $composer, 54), $composer, 384, 2);
            SectionLabel(LocKt.m334S("s141"), $composer, 0);
            UiKt.GlassCard($backdrop, 0, ComposableLambdaKt.rememberComposableLambda(1759136148, true, new Function3() { // from class: com.db.glassauth.SettingsPageKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit SettingsPage$lambda$3$4;
                    SettingsPage$lambda$3$4 = SettingsPageKt.SettingsPage$lambda$3$4(Function0.this, $backdrop, $accountCount, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return SettingsPage$lambda$3$4;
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
    public static final Unit SettingsPage$lambda$3$0(boolean $unlockOnLaunch, Backdrop $backdrop, Function1 $onUnlockOnLaunch, boolean $hideCodes, Function1 $onHideCodes, boolean $blockShots, Function1 $onBlockShots, boolean $secureActive, ColumnScope GlassCard, Composer $composer, int $changed) {
        String m334S;
        long Color;
        Intrinsics.checkNotNullParameter(GlassCard, "$this$GlassCard");
        ComposerKt.sourceInformation($composer, "C112@4324L216,119@4553L9,120@4575L206,127@4794L9,128@4816L208,135@5037L29,138@5178L511,151@5702L30,155@5839L14,152@5745L122:SettingsPage.kt#uui60x");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-882333170, $changed, -1, "com.db.glassauth.SettingsPage.<anonymous>.<anonymous> (SettingsPage.kt:112)");
            }
            ToggleRow(LocKt.m334S("s115"), LocKt.m334S("s116"), $unlockOnLaunch, $backdrop, $onUnlockOnLaunch, $composer, 0);
            Divider($composer, 0);
            ToggleRow(LocKt.m334S("s117"), LocKt.m334S("s118"), $hideCodes, $backdrop, $onHideCodes, $composer, 0);
            Divider($composer, 0);
            ToggleRow(LocKt.m334S("s119"), LocKt.m334S("s120"), $blockShots, $backdrop, $onBlockShots, $composer, 0);
            SpacerKt.Spacer(SizeKt.m1315height3ABfNKs(Modifier.INSTANCE, C0781Dp.m5779constructorimpl(8)), $composer, 6);
            boolean consistent = $blockShots == $secureActive;
            if ($blockShots && $secureActive) {
                m334S = LocKt.m334S("s121");
            } else if (!$blockShots || $secureActive) {
                m334S = ($blockShots || !$secureActive) ? LocKt.m334S("s124") : LocKt.m334S("s123");
            } else {
                m334S = LocKt.m334S("s122");
            }
            if (consistent) {
                $composer.startReplaceGroup(-1813579341);
                ComposerKt.sourceInformation($composer, "146@5543L7");
                ProvidableCompositionLocal<Palette> localPalette = UiKt.getLocalPalette();
                ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = $composer.consume(localPalette);
                ComposerKt.sourceInformationMarkerEnd($composer);
                Color = ((Palette) consume).m6315getLabel0d7_KjU();
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-1813578977);
                $composer.endReplaceGroup();
                Color = ColorKt.Color(4292911152L);
            }
            BasicTextKt.m1676BasicTextRWo7tUw(m334S, (Modifier) null, new TextStyle(Color, TextUnitKt.getSp(12), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(17), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646140, (DefaultConstructorMarker) null), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer, 0, PointerIconCompat.TYPE_ZOOM_IN);
            SpacerKt.Spacer(SizeKt.m1315height3ABfNKs(Modifier.INSTANCE, C0781Dp.m5779constructorimpl(10)), $composer, 6);
            BasicTextKt.m1676BasicTextRWo7tUw(LocKt.m334S("s125") + LocKt.m334S("s126"), (Modifier) null, UiKt.captionStyle($composer, 0), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer, 0, PointerIconCompat.TYPE_ZOOM_IN);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0262  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit SettingsPage$lambda$3$1(com.db.glassauth.Lang r99, final androidx.compose.runtime.MutableState r100, androidx.compose.foundation.layout.ColumnScope r101, androidx.compose.runtime.Composer r102, int r103) {
        /*
            Method dump skipped, instructions count: 1127
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.db.glassauth.SettingsPageKt.SettingsPage$lambda$3$1(com.db.glassauth.Lang, androidx.compose.runtime.MutableState, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsPage$lambda$3$1$1$0(MutableState $langOpen$delegate) {
        SettingsPage$lambda$2($langOpen$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsPage$lambda$3$2(Function0 $glassBlur, Backdrop $backdrop, Function1 $onGlassBlur, Function0 $onGlassCommit, final Function0 $glassCorner, final Function1 $onGlassCorner, Function0 $glassOpacity, Function1 $onGlassOpacity, ColumnScope GlassCard, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(GlassCard, "$this$GlassCard");
        ComposerKt.sourceInformation($composer, "C202@7412L27,197@7239L333,208@7586L9,212@7712L27,214@7799L27,216@7892L34,209@7608L374,219@7995L9,225@8196L22,220@8017L337:SettingsPage.kt#uui60x");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1895861930, $changed, -1, "com.db.glassauth.SettingsPage.<anonymous>.<anonymous> (SettingsPage.kt:197)");
            }
            String m334S = LocKt.m334S("s132");
            String m334S2 = LocKt.m334S("s133");
            ClosedFloatingPointRange<Float> rangeTo = RangesKt.rangeTo(0.0f, 40.0f);
            ComposerKt.sourceInformationMarkerStart($composer, -857175215, "CC(remember):SettingsPage.kt#9igjgp");
            Object rememberedValue = $composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                Object obj = new Function1() { // from class: com.db.glassauth.SettingsPageKt$$ExternalSyntheticLambda31
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        String SettingsPage$lambda$3$2$0$0;
                        SettingsPage$lambda$3$2$0$0 = SettingsPageKt.SettingsPage$lambda$3$2$0$0(((Float) obj2).floatValue());
                        return SettingsPage$lambda$3$2$0$0;
                    }
                };
                $composer.updateRememberedValue(obj);
                rememberedValue = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            SliderRow(m334S, m334S2, $glassBlur, rangeTo, (Function1) rememberedValue, $backdrop, $onGlassBlur, $onGlassCommit, $composer, 24576);
            Divider($composer, 0);
            String m334S3 = LocKt.m334S("s134");
            String m334S4 = LocKt.m334S("s135");
            ComposerKt.sourceInformationMarkerStart($composer, -857165615, "CC(remember):SettingsPage.kt#9igjgp");
            boolean changed = $composer.changed($glassCorner);
            Object rememberedValue2 = $composer.rememberedValue();
            if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                Object obj2 = new Function0() { // from class: com.db.glassauth.SettingsPageKt$$ExternalSyntheticLambda32
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        float SettingsPage$lambda$3$2$1$0;
                        SettingsPage$lambda$3$2$1$0 = SettingsPageKt.SettingsPage$lambda$3$2$1$0(Function0.this);
                        return Float.valueOf(SettingsPage$lambda$3$2$1$0);
                    }
                };
                $composer.updateRememberedValue(obj2);
                rememberedValue2 = obj2;
            }
            Function0 function0 = (Function0) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd($composer);
            ClosedFloatingPointRange<Float> rangeTo2 = RangesKt.rangeTo(8.0f, 40.0f);
            ComposerKt.sourceInformationMarkerStart($composer, -857162831, "CC(remember):SettingsPage.kt#9igjgp");
            Object rememberedValue3 = $composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                Object obj3 = new Function1() { // from class: com.db.glassauth.SettingsPageKt$$ExternalSyntheticLambda34
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj4) {
                        String SettingsPage$lambda$3$2$2$0;
                        SettingsPage$lambda$3$2$2$0 = SettingsPageKt.SettingsPage$lambda$3$2$2$0(((Float) obj4).floatValue());
                        return SettingsPage$lambda$3$2$2$0;
                    }
                };
                $composer.updateRememberedValue(obj3);
                rememberedValue3 = obj3;
            }
            Function1 function1 = (Function1) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerStart($composer, -857159848, "CC(remember):SettingsPage.kt#9igjgp");
            boolean changed2 = $composer.changed($onGlassCorner);
            Object rememberedValue4 = $composer.rememberedValue();
            if (changed2 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                Object obj4 = new Function1() { // from class: com.db.glassauth.SettingsPageKt$$ExternalSyntheticLambda35
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj5) {
                        Unit SettingsPage$lambda$3$2$3$0;
                        SettingsPage$lambda$3$2$3$0 = SettingsPageKt.SettingsPage$lambda$3$2$3$0(Function1.this, ((Float) obj5).floatValue());
                        return SettingsPage$lambda$3$2$3$0;
                    }
                };
                $composer.updateRememberedValue(obj4);
                rememberedValue4 = obj4;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            SliderRow(m334S3, m334S4, function0, rangeTo2, function1, $backdrop, (Function1) rememberedValue4, $onGlassCommit, $composer, 24576);
            Divider($composer, 0);
            String m334S5 = LocKt.m334S("s136");
            String m334S6 = LocKt.m334S("s137");
            ClosedFloatingPointRange<Float> rangeTo3 = RangesKt.rangeTo(0.2f, 1.6f);
            ComposerKt.sourceInformationMarkerStart($composer, -857150132, "CC(remember):SettingsPage.kt#9igjgp");
            Object rememberedValue5 = $composer.rememberedValue();
            if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                Object obj5 = new Function1() { // from class: com.db.glassauth.SettingsPageKt$$ExternalSyntheticLambda36
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj6) {
                        String SettingsPage$lambda$3$2$4$0;
                        SettingsPage$lambda$3$2$4$0 = SettingsPageKt.SettingsPage$lambda$3$2$4$0(((Float) obj6).floatValue());
                        return SettingsPage$lambda$3$2$4$0;
                    }
                };
                $composer.updateRememberedValue(obj5);
                rememberedValue5 = obj5;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            SliderRow(m334S5, m334S6, $glassOpacity, rangeTo3, (Function1) rememberedValue5, $backdrop, $onGlassOpacity, $onGlassCommit, $composer, 24576);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String SettingsPage$lambda$3$2$0$0(float it) {
        return MathKt.roundToInt(it) + " dp";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float SettingsPage$lambda$3$2$1$0(Function0 $glassCorner) {
        return ((Number) $glassCorner.invoke()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String SettingsPage$lambda$3$2$2$0(float it) {
        return MathKt.roundToInt(it) + " dp";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsPage$lambda$3$2$3$0(Function1 $onGlassCorner, float it) {
        $onGlassCorner.invoke(Integer.valueOf(MathKt.roundToInt(it)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String SettingsPage$lambda$3$2$4$0(float it) {
        String format = String.format("%.2f×", Arrays.copyOf(new Object[]{Float.valueOf(it)}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit SettingsPage$lambda$3$3(boolean r46, com.kyant.backdrop.Backdrop r47, kotlin.jvm.functions.Function1 r48, int r49, final kotlin.jvm.functions.Function1 r50, androidx.compose.foundation.layout.ColumnScope r51, androidx.compose.runtime.Composer r52, int r53) {
        /*
            Method dump skipped, instructions count: 749
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.db.glassauth.SettingsPageKt.SettingsPage$lambda$3$3(boolean, com.kyant.backdrop.Backdrop, kotlin.jvm.functions.Function1, int, kotlin.jvm.functions.Function1, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsPage$lambda$3$3$0$0$0$0(Function1 $onGroupSize, int $n) {
        $onGroupSize.invoke(Integer.valueOf($n));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:22:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit SettingsPage$lambda$3$4(kotlin.jvm.functions.Function0 r99, com.kyant.backdrop.Backdrop r100, int r101, androidx.compose.foundation.layout.ColumnScope r102, androidx.compose.runtime.Composer r103, int r104) {
        /*
            Method dump skipped, instructions count: 966
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.db.glassauth.SettingsPageKt.SettingsPage$lambda$3$4(kotlin.jvm.functions.Function0, com.kyant.backdrop.Backdrop, int, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsPage$lambda$4$0(MutableState $langOpen$delegate) {
        SettingsPage$lambda$2($langOpen$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsPage$lambda$5$0(Function1 $onLanguage, MutableState $langOpen$delegate, Lang it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SettingsPage$lambda$2($langOpen$delegate, false);
        $onLanguage.invoke(it);
        return Unit.INSTANCE;
    }

    private static final TextStyle groupTagStyle(Composer $composer, int $changed) {
        ComposerKt.sourceInformationMarkerStart($composer, -61594995, "C(groupTagStyle)298@10604L7:SettingsPage.kt#uui60x");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-61594995, $changed, -1, "com.db.glassauth.groupTagStyle (SettingsPage.kt:297)");
        }
        ProvidableCompositionLocal<Palette> localPalette = UiKt.getLocalPalette();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object consume = $composer.consume(localPalette);
        ComposerKt.sourceInformationMarkerEnd($composer);
        TextStyle textStyle = new TextStyle(((Palette) consume).m6315getLabel0d7_KjU(), TextUnitKt.getSp(11), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        return textStyle;
    }

    private static final void SectionLabel(final String text, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(2021763427);
        ComposerKt.sourceInformation($composer2, "C(SectionLabel)N(text)308@10825L7,304@10700L228:SettingsPage.kt#uui60x");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(text) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (!$composer2.shouldExecute(($dirty2 & 3) != 2, $dirty2 & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2021763427, $dirty2, -1, "com.db.glassauth.SectionLabel (SettingsPage.kt:303)");
            }
            Modifier m1281paddingqDBjuR0$default = PaddingKt.m1281paddingqDBjuR0$default(Modifier.INSTANCE, C0781Dp.m5779constructorimpl(4), 0.0f, 0.0f, 0.0f, 14, null);
            ProvidableCompositionLocal<Palette> localPalette = UiKt.getLocalPalette();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = $composer2.consume(localPalette);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            BasicTextKt.m1676BasicTextRWo7tUw(text, m1281paddingqDBjuR0$default, new TextStyle(((Palette) consume).m6315getLabel0d7_KjU(), TextUnitKt.getSp(12), FontWeight.INSTANCE.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer2, ($dirty2 & 14) | 48, PointerIconCompat.TYPE_TOP_RIGHT_DIAGONAL_DOUBLE_ARROW);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.db.glassauth.SettingsPageKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SectionLabel$lambda$0;
                    SectionLabel$lambda$0 = SettingsPageKt.SectionLabel$lambda$0(text, $changed, (Composer) obj, ((Integer) obj2).intValue());
                    return SectionLabel$lambda$0;
                }
            });
        }
    }

    private static final void Divider(Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(493383010);
        ComposerKt.sourceInformation($composer2, "C(Divider)323@11148L7,317@10972L253:SettingsPage.kt#uui60x");
        if (!$composer2.shouldExecute($changed != 0, $changed & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(493383010, $changed, -1, "com.db.glassauth.Divider (SettingsPage.kt:316)");
            }
            Modifier m1315height3ABfNKs = SizeKt.m1315height3ABfNKs(PaddingKt.m1279paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, C0781Dp.m5779constructorimpl(10), 1, null), C0781Dp.m5779constructorimpl(1));
            ProvidableCompositionLocal<Palette> localPalette = UiKt.getLocalPalette();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = $composer2.consume(localPalette);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            SpacerKt.Spacer(BackgroundKt.m702backgroundbw27NRU$default(m1315height3ABfNKs, ColorKt.Color(((Palette) consume).isLight() ? 336598563 : 352321535), null, 2, null), $composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.db.glassauth.SettingsPageKt$$ExternalSyntheticLambda41
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Divider$lambda$0;
                    Divider$lambda$0 = SettingsPageKt.Divider$lambda$0($changed, (Composer) obj, ((Integer) obj2).intValue());
                    return Divider$lambda$0;
                }
            });
        }
    }

    private static final void GroupChip(final String text, final boolean selected, final Backdrop backdrop, Modifier modifier, final Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
        Function0<Unit> function02;
        Composer $composer2;
        final Modifier modifier2;
        Modifier modifier3;
        Composer $composer3 = $composer.startRestartGroup(1985250202);
        ComposerKt.sourceInformation($composer3, "C(GroupChip)N(text,selected,backdrop,modifier,onClick)337@11424L104:SettingsPage.kt#uui60x");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(text) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(selected) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= ($changed & 512) == 0 ? $composer3.changed(backdrop) : $composer3.changedInstance(backdrop) ? 256 : 128;
        }
        int i2 = i & 8;
        if (i2 != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer3.changed(modifier) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            function02 = function0;
            $dirty |= $composer3.changedInstance(function02) ? 16384 : 8192;
        } else {
            function02 = function0;
        }
        int $dirty2 = $dirty;
        if (!$composer3.shouldExecute(($dirty2 & 9363) != 9362, $dirty2 & 1)) {
            $composer2 = $composer3;
            $composer2.skipToGroupEnd();
            modifier2 = modifier;
        } else {
            if (i2 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1985250202, $dirty2, -1, "com.db.glassauth.GroupChip (SettingsPage.kt:336)");
            }
            UiKt.GlassChip(text, selected, backdrop, modifier3, function02, $composer3, ($dirty2 & 14) | ($dirty2 & 112) | ($dirty2 & 896) | ($dirty2 & 7168) | (57344 & $dirty2), 0);
            $composer2 = $composer3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier3;
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.db.glassauth.SettingsPageKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit GroupChip$lambda$0;
                    GroupChip$lambda$0 = SettingsPageKt.GroupChip$lambda$0(text, selected, backdrop, modifier2, function0, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                    return GroupChip$lambda$0;
                }
            });
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:94:0x054d, code lost:
    
        if (r9 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L121;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0539  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x049a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x03db  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0494  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0536  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0545  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x05b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void ToggleRow(final java.lang.String r98, final java.lang.String r99, final boolean r100, final com.kyant.backdrop.Backdrop r101, final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r102, androidx.compose.runtime.Composer r103, final int r104) {
        /*
            Method dump skipped, instructions count: 1495
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.db.glassauth.SettingsPageKt.ToggleRow(java.lang.String, java.lang.String, boolean, com.kyant.backdrop.Backdrop, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ToggleRow$lambda$0$1$0(Function1 $onChange, boolean $checked) {
        $onChange.invoke(Boolean.valueOf(!$checked));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ToggleRow$lambda$0$2$0$0(boolean $checked) {
        return $checked;
    }

    public static final void AboutPage(final Backdrop backdrop, Composer $composer, final int $changed) {
        Intrinsics.checkNotNullParameter(backdrop, "backdrop");
        Composer $composer2 = $composer.startRestartGroup(-1766718897);
        ComposerKt.sourceInformation($composer2, "C(AboutPage)N(backdrop)373@12563L6855,373@12552L6866:SettingsPage.kt#uui60x");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(backdrop) : $composer2.changedInstance(backdrop) ? 4 : 2;
        }
        if (!$composer2.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1766718897, $dirty, -1, "com.db.glassauth.AboutPage (SettingsPage.kt:372)");
            }
            UiKt.PageColumn(0, null, null, ComposableLambdaKt.rememberComposableLambda(-1164774540, true, new Function3() { // from class: com.db.glassauth.SettingsPageKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit AboutPage$lambda$0;
                    AboutPage$lambda$0 = SettingsPageKt.AboutPage$lambda$0(Backdrop.this, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return AboutPage$lambda$0;
                }
            }, $composer2, 54), $composer2, 3072, 7);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.db.glassauth.SettingsPageKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AboutPage$lambda$1;
                    AboutPage$lambda$1 = SettingsPageKt.AboutPage$lambda$1(Backdrop.this, $changed, (Composer) obj, ((Integer) obj2).intValue());
                    return AboutPage$lambda$1;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AboutPage$lambda$0(final Backdrop $backdrop, ColumnScope PageColumn, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(PageColumn, "$this$PageColumn");
        ComposerKt.sourceInformation($composer, "C374@12602L12,374@12573L42,377@12737L15,375@12624L138,380@12772L469,397@13251L469,414@13730L501,432@14261L5151,432@14241L5171:SettingsPage.kt#uui60x");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1164774540, $changed, -1, "com.db.glassauth.AboutPage.<anonymous> (SettingsPage.kt:374)");
            }
            BasicTextKt.m1676BasicTextRWo7tUw(LocKt.m334S("s102"), (Modifier) null, UiKt.titleStyle($composer, 0), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer, 0, PointerIconCompat.TYPE_ZOOM_IN);
            String format = String.format(LocKt.m334S("s144"), Arrays.copyOf(new Object[]{BuildConfig.VERSION_NAME, Integer.valueOf(BuildConfig.VERSION_CODE)}, 2));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            BasicTextKt.m1676BasicTextRWo7tUw(format, (Modifier) null, UiKt.subtitleStyle($composer, 0), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer, 0, PointerIconCompat.TYPE_ZOOM_IN);
            UiKt.GlassCard($backdrop, 0, ComposableSingletons$SettingsPageKt.INSTANCE.m6283getLambda$1392625181$GlassAuth_app_debug(), $composer, 384, 2);
            UiKt.GlassCard($backdrop, 0, ComposableSingletons$SettingsPageKt.INSTANCE.m6284getLambda$1422189734$GlassAuth_app_debug(), $composer, 384, 2);
            UiKt.GlassCard($backdrop, 0, ComposableSingletons$SettingsPageKt.INSTANCE.getLambda$508041115$GlassAuth_app_debug(), $composer, 384, 2);
            UiKt.GlassCard($backdrop, 0, ComposableLambdaKt.rememberComposableLambda(-1856695332, true, new Function3() { // from class: com.db.glassauth.SettingsPageKt$$ExternalSyntheticLambda25
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit AboutPage$lambda$0$0;
                    AboutPage$lambda$0$0 = SettingsPageKt.AboutPage$lambda$0$0(Backdrop.this, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return AboutPage$lambda$0$0;
                }
            }, $composer, 54), $composer, 384, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AboutPage$lambda$0$0(Backdrop $backdrop, ColumnScope GlassCard, Composer $composer, int $changed) {
        Composer composer = $composer;
        Intrinsics.checkNotNullParameter(GlassCard, "$this$GlassCard");
        ComposerKt.sourceInformation(composer, "C436@14389L7,433@14275L248,441@14536L29,442@14607L14,442@14578L44,443@14635L30,444@14701L7,445@14750L15,445@14721L45,446@14779L29,478@16081L27,477@16041L993,504@17047L29,535@18344L15,535@18315L45,536@18373L29,538@18455L21,537@18415L987:SettingsPage.kt#uui60x");
        if (!composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1856695332, $changed, -1, "com.db.glassauth.AboutPage.<anonymous>.<anonymous> (SettingsPage.kt:433)");
            }
            String m334S = LocKt.m334S("s155");
            ProvidableCompositionLocal<Palette> localPalette = UiKt.getLocalPalette();
            ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = $composer.consume(localPalette);
            ComposerKt.sourceInformationMarkerEnd($composer);
            BasicTextKt.m1676BasicTextRWo7tUw(m334S, (Modifier) null, new TextStyle(((Palette) consume).m6312getBody0d7_KjU(), TextUnitKt.getSp(15), FontWeight.INSTANCE.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, composer, 0, PointerIconCompat.TYPE_ZOOM_IN);
            SpacerKt.Spacer(SizeKt.m1315height3ABfNKs(Modifier.INSTANCE, C0781Dp.m5779constructorimpl(6)), composer, 6);
            int i = 6;
            BasicTextKt.m1676BasicTextRWo7tUw(LocKt.m334S("s156"), (Modifier) null, UiKt.captionStyle(composer, 0), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, composer, 0, PointerIconCompat.TYPE_ZOOM_IN);
            SpacerKt.Spacer(SizeKt.m1315height3ABfNKs(Modifier.INSTANCE, C0781Dp.m5779constructorimpl(12)), composer, 6);
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume2 = $composer.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer);
            Context ctx = (Context) consume2;
            Context ctx2 = ctx;
            BasicTextKt.m1676BasicTextRWo7tUw(LocKt.m334S("s157"), (Modifier) null, groupTagStyle(composer, 0), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, composer, 0, PointerIconCompat.TYPE_ZOOM_IN);
            SpacerKt.Spacer(SizeKt.m1315height3ABfNKs(Modifier.INSTANCE, C0781Dp.m5779constructorimpl(7)), composer, 6);
            composer.startReplaceGroup(-1872766806);
            ComposerKt.sourceInformation(composer, "*449@14909L27,452@15052L916,448@14865L1103,475@15985L29");
            for (final QqGroup qqGroup : qqGroups) {
                ComposerKt.sourceInformationMarkerStart(composer, 1288145903, "CC(remember):SettingsPage.kt#9igjgp");
                final Context ctx3 = ctx2;
                boolean changedInstance = composer.changedInstance(ctx3) | composer.changed(qqGroup);
                Object rememberedValue = $composer.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    Object obj = new Function0() { // from class: com.db.glassauth.SettingsPageKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit AboutPage$lambda$0$0$0$0$0;
                            AboutPage$lambda$0$0$0$0$0 = SettingsPageKt.AboutPage$lambda$0$0$0$0$0(ctx3, qqGroup);
                            return AboutPage$lambda$0$0$0$0$0;
                        }
                    };
                    $composer.updateRememberedValue(obj);
                    rememberedValue = obj;
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                ctx2 = ctx3;
                int i2 = i;
                Composer composer2 = composer;
                LiquidButtonKt.m6434LiquidButtonFg7CxbU((Function0) rememberedValue, $backdrop, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, 0L, 0L, 0.0f, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1140859703, true, new Function3() { // from class: com.db.glassauth.SettingsPageKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        Unit AboutPage$lambda$0$0$0$1;
                        AboutPage$lambda$0$0$0$1 = SettingsPageKt.AboutPage$lambda$0$0$0$1(QqGroup.this, (RowScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                        return AboutPage$lambda$0$0$0$1;
                    }
                }, composer, 54), composer2, 100663680, 248);
                composer = composer2;
                SpacerKt.Spacer(SizeKt.m1315height3ABfNKs(Modifier.INSTANCE, C0781Dp.m5779constructorimpl(8)), composer, i2);
                i = i2;
            }
            int i3 = i;
            final Context ctx4 = ctx2;
            composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart(composer, -1872727945, "CC(remember):SettingsPage.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(ctx4);
            Object rememberedValue2 = $composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                Object obj2 = new Function0() { // from class: com.db.glassauth.SettingsPageKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit AboutPage$lambda$0$0$1$0;
                        AboutPage$lambda$0$0$1$0 = SettingsPageKt.AboutPage$lambda$0$0$1$0(ctx4);
                        return AboutPage$lambda$0$0$1$0;
                    }
                };
                $composer.updateRememberedValue(obj2);
                rememberedValue2 = obj2;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            String str = "CC(remember):SettingsPage.kt#9igjgp";
            LiquidButtonKt.m6434LiquidButtonFg7CxbU((Function0) rememberedValue2, $backdrop, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, 0L, 0L, 0.0f, 0.0f, ComposableSingletons$SettingsPageKt.INSTANCE.getLambda$1994399409$GlassAuth_app_debug(), $composer, 100663680, 248);
            Composer composer3 = $composer;
            SpacerKt.Spacer(SizeKt.m1315height3ABfNKs(Modifier.INSTANCE, C0781Dp.m5779constructorimpl(8)), composer3, i3);
            composer3.startReplaceGroup(-1872694162);
            ComposerKt.sourceInformation(composer3, "*507@17179L32,510@17327L915,506@17135L1107,533@18259L29");
            for (final DingGroup dingGroup : dingGroups) {
                String str2 = str;
                ComposerKt.sourceInformationMarkerStart(composer3, -1313253253, str2);
                boolean changedInstance3 = composer3.changedInstance(ctx4) | composer3.changed(dingGroup);
                Object rememberedValue3 = $composer.rememberedValue();
                if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    Object obj3 = new Function0() { // from class: com.db.glassauth.SettingsPageKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit AboutPage$lambda$0$0$2$0$0;
                            AboutPage$lambda$0$0$2$0$0 = SettingsPageKt.AboutPage$lambda$0$0$2$0$0(ctx4, dingGroup);
                            return AboutPage$lambda$0$0$2$0$0;
                        }
                    };
                    $composer.updateRememberedValue(obj3);
                    rememberedValue3 = obj3;
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                LiquidButtonKt.m6434LiquidButtonFg7CxbU((Function0) rememberedValue3, $backdrop, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, 0L, 0L, 0.0f, 0.0f, ComposableLambdaKt.rememberComposableLambda(-604197744, true, new Function3() { // from class: com.db.glassauth.SettingsPageKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj4, Object obj5, Object obj6) {
                        Unit AboutPage$lambda$0$0$2$1;
                        AboutPage$lambda$0$0$2$1 = SettingsPageKt.AboutPage$lambda$0$0$2$1(DingGroup.this, (RowScope) obj4, (Composer) obj5, ((Integer) obj6).intValue());
                        return AboutPage$lambda$0$0$2$1;
                    }
                }, composer3, 54), $composer, 100663680, 248);
                composer3 = $composer;
                SpacerKt.Spacer(SizeKt.m1315height3ABfNKs(Modifier.INSTANCE, C0781Dp.m5779constructorimpl(8)), composer3, i3);
                str = str2;
            }
            composer3.endReplaceGroup();
            BasicTextKt.m1676BasicTextRWo7tUw(LocKt.m334S("s161"), (Modifier) null, groupTagStyle(composer3, 0), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, composer3, 0, PointerIconCompat.TYPE_ZOOM_IN);
            SpacerKt.Spacer(SizeKt.m1315height3ABfNKs(Modifier.INSTANCE, C0781Dp.m5779constructorimpl(7)), composer3, i3);
            ComposerKt.sourceInformationMarkerStart(composer3, -1872651983, str);
            boolean changedInstance4 = composer3.changedInstance(ctx4);
            Object rememberedValue4 = $composer.rememberedValue();
            if (changedInstance4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                Object obj4 = new Function0() { // from class: com.db.glassauth.SettingsPageKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit AboutPage$lambda$0$0$3$0;
                        AboutPage$lambda$0$0$3$0 = SettingsPageKt.AboutPage$lambda$0$0$3$0(ctx4);
                        return AboutPage$lambda$0$0$3$0;
                    }
                };
                $composer.updateRememberedValue(obj4);
                rememberedValue4 = obj4;
            }
            ComposerKt.sourceInformationMarkerEnd(composer3);
            LiquidButtonKt.m6434LiquidButtonFg7CxbU((Function0) rememberedValue4, $backdrop, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, 0L, 0L, 0.0f, 0.0f, ComposableSingletons$SettingsPageKt.INSTANCE.m6282getLambda$1003285478$GlassAuth_app_debug(), composer3, 100663680, 248);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AboutPage$lambda$0$0$0$0$0(Context $ctx, QqGroup $group) {
        openQqGroup($ctx, $group);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:22:0x026e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit AboutPage$lambda$0$0$0$1(com.db.glassauth.QqGroup r94, androidx.compose.foundation.layout.RowScope r95, androidx.compose.runtime.Composer r96, int r97) {
        /*
            Method dump skipped, instructions count: 632
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.db.glassauth.SettingsPageKt.AboutPage$lambda$0$0$0$1(com.db.glassauth.QqGroup, androidx.compose.foundation.layout.RowScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AboutPage$lambda$0$0$1$0(Context $ctx) {
        openTencentChannel($ctx);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AboutPage$lambda$0$0$2$0$0(Context $ctx, DingGroup $group) {
        openDingTalk($ctx, $group.getUrl());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0270  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit AboutPage$lambda$0$0$2$1(com.db.glassauth.DingGroup r94, androidx.compose.foundation.layout.RowScope r95, androidx.compose.runtime.Composer r96, int r97) {
        /*
            Method dump skipped, instructions count: 634
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.db.glassauth.SettingsPageKt.AboutPage$lambda$0$0$2$1(com.db.glassauth.DingGroup, androidx.compose.foundation.layout.RowScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AboutPage$lambda$0$0$3$0(Context $ctx) {
        openFacebook($ctx);
        return Unit.INSTANCE;
    }

    private static final boolean isQqInstalled(Context context) {
        try {
            context.getPackageManager().getPackageInfo("com.tencent.mobileqq", 0);
            return true;
        } catch (Throwable th) {
            return false;
        }
    }

    private static final void openQqGroup(Context context, QqGroup group) {
        if (isQqInstalled(context)) {
            Uri deepLink = Uri.parse("mqqapi://card/show_pslcard?src_type=internal&version=1&uin=" + group.getCode() + "&card_type=group&source=qrcode");
            try {
                context.startActivity(new Intent("android.intent.action.VIEW", deepLink));
                return;
            } catch (Throwable th) {
                try {
                    Intent launch = context.getPackageManager().getLaunchIntentForPackage("com.tencent.mobileqq");
                    if (launch != null) {
                        context.startActivity(launch);
                        String format = String.format(LocKt.m334S("s163"), Arrays.copyOf(new Object[]{group.getCode()}, 1));
                        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
                        Toast.makeText(context, format, 1).show();
                        copyGroupCode(context, group.getCode());
                        return;
                    }
                } catch (Throwable th2) {
                }
            }
        }
        copyGroupCode(context, group.getCode());
        try {
            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(group.getShareUrl())));
            String format2 = String.format(LocKt.m334S("s164"), Arrays.copyOf(new Object[]{group.getCode()}, 1));
            Intrinsics.checkNotNullExpressionValue(format2, "format(...)");
            Toast.makeText(context, format2, 1).show();
        } catch (Throwable th3) {
            String format3 = String.format(LocKt.m334S("s165"), Arrays.copyOf(new Object[]{group.getCode()}, 1));
            Intrinsics.checkNotNullExpressionValue(format3, "format(...)");
            Toast.makeText(context, format3, 1).show();
        }
    }

    private static final void copyGroupCode(Context context, String code) {
        Object systemService = context.getSystemService("clipboard");
        ClipboardManager cm = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
        if (cm != null) {
            cm.setPrimaryClip(ClipData.newPlainText(LocKt.m334S("s166"), code));
        }
    }

    private static final void LangDialog(final Backdrop backdrop, final boolean visible, final Lang current, final Function0<Unit> function0, final Function1<? super Lang, Unit> function1, Composer $composer, final int $changed) {
        boolean z;
        Function0<Unit> function02;
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(302219170);
        ComposerKt.sourceInformation($composer3, "C(LangDialog)N(backdrop,visible,current,onDismiss,onPick)642@22503L7,643@22562L1617,643@22515L1664:SettingsPage.kt#uui60x");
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
            $dirty |= $composer3.changed(current.ordinal()) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            function02 = function0;
            $dirty |= $composer3.changedInstance(function02) ? 2048 : 1024;
        } else {
            function02 = function0;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 16384 : 8192;
        }
        int $dirty2 = $dirty;
        if (!$composer3.shouldExecute(($dirty2 & 9363) != 9362, $dirty2 & 1)) {
            $composer2 = $composer3;
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(302219170, $dirty2, -1, "com.db.glassauth.LangDialog (SettingsPage.kt:641)");
            }
            ProvidableCompositionLocal<Palette> localPalette = UiKt.getLocalPalette();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = $composer3.consume(localPalette);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Palette p = (Palette) consume;
            UiKt.GlassDialogFrame(backdrop, z, function02, ComposableLambdaKt.rememberComposableLambda(1282760043, true, new Function3() { // from class: com.db.glassauth.SettingsPageKt$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit LangDialog$lambda$0;
                    LangDialog$lambda$0 = SettingsPageKt.LangDialog$lambda$0(Palette.this, current, function1, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return LangDialog$lambda$0;
                }
            }, $composer3, 54), $composer3, ($dirty2 & 14) | 3072 | ($dirty2 & 112) | (($dirty2 >> 3) & 896));
            $composer2 = $composer3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.db.glassauth.SettingsPageKt$$ExternalSyntheticLambda23
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit LangDialog$lambda$1;
                    LangDialog$lambda$1 = SettingsPageKt.LangDialog$lambda$1(Backdrop.this, visible, current, function0, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                    return LangDialog$lambda$1;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0188, code lost:
    
        if (r5 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0345  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit LangDialog$lambda$0(com.db.glassauth.Palette r71, com.db.glassauth.Lang r72, kotlin.jvm.functions.Function1 r73, androidx.compose.foundation.layout.ColumnScope r74, androidx.compose.runtime.Composer r75, int r76) {
        /*
            Method dump skipped, instructions count: 1135
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.db.glassauth.SettingsPageKt.LangDialog$lambda$0(com.db.glassauth.Palette, com.db.glassauth.Lang, kotlin.jvm.functions.Function1, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LangDialog$lambda$0$0$1$0(Function1 $onPick, Lang $item) {
        $onPick.invoke($item);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x01bb, code lost:
    
        if (r4 != androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L76;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void BackgroundPicker(final com.kyant.backdrop.Backdrop r24, final int r25, final java.lang.String r26, final kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r27, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r28, androidx.compose.runtime.Composer r29, final int r30) {
        /*
            Method dump skipped, instructions count: 549
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.db.glassauth.SettingsPageKt.BackgroundPicker(com.kyant.backdrop.Backdrop, int, java.lang.String, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int):void");
    }

    private static final boolean BackgroundPicker$lambda$1(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BackgroundPicker$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean BackgroundPicker$lambda$4(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BackgroundPicker$lambda$5(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackgroundPicker$lambda$6$0(CoroutineScope $scope, MutableState $loading$delegate, Context $ctx, Function1 $onCustomBg, Uri uri) {
        if (uri != null) {
            BackgroundPicker$lambda$2($loading$delegate, true);
            BuildersKt__Builders_commonKt.launch$default($scope, null, null, new SettingsPageKt$BackgroundPicker$picker$1$1$1($ctx, uri, $onCustomBg, $loading$delegate, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x044c, code lost:
    
        if (r2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x039a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit BackgroundPicker$lambda$7(final com.db.glassauth.Palette r82, final java.lang.String r83, final androidx.activity.compose.ManagedActivityResultLauncher r84, com.kyant.backdrop.Backdrop r85, final int r86, final kotlin.jvm.functions.Function1 r87, final androidx.compose.runtime.MutableState r88, final androidx.compose.runtime.MutableState r89, androidx.compose.foundation.layout.ColumnScope r90, androidx.compose.runtime.Composer r91, int r92) {
        /*
            Method dump skipped, instructions count: 1387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.db.glassauth.SettingsPageKt.BackgroundPicker$lambda$7(com.db.glassauth.Palette, java.lang.String, androidx.activity.compose.ManagedActivityResultLauncher, com.kyant.backdrop.Backdrop, int, kotlin.jvm.functions.Function1, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x03b5 A[LOOP:1: B:69:0x03b3->B:70:0x03b5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit BackgroundPicker$lambda$7$0(int r69, final kotlin.jvm.functions.Function1 r70, java.util.List r71, boolean r72, androidx.compose.runtime.Composer r73, int r74) {
        /*
            Method dump skipped, instructions count: 1056
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.db.glassauth.SettingsPageKt.BackgroundPicker$lambda$7$0(int, kotlin.jvm.functions.Function1, java.util.List, boolean, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackgroundPicker$lambda$7$0$0$0$0$0$0(Function1 $onPick, BgPreset $preset) {
        $onPick.invoke(Integer.valueOf($preset.getId()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0172 A[LOOP:0: B:21:0x016c->B:23:0x0172, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x01c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit BackgroundPicker$lambda$7$1(kotlin.jvm.functions.Function4 r33, androidx.compose.animation.AnimatedVisibilityScope r34, androidx.compose.runtime.Composer r35, int r36) {
        /*
            Method dump skipped, instructions count: 467
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.db.glassauth.SettingsPageKt.BackgroundPicker$lambda$7$1(kotlin.jvm.functions.Function4, androidx.compose.animation.AnimatedVisibilityScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    private static final float BackgroundPicker$lambda$7$2(State<Float> state) {
        return ((Number) state.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackgroundPicker$lambda$7$4$0(MutableState $expanded$delegate) {
        BackgroundPicker$lambda$5($expanded$delegate, !BackgroundPicker$lambda$4($expanded$delegate));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackgroundPicker$lambda$7$5$0$0(long $chevColor, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float w = Float.intBitsToFloat((int) (Canvas.mo3642getSizeNHjbRc() >> 32));
        float h = Float.intBitsToFloat((int) (Canvas.mo3642getSizeNHjbRc() & 4294967295L));
        float f = h * 0.72f;
        DrawScope.m3628drawLineNGM6Ib0$default(Canvas, $chevColor, Offset.m2810constructorimpl((Float.floatToRawIntBits(0.12f * w) << 32) | (Float.floatToRawIntBits(h * 0.34f) & 4294967295L)), Offset.m2810constructorimpl((Float.floatToRawIntBits(w * 0.5f) << 32) | (Float.floatToRawIntBits(f) & 4294967295L)), Canvas.mo864toPx0680j_4(C0781Dp.m5779constructorimpl((float) 1.6d)), StrokeCap.INSTANCE.m3434getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
        DrawScope.m3628drawLineNGM6Ib0$default(Canvas, $chevColor, Offset.m2810constructorimpl((Float.floatToRawIntBits(0.5f * w) << 32) | (Float.floatToRawIntBits(0.72f * h) & 4294967295L)), Offset.m2810constructorimpl((Float.floatToRawIntBits(0.88f * w) << 32) | (Float.floatToRawIntBits(0.34f * h) & 4294967295L)), Canvas.mo864toPx0680j_4(C0781Dp.m5779constructorimpl((float) 1.6d)), StrokeCap.INSTANCE.m3434getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackgroundPicker$lambda$7$6$0(ManagedActivityResultLauncher $picker) {
        $picker.launch("image/*");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackgroundPicker$lambda$7$7(String $customBg, Palette $p, MutableState $loading$delegate, RowScope LiquidButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(LiquidButton, "$this$LiquidButton");
        ComposerKt.sourceInformation($composer, "C826@29382L244:SettingsPage.kt#uui60x");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2047354371, $changed, -1, "com.db.glassauth.BackgroundPicker.<anonymous>.<anonymous> (SettingsPage.kt:826)");
            }
            BasicTextKt.m1676BasicTextRWo7tUw(LocKt.m334S(BackgroundPicker$lambda$1($loading$delegate) ? "s171" : "s259"), (Modifier) null, new TextStyle($customBg != null ? Color.INSTANCE.m3099getWhite0d7_KjU() : $p.m6312getBody0d7_KjU(), TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 0, 0, (ColorProducer) null, (TextAutoSize) null, $composer, 0, PointerIconCompat.TYPE_ZOOM_IN);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x04bb  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x06b5  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x06be  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x06cd  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x06d7  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x06e7  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x072e  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0738  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0748  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0753  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0763  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x07fc  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0808  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x083a  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0930  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0850 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:170:0x080c  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0755  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x074a  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x073a  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0730  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x06d9  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x06cf  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x06c0  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x06b7  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x04d1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0348  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void SliderRow(final java.lang.String r160, final java.lang.String r161, final kotlin.jvm.functions.Function0<java.lang.Float> r162, final kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r163, final kotlin.jvm.functions.Function1<? super java.lang.Float, java.lang.String> r164, final com.kyant.backdrop.Backdrop r165, final kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> r166, final kotlin.jvm.functions.Function0<kotlin.Unit> r167, androidx.compose.runtime.Composer r168, final int r169) {
        /*
            Method dump skipped, instructions count: 2392
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.db.glassauth.SettingsPageKt.SliderRow(java.lang.String, java.lang.String, kotlin.jvm.functions.Function0, kotlin.ranges.ClosedFloatingPointRange, kotlin.jvm.functions.Function1, com.kyant.backdrop.Backdrop, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult SliderRow$lambda$1$0(final Function0 $onCommit, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.db.glassauth.SettingsPageKt$SliderRow$lambda$1$0$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                Function0.this.invoke();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SliderRow$lambda$2$1$0(Function1 $onChange, Function0 $value, float $step, ClosedFloatingPointRange $range, Function0 $onCommit) {
        $onChange.invoke(RangesKt.coerceIn(Float.valueOf(((Number) $value.invoke()).floatValue() - $step), (ClosedFloatingPointRange<Float>) $range));
        $onCommit.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SliderRow$lambda$2$2$0(Function1 $onChange, Function0 $value, float $step, ClosedFloatingPointRange $range, Function0 $onCommit) {
        $onChange.invoke(RangesKt.coerceIn(Float.valueOf(((Number) $value.invoke()).floatValue() + $step), (ClosedFloatingPointRange<Float>) $range));
        $onCommit.invoke();
        return Unit.INSTANCE;
    }

    private static final void openFacebook(Context context) {
        Uri uri = Uri.parse(FACEBOOK_URL);
        try {
            context.startActivity(new Intent("android.intent.action.VIEW", uri).setPackage("com.facebook.katana"));
        } catch (Throwable th) {
            try {
                context.startActivity(new Intent("android.intent.action.VIEW", uri));
            } catch (Throwable th2) {
                copyGroupCode(context, FACEBOOK_URL);
                Toast.makeText(context, LocKt.m334S("s177"), 1).show();
            }
        }
    }

    private static final void openDingTalk(Context context, String url) {
        Uri uri = Uri.parse(url);
        try {
            context.startActivity(new Intent("android.intent.action.VIEW", uri).setPackage("com.alibaba.android.rimet"));
        } catch (Throwable th) {
            try {
                context.startActivity(new Intent("android.intent.action.VIEW", uri));
            } catch (Throwable th2) {
                copyGroupCode(context, url);
                Toast.makeText(context, LocKt.m334S("s178"), 1).show();
            }
        }
    }

    private static final void openTencentChannel(Context context) {
        Uri uri = Uri.parse(CHANNEL_URL);
        if (isQqInstalled(context)) {
            try {
                context.startActivity(new Intent("android.intent.action.VIEW", uri).setPackage("com.tencent.mobileqq"));
                return;
            } catch (Throwable th) {
            }
        }
        try {
            context.startActivity(new Intent("android.intent.action.VIEW", uri));
        } catch (Throwable th2) {
            copyGroupCode(context, CHANNEL_URL);
            Toast.makeText(context, LocKt.m334S("s179"), 1).show();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x026e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void PresetDot(final com.db.glassauth.BgPreset r79, final boolean r80, androidx.compose.p000ui.Modifier r81, final kotlin.jvm.functions.Function0<kotlin.Unit> r82, androidx.compose.runtime.Composer r83, final int r84, final int r85) {
        /*
            Method dump skipped, instructions count: 957
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.db.glassauth.SettingsPageKt.PresetDot(com.db.glassauth.BgPreset, boolean, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int, int):void");
    }
}
