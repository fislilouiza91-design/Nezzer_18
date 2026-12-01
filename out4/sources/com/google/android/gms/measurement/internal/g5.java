package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g5 implements Runnable {
    public final /* synthetic */ zzq a;
    public final /* synthetic */ zzgv b;

    public g5(zzgv zzgvVar, zzq zzqVar) {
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
        m9Var.J(zzqVar);
    }
}
