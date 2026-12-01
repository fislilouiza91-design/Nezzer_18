package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class l5 implements Runnable {
    public final /* synthetic */ zzlk a;
    public final /* synthetic */ zzq b;
    public final /* synthetic */ zzgv c;

    public l5(zzgv zzgvVar, zzlk zzlkVar, zzq zzqVar) {
        this.c = zzgvVar;
        this.a = zzlkVar;
        this.b = zzqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzgv zzgvVar = this.c;
        zzgvVar.a.e();
        zzlk zzlkVar = this.a;
        Object objZza = zzlkVar.zza();
        zzq zzqVar = this.b;
        if (objZza == null) {
            zzgvVar.a.p(zzlkVar.zzb, zzqVar);
        } else {
            zzgvVar.a.t(zzlkVar, zzqVar);
        }
    }
}
