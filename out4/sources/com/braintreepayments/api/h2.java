package com.braintreepayments.api;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h2 {
    public final Handler a;
    public final ExecutorService b;

    public h2() {
        Handler handler = new Handler(Looper.getMainLooper());
        ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
        this.a = handler;
        this.b = executorServiceNewCachedThreadPool;
    }
}
