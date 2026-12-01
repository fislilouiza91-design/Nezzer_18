package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface d {
    void a(int i);

    @NonNull
    Bitmap b(int i, int i2, Bitmap.Config config);

    void c(Bitmap bitmap);

    void clearMemory();

    @NonNull
    Bitmap get(int i, int i2, Bitmap.Config config);

    long getMaxSize();

    void setSizeMultiplier(float f);
}
