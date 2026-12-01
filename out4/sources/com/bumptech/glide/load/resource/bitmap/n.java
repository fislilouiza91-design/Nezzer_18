package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.Paint;
import androidx.annotation.NonNull;
import java.security.MessageDigest;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class n extends i {
    public static final byte[] b = "com.bumptech.glide.load.resource.bitmap.CenterInside".getBytes(ef1.c.a);

    @Override // com.bumptech.glide.load.resource.bitmap.i
    public final Bitmap b(@NonNull com.bumptech.glide.load.engine.bitmap_recycle.d dVar, @NonNull Bitmap bitmap, int i, int i2) {
        Paint paint = h0.a;
        return (bitmap.getWidth() > i || bitmap.getHeight() > i2) ? h0.b(dVar, bitmap, i, i2) : bitmap;
    }

    @Override // ef1.c
    public final boolean equals(Object obj) {
        return obj instanceof n;
    }

    @Override // ef1.c
    public final int hashCode() {
        return -670243078;
    }

    @Override // ef1.c
    public final void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update(b);
    }
}
