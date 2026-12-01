package com.uc.webview.internal.setup.component;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class n1 implements Runnable {
    public final /* synthetic */ o1 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ q1 c;

    public n1(q1 q1Var, o1 o1Var, int i) {
        this.c = q1Var;
        this.a = o1Var;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l1 l1Var = this.a.c;
        i1.a(l1Var.a, l1Var.c, new o1(this.c, l1Var, this.b));
    }
}
