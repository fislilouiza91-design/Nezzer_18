package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import java.security.MessageDigest;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class y extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f41775b = "com.bumptech.glide.load.resource.bitmap.FitCenter".getBytes(ef1.c.f52174a);

    @Override // com.bumptech.glide.load.resource.bitmap.i
    public final Bitmap b(@NonNull com.bumptech.glide.load.engine.bitmap_recycle.d dVar, @NonNull Bitmap bitmap, int i12, int i13) {
        return h0.b(dVar, bitmap, i12, i13);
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
        messageDigest.update(f41775b);
    }
}
