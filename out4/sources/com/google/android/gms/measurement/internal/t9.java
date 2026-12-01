package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzcf;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class t9 implements Runnable {
    public final /* synthetic */ zzcf a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ AppMeasurementDynamiteService d;

    public t9(AppMeasurementDynamiteService appMeasurementDynamiteService, zzcf zzcfVar, String str, String str2) {
        this.d = appMeasurementDynamiteService;
        this.a = zzcfVar;
        this.b = str;
        this.c = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g8 g8VarS = this.d.zza.s();
        g8VarS.g();
        g8VarS.h();
        zzq zzqVarP = g8VarS.p(false);
        g8VarS.s(new y7(g8VarS, this.b, this.c, zzqVarP, this.a));
    }
}
