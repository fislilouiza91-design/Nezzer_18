package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzcf;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class m7 implements Runnable {
    public final /* synthetic */ zzcf a;
    public final /* synthetic */ zzau b;
    public final /* synthetic */ String c;
    public final /* synthetic */ AppMeasurementDynamiteService d;

    public m7(AppMeasurementDynamiteService appMeasurementDynamiteService, zzcf zzcfVar, zzau zzauVar, String str) {
        this.d = appMeasurementDynamiteService;
        this.a = zzcfVar;
        this.b = zzauVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g8 g8VarS = this.d.zza.s();
        g8VarS.g();
        g8VarS.h();
        x4 x4Var = g8VarS.a;
        s9 s9Var = x4Var.l;
        x4.i(s9Var);
        int iB = com.google.android.gms.common.i.b.b(12451000, s9Var.a.a);
        zzcf zzcfVar = this.a;
        if (iB == 0) {
            g8VarS.s(new t7(g8VarS, this.b, this.c, zzcfVar));
            return;
        }
        p3 p3Var = x4Var.i;
        x4.k(p3Var);
        p3Var.i.a("Not bundling data. Service unavailable or out of date");
        s9 s9Var2 = x4Var.l;
        x4.i(s9Var2);
        s9Var2.B(zzcfVar, new byte[0]);
    }
}
