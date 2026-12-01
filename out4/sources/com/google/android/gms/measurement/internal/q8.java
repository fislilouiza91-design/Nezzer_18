package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class q8 implements Runnable {
    public final /* synthetic */ long a;
    public final /* synthetic */ x8 b;

    public q8(x8 x8Var, long j) {
        this.b = x8Var;
        this.a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x8 x8Var = this.b;
        x8Var.g();
        x8Var.k();
        x4 x4Var = x8Var.a;
        p3 p3Var = x4Var.i;
        x4.k(p3Var);
        long j = this.a;
        p3Var.n.b(Long.valueOf(j), "Activity paused, time");
        t8 t8Var = x8Var.g;
        x8 x8Var2 = t8Var.b;
        x8Var2.a.n.getClass();
        s8 s8Var = new s8(t8Var, System.currentTimeMillis(), j);
        t8Var.a = s8Var;
        x8Var2.c.postDelayed(s8Var, 2000L);
        if (x4Var.g.p()) {
            x8Var.f.c.a();
        }
    }
}
