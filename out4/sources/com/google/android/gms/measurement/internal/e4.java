package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.google.android.gms.internal.measurement.zzbr;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e4 implements Runnable {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public e4(f4 f4Var, zzbr zzbrVar, f4 f4Var2) {
        this.c = f4Var;
        this.b = zzbrVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                f4 f4Var = (f4) this.c;
                zzbr zzbrVar = (zzbr) this.b;
                x4 x4Var = f4Var.b.a;
                v4 v4Var = x4Var.j;
                x4.k(v4Var);
                v4Var.g();
                Bundle bundle = new Bundle();
                bundle.putString("package_name", f4Var.a);
                try {
                    if (zzbrVar.zzd(bundle) == null) {
                        p3 p3Var = x4Var.i;
                        x4.k(p3Var);
                        p3Var.f.a("Install Referrer Service returned a null response");
                    }
                    break;
                } catch (Exception e) {
                    p3 p3Var2 = x4Var.i;
                    x4.k(p3Var2);
                    p3Var2.f.b(e.getMessage(), "Exception occurred while retrieving the Install Referrer");
                }
                v4 v4Var2 = x4Var.j;
                x4.k(v4Var2);
                v4Var2.g();
                throw new IllegalStateException("Unexpected call on client side");
            default:
                synchronized (((pl1.k0) this.c).c) {
                    try {
                        pl1.p0 p0Var = ((pl1.k0) this.c).b;
                        if (p0Var != null) {
                            ((pl1.d) this.b).c();
                            p0Var.a.countDown();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
        }
    }

    public e4(pl1.k0 k0Var, pl1.d dVar) {
        this.c = k0Var;
        this.b = dVar;
    }
}
