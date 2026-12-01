package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzqu;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class u6 implements Runnable {
    public final /* synthetic */ u5 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ u5 e;
    public final /* synthetic */ z6 f;

    public u6(z6 z6Var, u5 u5Var, long j, long j2, boolean z, u5 u5Var2) {
        this.f = z6Var;
        this.a = u5Var;
        this.b = j;
        this.c = j2;
        this.d = z;
        this.e = u5Var2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z6 z6Var = this.f;
        u5 u5Var = this.a;
        z6Var.u(u5Var);
        z6Var.q(this.b, false);
        z6.B(this.f, this.a, this.c, true, this.d);
        zzqu.zzc();
        if (z6Var.a.g.o(null, g3.k0)) {
            z6.A(z6Var, u5Var, this.e);
        }
    }
}
