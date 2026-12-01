package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i5 implements Runnable {
    public final /* synthetic */ zzau a;
    public final /* synthetic */ zzq b;
    public final /* synthetic */ zzgv c;

    public i5(zzgv zzgvVar, zzau zzauVar, zzq zzqVar) {
        this.c = zzgvVar;
        this.a = zzauVar;
        this.b = zzqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzgv zzgvVar = this.c;
        zzau zzauVar = this.a;
        zzq zzqVar = this.b;
        zzgvVar.zzv(zzgvVar.zzb(zzauVar, zzqVar), zzqVar);
    }
}
