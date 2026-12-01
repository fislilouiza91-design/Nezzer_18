package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.google.android.gms.internal.measurement.zzbr;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e4 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44017a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f44018b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f44019c;

    public e4(f4 f4Var, zzbr zzbrVar, f4 f4Var2) {
        this.f44019c = f4Var;
        this.f44018b = zzbrVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f44017a) {
            case 0:
                f4 f4Var = (f4) this.f44019c;
                zzbr zzbrVar = (zzbr) this.f44018b;
                x4 x4Var = f4Var.f44041b.f44114a;
                v4 v4Var = x4Var.f44631j;
                x4.k(v4Var);
                v4Var.g();
                Bundle bundle = new Bundle();
                bundle.putString("package_name", f4Var.f44040a);
                try {
                    if (zzbrVar.zzd(bundle) == null) {
                        p3 p3Var = x4Var.f44630i;
                        x4.k(p3Var);
                        p3Var.f44404f.a("Install Referrer Service returned a null response");
                    }
                    break;
                } catch (Exception e12) {
                    p3 p3Var2 = x4Var.f44630i;
                    x4.k(p3Var2);
                    p3Var2.f44404f.b(e12.getMessage(), "Exception occurred while retrieving the Install Referrer");
                }
                v4 v4Var2 = x4Var.f44631j;
                x4.k(v4Var2);
                v4Var2.g();
                throw new IllegalStateException("Unexpected call on client side");
            default:
                synchronized (((pl1.k0) this.f44019c).f65826c) {
                    try {
                        pl1.p0 p0Var = ((pl1.k0) this.f44019c).f65825b;
                        if (p0Var != null) {
                            ((pl1.d) this.f44018b).c();
                            p0Var.f65841a.countDown();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
        }
    }

    public e4(pl1.k0 k0Var, pl1.d dVar) {
        this.f44019c = k0Var;
        this.f44018b = dVar;
    }
}
