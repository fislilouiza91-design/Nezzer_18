package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h5 implements Runnable {
    public final /* synthetic */ zzq a;
    public final /* synthetic */ zzgv b;

    public h5(zzgv zzgvVar, zzq zzqVar) {
        this.b = zzgvVar;
        this.a = zzqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzgv zzgvVar = this.b;
        zzgvVar.a.e();
        m9 m9Var = zzgvVar.a;
        m9Var.f().g();
        m9Var.g();
        zzq zzqVar = this.a;
        com.google.android.gms.common.internal.g.e(zzqVar.zza);
        u5 u5VarB = u5.b(100, zzqVar.zzv);
        u5 u5VarN = m9Var.N(zzqVar.zza);
        p3 p3VarD = m9Var.d();
        p3VarD.n.c(zzqVar.zza, u5VarB, "Setting consent, package, consent");
        m9Var.s(zzqVar.zza, u5VarB);
        if (u5VarB.g(u5VarN, (zzha[]) u5VarB.a.keySet().toArray(new zzha[0]))) {
            m9Var.q(zzqVar);
        }
    }
}
