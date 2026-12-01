package com.aliexpress.android.aeflash.health;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class y implements ThreadFactory {
    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return HealthWatcher$singleThreadExecutor$2.m164invoke$lambda0(runnable);
    }
}
