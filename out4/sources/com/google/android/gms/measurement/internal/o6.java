package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzcf;
import com.google.android.gms.internal.measurement.zzqr;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class o6 implements Runnable {
    public final /* synthetic */ zzcf a;
    public final /* synthetic */ z6 b;

    public o6(z6 z6Var, zzcf zzcfVar) {
        this.b = z6Var;
        this.a = zzcfVar;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0079  */
    /* JADX WARN: Code duplicated, block: B:24:0x0086 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    public final void run() {
        Long lValueOf;
        x4 x4Var;
        zzcf zzcfVar;
        z6 z6Var = this.b;
        x8 x8Var = z6Var.a.k;
        x4.j(x8Var);
        zzqr.zzc();
        x4 x4Var2 = x8Var.a;
        boolean zO = x4Var2.g.o(null, g3.p0);
        p3 p3Var = x4Var2.i;
        if (zO) {
            d4 d4Var = x4Var2.h;
            x4.i(d4Var);
            if (d4Var.l().f(zzha.ANALYTICS_STORAGE)) {
                x4.i(d4Var);
                x4Var2.n.getClass();
                if (!d4Var.n(System.currentTimeMillis())) {
                    x4.i(d4Var);
                    if (d4Var.o.a() != 0) {
                        x4.i(d4Var);
                        lValueOf = Long.valueOf(d4Var.o.a());
                    }
                }
                x4Var = z6Var.a;
                zzcfVar = this.a;
                if (lValueOf == null) {
                    s9 s9Var = x4Var.l;
                    x4.i(s9Var);
                    s9Var.D(zzcfVar, lValueOf.longValue());
                } else {
                    try {
                        zzcfVar.zze(null);
                        return;
                    } catch (RemoteException e) {
                        p3 p3Var2 = x4Var.i;
                        x4.k(p3Var2);
                        p3Var2.f.b(e, "getSessionId failed with exception");
                        return;
                    }
                }
            }
            x4.k(p3Var);
            p3Var.k.a("Analytics storage consent denied; will not get session id");
        } else {
            x4.k(p3Var);
            p3Var.k.a("getSessionId has been disabled.");
        }
        lValueOf = null;
        x4Var = z6Var.a;
        zzcfVar = this.a;
        if (lValueOf == null) {
            zzcfVar.zze(null);
            return;
        }
        s9 s9Var2 = x4Var.l;
        x4.i(s9Var2);
        s9Var2.D(zzcfVar, lValueOf.longValue());
    }
}
