package com.db.glassauth;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Backup.kt */
@Metadata(m338d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006Ê\u0001\f\b\b\u0012\b\b\t\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0007"}, m339d2 = {"Lcom/db/glassauth/BackupException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "<init>", "(Ljava/lang/String;)V", "GlassAuth:app_debug", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m340k = 1, m341mv = {2, 4, 0}, m343xi = 48)
/* loaded from: classes3.dex */
public final class BackupException extends Exception {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BackupException(String message) {
        super(message);
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
