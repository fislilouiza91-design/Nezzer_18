package com.bumptech.glide.load.resource.bitmap;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c0 implements com.bumptech.glide.load.engine.s<BitmapDrawable>, com.bumptech.glide.load.engine.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Resources f41738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.bumptech.glide.load.engine.s<Bitmap> f41739b;

    public c0(@NonNull Resources resources, @NonNull com.bumptech.glide.load.engine.s<Bitmap> sVar) {
        uf1.l.c(resources, "Argument must not be null");
        this.f41738a = resources;
        uf1.l.c(sVar, "Argument must not be null");
        this.f41739b = sVar;
    }

    @Override // com.bumptech.glide.load.engine.s
    @NonNull
    public final Class<BitmapDrawable> b() {
        return BitmapDrawable.class;
    }

    @Override // com.bumptech.glide.load.engine.s
    @NonNull
    public final BitmapDrawable get() {
        return new BitmapDrawable(this.f41738a, this.f41739b.get());
    }

    @Override // com.bumptech.glide.load.engine.s
    public final int getSize() {
        return this.f41739b.getSize();
    }

    @Override // com.bumptech.glide.load.engine.o
    public final void initialize() {
        com.bumptech.glide.load.engine.s<Bitmap> sVar = this.f41739b;
        if (sVar instanceof com.bumptech.glide.load.engine.o) {
            ((com.bumptech.glide.load.engine.o) sVar).initialize();
        }
    }

    @Override // com.bumptech.glide.load.engine.s
    public final void recycle() {
        this.f41739b.recycle();
    }
}
