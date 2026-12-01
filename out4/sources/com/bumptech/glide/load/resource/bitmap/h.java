package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h implements com.bumptech.glide.load.engine.s<Bitmap>, com.bumptech.glide.load.engine.o {
    public final Bitmap a;
    public final com.bumptech.glide.load.engine.bitmap_recycle.d b;

    public h(@NonNull Bitmap bitmap, @NonNull com.bumptech.glide.load.engine.bitmap_recycle.d dVar) {
        uf1.l.c(bitmap, "Bitmap must not be null");
        this.a = bitmap;
        uf1.l.c(dVar, "BitmapPool must not be null");
        this.b = dVar;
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
        return this.a;
    }

    @Override // com.bumptech.glide.load.engine.s
    public final int getSize() {
        return uf1.m.c(this.a);
    }

    @Override // com.bumptech.glide.load.engine.o
    public final void initialize() {
        this.a.prepareToDraw();
    }

    @Override // com.bumptech.glide.load.engine.s
    public final void recycle() {
        this.b.c(this.a);
    }
}
