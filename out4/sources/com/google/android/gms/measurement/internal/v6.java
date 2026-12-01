package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzqu;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class v6 implements Runnable {
    public final /* synthetic */ u5 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ u5 d;
    public final /* synthetic */ z6 e;

    public v6(z6 z6Var, u5 u5Var, long j, boolean z, u5 u5Var2) {
        this.e = z6Var;
        this.a = u5Var;
        this.b = j;
        this.c = z;
        this.d = u5Var2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z6 z6Var = this.e;
        u5 u5Var = this.a;
        z6Var.u(u5Var);
        z6.B(this.e, this.a, this.b, false, this.c);
        zzqu.zzc();
        if (z6Var.a.g.o(null, g3.k0)) {
            z6.A(z6Var, u5Var, this.d);
        }
    }
}
