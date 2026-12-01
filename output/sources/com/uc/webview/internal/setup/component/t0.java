package com.uc.webview.internal.setup.component;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class t0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w0 f49602a;

    public t0(w0 w0Var) {
        this.f49602a = w0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.uc.webview.base.task.i.a(this.f49602a.f49616a, new s0(this), null, 0L);
    }

    public final String toString() {
        return "下载 " + this.f49602a.f49619d;
    }
}
