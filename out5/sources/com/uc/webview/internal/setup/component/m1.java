package com.uc.webview.internal.setup.component;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class m1 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ q1 b;

    public m1(q1 q1Var, boolean z) {
        this.b = q1Var;
        this.a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q1 q1Var = this.b;
        q1Var.b.a(this.a, q1Var.c);
    }
}
