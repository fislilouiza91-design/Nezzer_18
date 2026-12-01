package com.alibaba.android.bindingx.core.internal;

import android.view.Choreographer;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f11153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b.ChoreographerFrameCallbackC0120b f11154b;

    public c(b.ChoreographerFrameCallbackC0120b choreographerFrameCallbackC0120b, CountDownLatch countDownLatch) {
        this.f11154b = choreographerFrameCallbackC0120b;
        this.f11153a = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f11154b.f11150a = Choreographer.getInstance();
        this.f11153a.countDown();
    }
}
