package com.alibaba.android.bindingx.core.internal;

import android.annotation.TargetApi;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import androidx.annotation.NonNull;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class b {

    public interface a {
        void b();
    }

    /* JADX INFO: renamed from: com.alibaba.android.bindingx.core.internal.b$b, reason: collision with other inner class name */
    @TargetApi(16)
    public static class ChoreographerFrameCallbackC0120b extends b implements Choreographer.FrameCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Choreographer f11150a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public a f11151b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f11152c;

        public final void b() {
            Choreographer choreographer = this.f11150a;
            if (choreographer != null) {
                choreographer.removeFrameCallback(this);
            }
            this.f11152c = false;
        }

        public final void c(@NonNull a aVar) {
            this.f11151b = aVar;
            this.f11152c = true;
            Choreographer choreographer = this.f11150a;
            if (choreographer != null) {
                choreographer.postFrameCallback(this);
            }
        }

        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j12) {
            a aVar = this.f11151b;
            if (aVar != null) {
                aVar.b();
            }
            Choreographer choreographer = this.f11150a;
            if (choreographer == null || !this.f11152c) {
                return;
            }
            choreographer.postFrameCallback(this);
        }
    }

    public static ChoreographerFrameCallbackC0120b a() {
        ChoreographerFrameCallbackC0120b choreographerFrameCallbackC0120b = new ChoreographerFrameCallbackC0120b();
        if (Looper.myLooper() == Looper.getMainLooper()) {
            choreographerFrameCallbackC0120b.f11150a = Choreographer.getInstance();
            return choreographerFrameCallbackC0120b;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        new Handler(Looper.getMainLooper()).post(new c(choreographerFrameCallbackC0120b, countDownLatch));
        try {
            if (!countDownLatch.await(500L, TimeUnit.MILLISECONDS)) {
                choreographerFrameCallbackC0120b.f11150a = Choreographer.getInstance();
            }
        } catch (InterruptedException unused) {
        }
        return choreographerFrameCallbackC0120b;
    }
}
