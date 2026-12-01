package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Paint;
import androidx.annotation.NonNull;
import java.security.MessageDigest;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class m extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f41757b = "com.bumptech.glide.load.resource.bitmap.CenterCrop".getBytes(ef1.c.f52174a);

    @Override // com.bumptech.glide.load.resource.bitmap.i
    public final Bitmap b(@NonNull com.bumptech.glide.load.engine.bitmap_recycle.d dVar, @NonNull Bitmap bitmap, int i12, int i13) {
        float width;
        float height;
        Paint paint = h0.f41752a;
        if (bitmap.getWidth() == i12 && bitmap.getHeight() == i13) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        float width2 = 0.0f;
        if (bitmap.getWidth() * i13 > bitmap.getHeight() * i12) {
            width = i13 / bitmap.getHeight();
            width2 = (i12 - (bitmap.getWidth() * width)) * 0.5f;
            height = 0.0f;
        } else {
            width = i12 / bitmap.getWidth();
            height = (i13 - (bitmap.getHeight() * width)) * 0.5f;
        }
        matrix.setScale(width, width);
        matrix.postTranslate((int) (width2 + 0.5f), (int) (height + 0.5f));
        Bitmap bitmap2 = dVar.get(i12, i13, bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888);
        bitmap2.setHasAlpha(bitmap.hasAlpha());
        h0.a(bitmap, bitmap2, matrix);
        return bitmap2;
    }

    @Override // ef1.c
    public final boolean equals(Object obj) {
        return obj instanceof m;
    }

    @Override // ef1.c
    public final int hashCode() {
        return -599754482;
    }

    @Override // ef1.c
    public final void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update(f41757b);
    }
}
