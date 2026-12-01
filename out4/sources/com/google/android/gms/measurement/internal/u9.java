package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzcf;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class u9 implements Runnable {
    public final /* synthetic */ zzcf a;
    public final /* synthetic */ AppMeasurementDynamiteService b;

    public u9(AppMeasurementDynamiteService appMeasurementDynamiteService, zzcf zzcfVar) {
        this.b = appMeasurementDynamiteService;
        this.a = zzcfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AppMeasurementDynamiteService appMeasurementDynamiteService = this.b;
        s9 s9Var = appMeasurementDynamiteService.zza.l;
        x4.i(s9Var);
        x4 x4Var = appMeasurementDynamiteService.zza;
        s9Var.y(this.a, x4Var.A != null && x4Var.A.booleanValue());
    }
}
