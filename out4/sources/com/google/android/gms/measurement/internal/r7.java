package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzcf;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class r7 implements Runnable {
    public final /* synthetic */ zzq a;
    public final /* synthetic */ zzcf b;
    public final /* synthetic */ g8 c;

    public r7(g8 g8Var, zzq zzqVar, zzcf zzcfVar) {
        this.c = g8Var;
        this.a = zzqVar;
        this.b = zzcfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzq zzqVar = this.a;
        zzcf zzcfVar = this.b;
        g8 g8Var = this.c;
        x4 x4Var = g8Var.a;
        try {
            try {
                d4 d4Var = x4Var.h;
                x4.i(d4Var);
                if (!d4Var.l().f(zzha.ANALYTICS_STORAGE)) {
                    p3 p3Var = x4Var.i;
                    x4.k(p3Var);
                    p3Var.k.a("Analytics storage consent denied; will not get app instance id");
                    z6 z6Var = x4Var.p;
                    x4.j(z6Var);
                    z6Var.g.set(null);
                    d4 d4Var2 = x4Var.h;
                    x4.i(d4Var2);
                    d4Var2.f.b(null);
                    s9 s9Var = x4Var.l;
                    x4.i(s9Var);
                    s9Var.E(null, zzcfVar);
                    return;
                }
                zzej zzejVar = g8Var.d;
                if (zzejVar == null) {
                    p3 p3Var2 = x4Var.i;
                    x4.k(p3Var2);
                    p3Var2.f.a("Failed to get app instance id");
                    s9 s9Var2 = x4Var.l;
                    x4.i(s9Var2);
                    s9Var2.E(null, zzcfVar);
                    return;
                }
                String strZzd = zzejVar.zzd(zzqVar);
                if (strZzd != null) {
                    z6 z6Var2 = x4Var.p;
                    x4.j(z6Var2);
                    z6Var2.g.set(strZzd);
                    d4 d4Var3 = x4Var.h;
                    x4.i(d4Var3);
                    d4Var3.f.b(strZzd);
                }
                g8Var.r();
                s9 s9Var3 = x4Var.l;
                x4.i(s9Var3);
                s9Var3.E(strZzd, zzcfVar);
            } catch (RemoteException e) {
                p3 p3Var3 = x4Var.i;
                x4.k(p3Var3);
                p3Var3.f.b(e, "Failed to get app instance id");
                s9 s9Var4 = x4Var.l;
                x4.i(s9Var4);
                s9Var4.E(null, zzcfVar);
            }
        } catch (Throwable th) {
            s9 s9Var5 = x4Var.l;
            x4.i(s9Var5);
            s9Var5.E(null, zzcfVar);
            throw th;
        }
    }
}
