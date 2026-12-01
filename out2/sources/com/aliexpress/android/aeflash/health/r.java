package com.aliexpress.android.aeflash.health;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class r implements ThreadFactory {
    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return HealthThreadPool$singleThreadExecutor$2.m158invoke$lambda0(runnable);
    }
}
