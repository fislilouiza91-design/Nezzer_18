package com.alibaba.analytics;

import android.os.RemoteException;
import com.google.android.gms.measurement.internal.g8;
import com.google.android.gms.measurement.internal.p3;
import com.google.android.gms.measurement.internal.p5;
import com.google.android.gms.measurement.internal.x4;
import com.google.android.gms.measurement.internal.zzej;
import com.google.android.gms.measurement.internal.zzq;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9010a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9011b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f9012c;

    public i(g8 g8Var, zzq zzqVar) {
        this.f9012c = g8Var;
        this.f9011b = zzqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9010a) {
            case 0:
                try {
                    AnalyticsMgr.f8852b.setGlobalProperty((String) this.f9011b, (String) this.f9012c);
                } catch (RemoteException e10) {
                    AnalyticsMgr.c(e10);
                    return;
                }
                break;
            default:
                zzq zzqVar = (zzq) this.f9011b;
                g8 g8Var = (g8) this.f9012c;
                zzej zzejVar = g8Var.d;
                x4 x4Var = ((p5) g8Var).a;
                if (zzejVar == null) {
                    p3 p3Var = x4Var.i;
                    x4.k(p3Var);
                    p3Var.f.a("Failed to send consent settings to service");
                } else {
                    try {
                        zzejVar.zzp(zzqVar);
                        g8Var.r();
                    } catch (RemoteException e11) {
                        p3 p3Var2 = x4Var.i;
                        x4.k(p3Var2);
                        p3Var2.f.b(e11, "Failed to send consent settings to the service");
                    }
                }
                break;
        }
    }

    public i(String str, String str2) {
        this.f9011b = str;
        this.f9012c = str2;
    }
}
