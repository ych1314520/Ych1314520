package com.db.glassauth;

import android.content.Context;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: Data.kt */
@Metadata(m338d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\fJ\u001c\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0010"}, m339d2 = {"Lcom/db/glassauth/AuthStore;", "", "<init>", "()V", "PREFS", "", "KEY", "SEP", "load", "", "Lcom/db/glassauth/Account;", "context", "Landroid/content/Context;", "save", "", AuthStore.KEY, "GlassAuth:app_debug", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m340k = 1, m341mv = {2, 4, 0}, m343xi = 48)
/* loaded from: classes3.dex */
public final class AuthStore {
    public static final int $stable = 0;
    public static final AuthStore INSTANCE = new AuthStore();
    private static final String KEY = "list";
    private static final String PREFS = "glass_auth_accounts";
    private static final String SEP = "\u0001";

    private AuthStore() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0100, code lost:
    
        if (r0 == null) goto L35;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x012d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.db.glassauth.Account> load(android.content.Context r39) {
        /*
            Method dump skipped, instructions count: 405
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.db.glassauth.AuthStore.load(android.content.Context):java.util.List");
    }

    public final void save(Context context, List<Account> list) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "list");
        String text = CollectionsKt.joinToString$default(list, "\n", null, null, 0, null, new Function1() { // from class: com.db.glassauth.AuthStore$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                CharSequence save$lambda$0;
                save$lambda$0 = AuthStore.save$lambda$0((Account) obj);
                return save$lambda$0;
            }
        }, 30, null);
        context.getSharedPreferences(PREFS, 0).edit().putString(KEY, text).apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence save$lambda$0(Account a) {
        Intrinsics.checkNotNullParameter(a, "a");
        return CollectionsKt.joinToString$default(CollectionsKt.listOf(Long.valueOf(a.getId()), a.getIssuer(), a.getAccount(), a.getSecret(), Integer.valueOf(a.getDigits()), Integer.valueOf(a.getPeriod()), a.getType(), a.getAlgorithm(), Long.valueOf(a.getCounter()), StringsKt.replace$default(a.getPin(), SEP, " ", false, 4, (Object) null)), SEP, null, null, 0, null, null, 62, null);
    }
}
