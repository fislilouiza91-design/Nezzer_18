package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class p7 implements Runnable {
    public final /* synthetic */ zzq a;
    public final /* synthetic */ g8 b;

    public p7(g8 g8Var, zzq zzqVar) {
        this.b = g8Var;
        this.a = zzqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzq zzqVar = this.a;
        g8 g8Var = this.b;
        zzej zzejVar = g8Var.d;
        x4 x4Var = g8Var.a;
        if (zzejVar == null) {
            p3 p3Var = x4Var.i;
            x4.k(p3Var);
            p3Var.f.a("Failed to reset data on the service: not connected to service");
        } else {
            try {
                zzejVar.zzm(zzqVar);
            } catch (RemoteException e) {
                p3 p3Var2 = x4Var.i;
                x4.k(p3Var2);
                p3Var2.f.b(e, "Failed to reset data on the service: remote exception");
            }
            g8Var.r();
        }
    }
}
