package com.alibaba.felin.optional.gestrueimageview;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakReference<GestureImageView> f12804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f12805b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f12806c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f12807d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f12808e;

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        this.f12806c = true;
        while (this.f12806c) {
            while (this.f12807d && this.f12805b != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                GestureImageView gestureImageView = this.f12804a.get();
                if (gestureImageView == null) {
                    break;
                }
                this.f12807d = this.f12805b.a(gestureImageView, jCurrentTimeMillis - this.f12808e);
                gestureImageView.redraw();
                this.f12808e = jCurrentTimeMillis;
                while (this.f12807d) {
                    try {
                        if (gestureImageView.waitForDraw(32L)) {
                            break;
                        }
                    } catch (InterruptedException unused) {
                        this.f12807d = false;
                    }
                }
            }
            synchronized (this) {
                if (this.f12806c) {
                    try {
                        wait();
                    } catch (InterruptedException unused2) {
                    }
                }
            }
        }
    }
}
