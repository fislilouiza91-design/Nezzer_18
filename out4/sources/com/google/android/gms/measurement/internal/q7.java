package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class q7 implements Runnable {
    public final /* synthetic */ AtomicReference a;
    public final /* synthetic */ zzq b;
    public final /* synthetic */ g8 c;

    public q7(g8 g8Var, AtomicReference atomicReference, zzq zzqVar) {
        this.c = g8Var;
        this.a = atomicReference;
        this.b = zzqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        synchronized (this.a) {
            try {
                try {
                    d4 d4Var = this.c.a.h;
                    x4.i(d4Var);
                    if (d4Var.l().f(zzha.ANALYTICS_STORAGE)) {
                        g8 g8Var = this.c;
                        zzej zzejVar = g8Var.d;
                        if (zzejVar != null) {
                            this.a.set(zzejVar.zzd(this.b));
                            String str = (String) this.a.get();
                            if (str != null) {
                                z6 z6Var = this.c.a.p;
                                x4.j(z6Var);
                                z6Var.g.set(str);
                                d4 d4Var2 = this.c.a.h;
                                x4.i(d4Var2);
                                d4Var2.f.b(str);
                            }
                            this.c.r();
                            atomicReference = this.a;
                            atomicReference.notify();
                            return;
                        }
                        p3 p3Var = g8Var.a.i;
                        x4.k(p3Var);
                        p3Var.f.a("Failed to get app instance id");
                        this.a.notify();
                    } else {
                        p3 p3Var2 = this.c.a.i;
                        x4.k(p3Var2);
                        p3Var2.k.a("Analytics storage consent denied; will not get app instance id");
                        z6 z6Var2 = this.c.a.p;
                        x4.j(z6Var2);
                        z6Var2.g.set(null);
                        d4 d4Var3 = this.c.a.h;
                        x4.i(d4Var3);
                        d4Var3.f.b(null);
                        this.a.set(null);
                        this.a.notify();
                    }
                } catch (RemoteException e) {
                    p3 p3Var3 = this.c.a.i;
                    x4.k(p3Var3);
                    p3Var3.f.b(e, "Failed to get app instance id");
                    atomicReference = this.a;
                }
            } catch (Throwable th) {
                this.a.notify();
                throw th;
            }
        }
    }
}
