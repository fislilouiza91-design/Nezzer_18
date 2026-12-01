package com.taobao.phenix.bitmap;

import android.graphics.Bitmap;
import com.taobao.phenix.cache.memory.CachedRootImage;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface BitmapPool {
    int available();

    void clear();

    Bitmap getFromPool(int i12, int i13, Bitmap.Config config);

    void maxPoolSize(int i12);

    boolean putIntoPool(CachedRootImage cachedRootImage);

    void trimPool(int i12);
}
