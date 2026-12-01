package com.uc.webview.internal.setup.component;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class q extends v {
    public final long d;

    public q(l1 l1Var) {
        super(l1Var.a, l1Var.c);
        this.d = System.currentTimeMillis();
    }

    public final void b() {
        a();
        this.a[4] = Long.toString(System.currentTimeMillis() - this.d);
    }
}
