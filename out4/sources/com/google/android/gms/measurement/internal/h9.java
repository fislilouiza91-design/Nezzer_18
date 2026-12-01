package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h9 implements Runnable {
    public final /* synthetic */ v9 a;
    public final /* synthetic */ AppMeasurementDynamiteService b;

    public h9(AppMeasurementDynamiteService appMeasurementDynamiteService, v9 v9Var) {
        this.b = appMeasurementDynamiteService;
        this.a = v9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z6 z6Var = this.b.zza.p;
        x4.j(z6Var);
        v9 v9Var = this.a;
        z6Var.g();
        z6Var.h();
        x5 x5Var = z6Var.d;
        if (v9Var != x5Var) {
            com.google.android.gms.common.internal.g.k("EventInterceptor already set.", x5Var == null);
        }
        z6Var.d = v9Var;
    }
}
