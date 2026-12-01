package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzci;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class w9 implements y5 {
    public final zzci a;
    public final /* synthetic */ AppMeasurementDynamiteService b;

    public w9(AppMeasurementDynamiteService appMeasurementDynamiteService, zzci zzciVar) {
        this.b = appMeasurementDynamiteService;
        this.a = zzciVar;
    }

    @Override // com.google.android.gms.measurement.internal.y5
    public final void onEvent(String str, String str2, Bundle bundle, long j) {
        try {
            this.a.zze(str, str2, bundle, j);
        } catch (RemoteException e) {
            x4 x4Var = this.b.zza;
            if (x4Var != null) {
                p3 p3Var = x4Var.i;
                x4.k(p3Var);
                p3Var.i.b(e, "Event listener threw exception");
            }
        }
    }
}
