package com.taobao.tao.log.interceptor;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final /* synthetic */ class b implements ThreadFactory {
    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return RealTimeLogMtopUploader.lambda$initExecutor$1(runnable);
    }
}
