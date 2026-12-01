package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class n5 implements Runnable {
    public final /* synthetic */ zzq a;
    public final /* synthetic */ zzgv b;

    public n5(zzgv zzgvVar, zzq zzqVar) {
        this.b = zzgvVar;
        this.a = zzqVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        zzgv zzgvVar = this.b;
        zzgvVar.a.e();
        zzgvVar.a.n(this.a);
    }
}
