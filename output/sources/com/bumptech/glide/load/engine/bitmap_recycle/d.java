package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface d {
    void a(int i12);

    @NonNull
    Bitmap b(int i12, int i13, Bitmap.Config config);

    void c(Bitmap bitmap);

    void clearMemory();

    @NonNull
    Bitmap get(int i12, int i13, Bitmap.Config config);

    long getMaxSize();

    void setSizeMultiplier(float f12);
}
