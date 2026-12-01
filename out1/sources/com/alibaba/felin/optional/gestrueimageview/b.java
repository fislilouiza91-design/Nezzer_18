package com.alibaba.felin.optional.gestrueimageview;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakReference<GestureImageView> f10695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f10696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10697c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f10698d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f10699e;

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        this.f10697c = true;
        while (this.f10697c) {
            while (this.f10698d && this.f10696b != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                GestureImageView gestureImageView = this.f10695a.get();
                if (gestureImageView == null) {
                    break;
                }
                this.f10698d = this.f10696b.a(gestureImageView, jCurrentTimeMillis - this.f10699e);
                gestureImageView.redraw();
                this.f10699e = jCurrentTimeMillis;
                while (this.f10698d) {
                    try {
                        if (gestureImageView.waitForDraw(32L)) {
                            break;
                        }
                    } catch (InterruptedException unused) {
                        this.f10698d = false;
                    }
                }
            }
            synchronized (this) {
                if (this.f10697c) {
                    try {
                        wait();
                    } catch (InterruptedException unused2) {
                    }
                }
            }
        }
    }
}
