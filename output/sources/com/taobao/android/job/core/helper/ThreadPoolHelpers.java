package com.taobao.android.job.core.helper;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class ThreadPoolHelpers {
    private ThreadPoolHelpers() {
    }

    public static int ioIntensivePoolSize() {
        return poolSize(0.9d);
    }

    public static int poolSize(double d12) {
        return (int) (((double) Runtime.getRuntime().availableProcessors()) / (1.0d - d12));
    }
}
