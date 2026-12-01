package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class e implements d {
    @Override // com.bumptech.glide.load.engine.bitmap_recycle.d
    public final void a(int i12) {
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.d
    @NonNull
    public final Bitmap b(int i12, int i13, Bitmap.Config config) {
        return Bitmap.createBitmap(i12, i13, config);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.d
    public void c(Bitmap bitmap) {
        bitmap.recycle();
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.d
    public final void clearMemory() {
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.d
    @NonNull
    public final Bitmap get(int i12, int i13, Bitmap.Config config) {
        return Bitmap.createBitmap(i12, i13, config);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.d
    public final long getMaxSize() {
        return 0L;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.d
    public final void setSizeMultiplier(float f12) {
    }
}
