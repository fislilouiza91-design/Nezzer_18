package com.uc.webview.internal.setup.component;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class t0 implements Runnable {
    public final /* synthetic */ w0 a;

    public t0(w0 w0Var) {
        this.a = w0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.uc.webview.base.task.i.a(this.a.a, new s0(this), null, 0L);
    }

    public final String toString() {
        return "下载 " + this.a.d;
    }
}
