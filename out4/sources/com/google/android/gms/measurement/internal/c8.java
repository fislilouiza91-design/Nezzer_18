package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c8 implements Runnable {
    public final /* synthetic */ zzej a;
    public final /* synthetic */ f8 b;

    public c8(f8 f8Var, zzej zzejVar) {
        this.b = f8Var;
        this.a = zzejVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.b) {
            try {
                this.b.a = false;
                if (!this.b.c.m()) {
                    p3 p3Var = this.b.c.a.i;
                    x4.k(p3Var);
                    p3Var.m.a("Connected to remote service");
                    g8 g8Var = this.b.c;
                    zzej zzejVar = this.a;
                    g8Var.g();
                    g8Var.d = zzejVar;
                    g8Var.r();
                    g8Var.q();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
