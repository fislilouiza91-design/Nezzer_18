package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i0 implements ef1.g<Bitmap, Bitmap> {

    public static final class a implements com.bumptech.glide.load.engine.s<Bitmap> {
        public final Bitmap a;

        public a(@NonNull Bitmap bitmap) {
            this.a = bitmap;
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

        @Override // com.bumptech.glide.load.engine.s
        public final void recycle() {
        }
    }

    @Override // ef1.g
    public final /* bridge */ /* synthetic */ boolean a(@NonNull Bitmap bitmap, @NonNull ef1.f fVar) throws IOException {
        return true;
    }

    @Override // ef1.g
    public final com.bumptech.glide.load.engine.s<Bitmap> b(@NonNull Bitmap bitmap, int i, int i2, @NonNull ef1.f fVar) throws IOException {
        return new a(bitmap);
    }
}
