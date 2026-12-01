package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class w7 implements Runnable {
    public final /* synthetic */ zzq a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ zzac c;
    public final /* synthetic */ g8 d;

    public w7(g8 g8Var, zzq zzqVar, boolean z, zzac zzacVar) {
        this.d = g8Var;
        this.a = zzqVar;
        this.b = z;
        this.c = zzacVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        g8 g8Var = this.d;
        zzej zzejVar = g8Var.d;
        if (zzejVar == null) {
            p3 p3Var = g8Var.a.i;
            x4.k(p3Var);
            p3Var.f.a("Discarding data. Failed to send conditional user property to service");
        } else {
            g8Var.k(zzejVar, this.b ? null : this.c, this.a);
            g8Var.r();
        }
    }
}
