package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class p8 implements Runnable {
    public final /* synthetic */ long a;
    public final /* synthetic */ x8 b;

    public p8(x8 x8Var, long j) {
        this.b = x8Var;
        this.a = j;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0055  */
    @Override // java.lang.Runnable
    public final void run() {
        x8 x8Var = this.b;
        x8Var.g();
        x8Var.k();
        x4 x4Var = x8Var.a;
        p3 p3Var = x4Var.i;
        x4.k(p3Var);
        long j = this.a;
        p3Var.n.b(Long.valueOf(j), "Activity resumed, time");
        f3 f3Var = g3.z0;
        f fVar = x4Var.g;
        boolean zO = fVar.o(null, f3Var);
        v8 v8Var = x8Var.f;
        if (zO) {
            if (fVar.p() || x8Var.d) {
                v8Var.d.g();
                v8Var.c.a();
                v8Var.a = j;
                v8Var.b = j;
            }
        } else if (fVar.p()) {
            v8Var.d.g();
            v8Var.c.a();
            v8Var.a = j;
            v8Var.b = j;
        } else {
            d4 d4Var = x4Var.h;
            x4.i(d4Var);
            if (d4Var.q.b()) {
                v8Var.d.g();
                v8Var.c.a();
                v8Var.a = j;
                v8Var.b = j;
            }
        }
        t8 t8Var = x8Var.g;
        x8 x8Var2 = t8Var.b;
        x8Var2.g();
        s8 s8Var = t8Var.a;
        if (s8Var != null) {
            x8Var2.c.removeCallbacks(s8Var);
        }
        d4 d4Var2 = x8Var2.a.h;
        x4.i(d4Var2);
        d4Var2.q.a(false);
        x8Var2.g();
        x8Var2.d = false;
        w8 w8Var = x8Var.e;
        w8Var.a.g();
        x8 x8Var3 = w8Var.a;
        if (x8Var3.a.g()) {
            x8Var3.a.n.getClass();
            w8Var.b(System.currentTimeMillis(), false);
        }
    }
}
