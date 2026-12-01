package com.uc.webview.internal.setup.component;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class r0 implements Runnable {
    public final /* synthetic */ d1 a;
    public final /* synthetic */ w0 b;

    public r0(w0 w0Var, o1 o1Var) {
        this.b = w0Var;
        this.a = o1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w0 w0Var = this.b;
        d1 d1Var = this.a;
        synchronized (w0Var) {
            try {
                if (w0Var.h < 2) {
                    w0Var.b.add(d1Var);
                }
                int i = w0Var.h;
                if (i == 3) {
                    d1Var.b(w0Var.j);
                } else if (i == 4) {
                    d1Var.a(w0Var.j);
                } else if (i == 2) {
                    d1Var.a();
                    int i2 = w0Var.i;
                    if (i2 >= 0) {
                        d1Var.onProgress(i2);
                    }
                    d1Var.a(i1.a(w0Var.f, w0Var.d));
                } else if (i == 1) {
                    d1Var.a();
                    int i3 = w0Var.i;
                    if (i3 >= 0) {
                        d1Var.onProgress(i3);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        w0Var.c();
    }
}
