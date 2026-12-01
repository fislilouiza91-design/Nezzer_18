package com.aliexpress.android.aeflash.health;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface q {
    @NotNull
    String getBizName();

    int getCacheSize();

    int getMaxSize();

    void onTrimMemory(int i12);
}
