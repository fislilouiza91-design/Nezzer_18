package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzcf;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class q6 implements Runnable {
    public final /* synthetic */ zzcf a;
    public final /* synthetic */ AppMeasurementDynamiteService b;

    public q6(AppMeasurementDynamiteService appMeasurementDynamiteService, zzcf zzcfVar) {
        this.b = appMeasurementDynamiteService;
        this.a = zzcfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g8 g8VarS = this.b.zza.s();
        g8VarS.g();
        g8VarS.h();
        g8VarS.s(new r7(g8VarS, g8VarS.p(false), this.a));
    }
}
