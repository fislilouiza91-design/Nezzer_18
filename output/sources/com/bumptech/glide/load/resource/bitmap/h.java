package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h implements com.bumptech.glide.load.engine.s<Bitmap>, com.bumptech.glide.load.engine.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bitmap f41750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.bumptech.glide.load.engine.bitmap_recycle.d f41751b;

    public h(@NonNull Bitmap bitmap, @NonNull com.bumptech.glide.load.engine.bitmap_recycle.d dVar) {
        uf1.l.c(bitmap, "Bitmap must not be null");
        this.f41750a = bitmap;
        uf1.l.c(dVar, "BitmapPool must not be null");
        this.f41751b = dVar;
    }

    @Nullable
    public static h a(@Nullable Bitmap bitmap, @NonNull com.bumptech.glide.load.engine.bitmap_recycle.d dVar) {
        if (bitmap == null) {
            return null;
        }
        return new h(bitmap, dVar);
    }

    @Override // com.bumptech.glide.load.engine.s
    @NonNull
    public final Class<Bitmap> b() {
        return Bitmap.class;
    }

    @Override // com.bumptech.glide.load.engine.s
    @NonNull
    public final Bitmap get() {
        return this.f41750a;
    }

    @Override // com.bumptech.glide.load.engine.s
    public final int getSize() {
        return uf1.m.c(this.f41750a);
    }

    @Override // com.bumptech.glide.load.engine.o
    public final void initialize() {
        this.f41750a.prepareToDraw();
    }

    @Override // com.bumptech.glide.load.engine.s
    public final void recycle() {
        this.f41751b.c(this.f41750a);
    }
}
