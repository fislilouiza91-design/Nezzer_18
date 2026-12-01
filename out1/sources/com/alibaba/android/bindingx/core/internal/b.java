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
    public static class ChoreographerFrameCallbackC0080b extends b implements Choreographer.FrameCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Choreographer f9043a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public a f9044b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f9045c;

        public final void b() {
            Choreographer choreographer = this.f9043a;
            if (choreographer != null) {
                choreographer.removeFrameCallback(this);
            }
            this.f9045c = false;
        }

        public final void c(@NonNull a aVar) {
            this.f9044b = aVar;
            this.f9045c = true;
            Choreographer choreographer = this.f9043a;
            if (choreographer != null) {
                choreographer.postFrameCallback(this);
            }
        }

        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j10) {
            a aVar = this.f9044b;
            if (aVar != null) {
                aVar.b();
            }
            Choreographer choreographer = this.f9043a;
            if (choreographer == null || !this.f9045c) {
                return;
            }
            choreographer.postFrameCallback(this);
        }
    }

    public static ChoreographerFrameCallbackC0080b a() {
        ChoreographerFrameCallbackC0080b choreographerFrameCallbackC0080b = new ChoreographerFrameCallbackC0080b();
        if (Looper.myLooper() == Looper.getMainLooper()) {
            choreographerFrameCallbackC0080b.f9043a = Choreographer.getInstance();
            return choreographerFrameCallbackC0080b;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        new Handler(Looper.getMainLooper()).post(new c(choreographerFrameCallbackC0080b, countDownLatch));
        try {
            if (!countDownLatch.await(500L, TimeUnit.MILLISECONDS)) {
                choreographerFrameCallbackC0080b.f9043a = Choreographer.getInstance();
            }
        } catch (InterruptedException unused) {
        }
        return choreographerFrameCallbackC0080b;
    }
}
