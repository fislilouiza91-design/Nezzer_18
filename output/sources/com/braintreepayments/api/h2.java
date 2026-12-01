package com.braintreepayments.api;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f41139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ExecutorService f41140b;

    public h2() {
        Handler handler = new Handler(Looper.getMainLooper());
        ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
        this.f41139a = handler;
        this.f41140b = executorServiceNewCachedThreadPool;
    }
}
