package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import java.security.MessageDigest;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class y extends i {
    public static final byte[] b = "com.bumptech.glide.load.resource.bitmap.FitCenter".getBytes(ef1.c.a);

    @Override // com.bumptech.glide.load.resource.bitmap.i
    public final Bitmap b(@NonNull com.bumptech.glide.load.engine.bitmap_recycle.d dVar, @NonNull Bitmap bitmap, int i, int i2) {
        return h0.b(dVar, bitmap, i, i2);
    }

    @Override // ef1.c
    public final boolean equals(Object obj) {
        return obj instanceof y;
    }

    @Override // ef1.c
    public final int hashCode() {
        return 1572326941;
    }

    @Override // ef1.c
    public final void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update(b);
    }
}
