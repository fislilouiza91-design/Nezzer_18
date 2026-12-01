package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class z4 implements Runnable {
    public final /* synthetic */ zzac a;
    public final /* synthetic */ zzq b;
    public final /* synthetic */ zzgv c;

    public z4(zzgv zzgvVar, zzac zzacVar, zzq zzqVar) {
        this.c = zzgvVar;
        this.a = zzacVar;
        this.b = zzqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzgv zzgvVar = this.c;
        zzgvVar.a.e();
        zzac zzacVar = this.a;
        Object objZza = zzacVar.zzc.zza();
        zzq zzqVar = this.b;
        if (objZza == null) {
            zzgvVar.a.o(zzacVar, zzqVar);
        } else {
            zzgvVar.a.r(zzacVar, zzqVar);
        }
    }
}
