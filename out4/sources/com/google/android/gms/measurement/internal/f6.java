package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f6 implements Runnable {
    public final /* synthetic */ long a;
    public final /* synthetic */ z6 b;

    public f6(z6 z6Var, long j) {
        this.b = z6Var;
        this.a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z6 z6Var = this.b;
        d4 d4Var = z6Var.a.h;
        x4.i(d4Var);
        a4 a4Var = d4Var.j;
        long j = this.a;
        a4Var.b(j);
        p3 p3Var = z6Var.a.i;
        x4.k(p3Var);
        p3Var.m.b(Long.valueOf(j), "Session timeout duration set");
    }
}
