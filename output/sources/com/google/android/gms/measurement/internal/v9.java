package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzci;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class v9 implements x5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final zzci f44590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppMeasurementDynamiteService f44591b;

    public v9(AppMeasurementDynamiteService appMeasurementDynamiteService, zzci zzciVar) {
        this.f44591b = appMeasurementDynamiteService;
        this.f44590a = zzciVar;
    }

    public final void a(String str, String str2, Bundle bundle, long j12) {
        try {
            this.f44590a.zze(str, str2, bundle, j12);
        } catch (RemoteException e12) {
            x4 x4Var = this.f44591b.zza;
            if (x4Var != null) {
                p3 p3Var = x4Var.f44630i;
                x4.k(p3Var);
                p3Var.f44407i.b(e12, "Event interceptor threw exception");
            }
        }
    }
}
