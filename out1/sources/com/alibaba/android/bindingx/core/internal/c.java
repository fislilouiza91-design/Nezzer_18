package com.alibaba.android.bindingx.core.internal;

import android.view.Choreographer;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f9046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b.ChoreographerFrameCallbackC0080b f9047b;

    public c(b.ChoreographerFrameCallbackC0080b choreographerFrameCallbackC0080b, CountDownLatch countDownLatch) {
        this.f9047b = choreographerFrameCallbackC0080b;
        this.f9046a = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f9047b.f9043a = Choreographer.getInstance();
        this.f9046a.countDown();
    }
}
