package com.db.glassauth;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.Uri;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.core.view.ViewCompat;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.BinaryBitmap;
import com.google.zxing.DecodeHintType;
import com.google.zxing.MultiFormatReader;
import com.google.zxing.RGBLuminanceSource;
import com.google.zxing.common.GlobalHistogramBinarizer;
import com.google.zxing.common.HybridBinarizer;
import java.io.InputStream;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p005io.CloseableKt;
import kotlin.text.StringsKt;

/* compiled from: Qr.kt */
@Metadata(m338d1 = {"\u0000>\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u001c\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0000\u001a\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0000\u001a1\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u0005H\u0001b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011¢\u0006\u0002\u0010\r\u001a$\u0010\u0012\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u0005H\u0002\u001a\u0018\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u0005H\u0002\u001a\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0019\u001a\u00020\u0001H\u0002\u001a\u001a\u0010\u001c\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0000¨\u0006\u001d"}, m339d2 = {"encodeQrBitmap", "Landroid/graphics/Bitmap;", "text", "", "size", "", "otpAuthUri", "account", "Lcom/db/glassauth/Account;", "QrImage", "", "content", "sizeDp", "(Ljava/lang/String;ILandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "loadSampledBitmap", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "maxSide", "rotate", "bitmap", "degrees", "decodeBitmap", "decodeQrFromUri", "GlassAuth:app_debug"}, m340k = 2, m341mv = {2, 4, 0}, m343xi = 48)
/* loaded from: classes3.dex */
public final class QrKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QrImage$lambda$2(String str, int i, int i2, int i3, Composer composer, int i4) {
        QrImage(str, i, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Bitmap encodeQrBitmap$default(String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 720;
        }
        return encodeQrBitmap(str, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final android.graphics.Bitmap encodeQrBitmap(java.lang.String r10, int r11) {
        /*
            java.lang.String r0 = "text"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            kotlin.Result$Companion r0 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L8a
            r0 = 0
            r1 = 3
            kotlin.Pair[] r1 = new kotlin.Pair[r1]     // Catch: java.lang.Throwable -> L8a
            com.google.zxing.EncodeHintType r2 = com.google.zxing.EncodeHintType.MARGIN     // Catch: java.lang.Throwable -> L8a
            r3 = 1
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L8a
            kotlin.Pair r2 = kotlin.TuplesKt.m346to(r2, r4)     // Catch: java.lang.Throwable -> L8a
            r4 = 0
            r1[r4] = r2     // Catch: java.lang.Throwable -> L8a
            com.google.zxing.EncodeHintType r2 = com.google.zxing.EncodeHintType.CHARACTER_SET     // Catch: java.lang.Throwable -> L8a
            java.lang.String r4 = "UTF-8"
            kotlin.Pair r2 = kotlin.TuplesKt.m346to(r2, r4)     // Catch: java.lang.Throwable -> L8a
            r1[r3] = r2     // Catch: java.lang.Throwable -> L8a
            com.google.zxing.EncodeHintType r2 = com.google.zxing.EncodeHintType.ERROR_CORRECTION     // Catch: java.lang.Throwable -> L8a
            com.google.zxing.qrcode.decoder.ErrorCorrectionLevel r3 = com.google.zxing.qrcode.decoder.ErrorCorrectionLevel.M     // Catch: java.lang.Throwable -> L8a
            kotlin.Pair r2 = kotlin.TuplesKt.m346to(r2, r3)     // Catch: java.lang.Throwable -> L8a
            r3 = 2
            r1[r3] = r2     // Catch: java.lang.Throwable -> L8a
            java.util.Map r1 = kotlin.collections.MapsKt.mapOf(r1)     // Catch: java.lang.Throwable -> L8a
            r7 = r1
            com.google.zxing.MultiFormatWriter r2 = new com.google.zxing.MultiFormatWriter     // Catch: java.lang.Throwable -> L8a
            r2.<init>()     // Catch: java.lang.Throwable -> L8a
            com.google.zxing.BarcodeFormat r4 = com.google.zxing.BarcodeFormat.QR_CODE     // Catch: java.lang.Throwable -> L8a
            r6 = r11
            r3 = r10
            r5 = r11
            com.google.zxing.common.BitMatrix r10 = r2.encode(r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L87
            int r11 = r10.getWidth()     // Catch: java.lang.Throwable -> L87
            int r1 = r10.getHeight()     // Catch: java.lang.Throwable -> L87
            int r11 = r11 * r1
            int[] r11 = new int[r11]     // Catch: java.lang.Throwable -> L87
            r1 = 0
            int r2 = r10.getHeight()     // Catch: java.lang.Throwable -> L87
        L53:
            if (r1 >= r2) goto L74
            r4 = 0
            int r6 = r10.getWidth()     // Catch: java.lang.Throwable -> L87
        L5a:
            if (r4 >= r6) goto L71
            int r8 = r10.getWidth()     // Catch: java.lang.Throwable -> L87
            int r8 = r8 * r1
            int r8 = r8 + r4
            boolean r9 = r10.get(r4, r1)     // Catch: java.lang.Throwable -> L87
            if (r9 == 0) goto L6b
            r9 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            goto L6c
        L6b:
            r9 = -1
        L6c:
            r11[r8] = r9     // Catch: java.lang.Throwable -> L87
            int r4 = r4 + 1
            goto L5a
        L71:
            int r1 = r1 + 1
            goto L53
        L74:
            int r1 = r10.getWidth()     // Catch: java.lang.Throwable -> L87
            int r2 = r10.getHeight()     // Catch: java.lang.Throwable -> L87
            android.graphics.Bitmap$Config r4 = android.graphics.Bitmap.Config.ARGB_8888     // Catch: java.lang.Throwable -> L87
            android.graphics.Bitmap r1 = android.graphics.Bitmap.createBitmap(r11, r1, r2, r4)     // Catch: java.lang.Throwable -> L87
            java.lang.Object r10 = kotlin.Result.m6506constructorimpl(r1)     // Catch: java.lang.Throwable -> L87
            goto L98
        L87:
            r0 = move-exception
            r10 = r0
            goto L8e
        L8a:
            r0 = move-exception
            r3 = r10
            r5 = r11
            r10 = r0
        L8e:
            kotlin.Result$Companion r11 = kotlin.Result.INSTANCE
            java.lang.Object r10 = kotlin.ResultKt.createFailure(r10)
            java.lang.Object r10 = kotlin.Result.m6506constructorimpl(r10)
        L98:
            boolean r11 = kotlin.Result.m6512isFailureimpl(r10)
            if (r11 == 0) goto L9f
            r10 = 0
        L9f:
            android.graphics.Bitmap r10 = (android.graphics.Bitmap) r10
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.db.glassauth.QrKt.encodeQrBitmap(java.lang.String, int):android.graphics.Bitmap");
    }

    private static final String otpAuthUri$enc(String s) {
        String encode = URLEncoder.encode(s, "UTF-8");
        Intrinsics.checkNotNullExpressionValue(encode, "encode(...)");
        return StringsKt.replace$default(encode, "+", "%20", false, 4, (Object) null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static final String otpAuthUri(Account account) {
        String str;
        Intrinsics.checkNotNullParameter(account, "account");
        String label = otpAuthUri$enc(account.getIssuer()) + ":" + otpAuthUri$enc(account.getAccount());
        StringBuilder sb = new StringBuilder();
        String type = account.getType();
        switch (type.hashCode()) {
            case -737882127:
                if (type.equals(DataKt.TYPE_YANDEX)) {
                    str = "otpauth://yandex/";
                    break;
                }
                str = "otpauth://totp/";
                break;
            case 3208643:
                if (type.equals(DataKt.TYPE_HOTP)) {
                    str = "otpauth://hotp/";
                    break;
                }
                str = "otpauth://totp/";
                break;
            case 3357598:
                if (type.equals(DataKt.TYPE_MOTP)) {
                    str = "otpauth://motp/";
                    break;
                }
                str = "otpauth://totp/";
                break;
            case 94623709:
                if (type.equals(DataKt.TYPE_CHARS)) {
                    str = "otpauth://chars/";
                    break;
                }
                str = "otpauth://totp/";
                break;
            case 109760848:
                if (type.equals(DataKt.TYPE_STEAM)) {
                    str = "otpauth://steam/";
                    break;
                }
                str = "otpauth://totp/";
                break;
            default:
                str = "otpauth://totp/";
                break;
        }
        sb.append(str);
        sb.append(label);
        sb.append("?secret=");
        sb.append(account.getSecret());
        sb.append("&issuer=");
        sb.append(otpAuthUri$enc(account.getIssuer()));
        if (account.isTimed()) {
            sb.append("&period=");
            sb.append(account.getPeriod());
        }
        if (!account.isSteam()) {
            if (account.isHotp()) {
                sb.append("&counter=");
                sb.append(account.getCounter());
            }
            sb.append("&digits=");
            sb.append(account.getDigits());
            sb.append("&algorithm=");
            sb.append(account.getAlgorithm());
        }
        if (account.getPin().length() > 0) {
            sb.append("&pin=");
            sb.append(otpAuthUri$enc(account.getPin()));
        }
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x022d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void QrImage(final java.lang.String r43, int r44, androidx.compose.runtime.Composer r45, final int r46, final int r47) {
        /*
            Method dump skipped, instructions count: 625
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.db.glassauth.QrKt.QrImage(java.lang.String, int, androidx.compose.runtime.Composer, int, int):void");
    }

    static /* synthetic */ Bitmap loadSampledBitmap$default(Context context, Uri uri, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 1800;
        }
        return loadSampledBitmap(context, uri, i);
    }

    private static final Bitmap loadSampledBitmap(Context context, Uri uri, int maxSide) {
        Object m6506constructorimpl;
        Bitmap bitmap;
        InputStream inputStream;
        Bitmap bitmap2;
        ContentResolver resolver = context.getContentResolver();
        BitmapFactory.Options bounds = new BitmapFactory.Options();
        bounds.inJustDecodeBounds = true;
        try {
            Result.Companion companion = Result.INSTANCE;
            InputStream openInputStream = resolver.openInputStream(uri);
            if (openInputStream != null) {
                inputStream = openInputStream;
                try {
                    bitmap2 = BitmapFactory.decodeStream(inputStream, null, bounds);
                    CloseableKt.closeFinally(inputStream, null);
                } finally {
                }
            } else {
                bitmap2 = null;
            }
            Result.m6506constructorimpl(bitmap2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m6506constructorimpl(ResultKt.createFailure(th));
        }
        int sample = 1;
        while (Math.max(bounds.outWidth, bounds.outHeight) / sample > maxSide) {
            sample *= 2;
        }
        BitmapFactory.Options opts = new BitmapFactory.Options();
        opts.inSampleSize = sample;
        try {
            Result.Companion companion3 = Result.INSTANCE;
            InputStream openInputStream2 = resolver.openInputStream(uri);
            if (openInputStream2 != null) {
                inputStream = openInputStream2;
                try {
                    bitmap = BitmapFactory.decodeStream(inputStream, null, opts);
                    CloseableKt.closeFinally(inputStream, null);
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            } else {
                bitmap = null;
            }
            m6506constructorimpl = Result.m6506constructorimpl(bitmap);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            m6506constructorimpl = Result.m6506constructorimpl(ResultKt.createFailure(th2));
        }
        return (Bitmap) (Result.m6512isFailureimpl(m6506constructorimpl) ? null : m6506constructorimpl);
    }

    private static final Bitmap rotate(Bitmap bitmap, int degrees) {
        if (degrees == 0) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        matrix.postRotate(degrees);
        Bitmap bitmap2 = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        Intrinsics.checkNotNullExpressionValue(bitmap2, "createBitmap(...)");
        return bitmap2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final String decodeBitmap(Bitmap bitmap) {
        Object m6506constructorimpl;
        Object m6506constructorimpl2;
        Object m6506constructorimpl3;
        Object m6506constructorimpl4;
        Object m6506constructorimpl5;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width > 0 && height > 0) {
            int[] pixels = new int[width * height];
            bitmap.getPixels(pixels, 0, width, 0, 0, width, height);
            MultiFormatReader reader = new MultiFormatReader();
            reader.setHints(MapsKt.mapOf(TuplesKt.m346to(DecodeHintType.POSSIBLE_FORMATS, CollectionsKt.listOf(BarcodeFormat.QR_CODE)), TuplesKt.m346to(DecodeHintType.TRY_HARDER, true), TuplesKt.m346to(DecodeHintType.CHARACTER_SET, "UTF-8")));
            RGBLuminanceSource source = new RGBLuminanceSource(width, height, pixels);
            BinaryBitmap[] binaryBitmapArr = new BinaryBitmap[2];
            try {
                Result.Companion companion = Result.INSTANCE;
                m6506constructorimpl = Result.m6506constructorimpl(new BinaryBitmap(new HybridBinarizer(source)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                m6506constructorimpl = Result.m6506constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m6512isFailureimpl(m6506constructorimpl)) {
                m6506constructorimpl = null;
            }
            binaryBitmapArr[0] = m6506constructorimpl;
            try {
                Result.Companion companion3 = Result.INSTANCE;
                m6506constructorimpl2 = Result.m6506constructorimpl(new BinaryBitmap(new GlobalHistogramBinarizer(source)));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                m6506constructorimpl2 = Result.m6506constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m6512isFailureimpl(m6506constructorimpl2)) {
                m6506constructorimpl2 = null;
            }
            binaryBitmapArr[1] = m6506constructorimpl2;
            List<BinaryBitmap> candidates = CollectionsKt.listOf((Object[]) binaryBitmapArr);
            for (BinaryBitmap candidate : candidates) {
                if (candidate != null) {
                    try {
                        Result.Companion companion5 = Result.INSTANCE;
                        m6506constructorimpl5 = Result.m6506constructorimpl(reader.decodeWithState(candidate));
                    } catch (Throwable th3) {
                        Result.Companion companion6 = Result.INSTANCE;
                        m6506constructorimpl5 = Result.m6506constructorimpl(ResultKt.createFailure(th3));
                    }
                    if (Result.m6512isFailureimpl(m6506constructorimpl5)) {
                        m6506constructorimpl5 = null;
                    }
                    com.google.zxing.Result result = (com.google.zxing.Result) m6506constructorimpl5;
                    if (result != null) {
                        return result.getText();
                    }
                }
            }
            int length = pixels.length;
            int[] inverted = new int[length];
            for (int i = 0; i < length; i++) {
                inverted[i] = pixels[i] ^ ViewCompat.MEASURED_SIZE_MASK;
            }
            try {
                Result.Companion companion7 = Result.INSTANCE;
                m6506constructorimpl3 = Result.m6506constructorimpl(new BinaryBitmap(new HybridBinarizer(new RGBLuminanceSource(width, height, inverted))));
            } catch (Throwable th4) {
                Result.Companion companion8 = Result.INSTANCE;
                m6506constructorimpl3 = Result.m6506constructorimpl(ResultKt.createFailure(th4));
            }
            if (Result.m6512isFailureimpl(m6506constructorimpl3)) {
                m6506constructorimpl3 = null;
            }
            BinaryBitmap binaryBitmap = (BinaryBitmap) m6506constructorimpl3;
            if (binaryBitmap != null) {
                try {
                    Result.Companion companion9 = Result.INSTANCE;
                    m6506constructorimpl4 = Result.m6506constructorimpl(reader.decodeWithState(binaryBitmap));
                } catch (Throwable th5) {
                    Result.Companion companion10 = Result.INSTANCE;
                    m6506constructorimpl4 = Result.m6506constructorimpl(ResultKt.createFailure(th5));
                }
                if (Result.m6512isFailureimpl(m6506constructorimpl4)) {
                    m6506constructorimpl4 = null;
                }
                com.google.zxing.Result result2 = (com.google.zxing.Result) m6506constructorimpl4;
                if (result2 != null) {
                    return result2.getText();
                }
            }
            return null;
        }
        return null;
    }

    public static final String decodeQrFromUri(Context context, Uri uri) {
        Object m6506constructorimpl;
        String decodeBitmap;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Bitmap bitmap = loadSampledBitmap$default(context, uri, 0, 4, null);
        if (bitmap == null) {
            return null;
        }
        Iterator it = CollectionsKt.listOf((Object[]) new Integer[]{0, 90, 180, 270}).iterator();
        while (it.hasNext()) {
            int degrees = ((Number) it.next()).intValue();
            try {
                Result.Companion companion = Result.INSTANCE;
                m6506constructorimpl = Result.m6506constructorimpl(rotate(bitmap, degrees));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                m6506constructorimpl = Result.m6506constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m6512isFailureimpl(m6506constructorimpl)) {
                m6506constructorimpl = null;
            }
            Bitmap rotated = (Bitmap) m6506constructorimpl;
            if (rotated != null && (decodeBitmap = decodeBitmap(rotated)) != null) {
                return decodeBitmap;
            }
        }
        return null;
    }
}
