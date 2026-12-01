package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.measurement.internal.g8;
import com.google.android.gms.measurement.internal.p3;
import com.google.android.gms.measurement.internal.x4;
import com.google.android.gms.measurement.internal.zzej;
import com.google.android.gms.measurement.internal.zzq;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ e1(int i, Object obj, Object obj2, Object obj3) {
        this.a = i;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                f1 f1Var = (f1) this.d;
                int i = f1Var.b;
                LifecycleCallback lifecycleCallback = (LifecycleCallback) this.b;
                if (i > 0) {
                    Bundle bundle = f1Var.c;
                    lifecycleCallback.d(bundle != null ? bundle.getBundle((String) this.c) : null);
                }
                if (f1Var.b >= 2) {
                    lifecycleCallback.g();
                }
                if (f1Var.b >= 3) {
                    lifecycleCallback.e();
                }
                if (f1Var.b >= 4) {
                    lifecycleCallback.h();
                }
                break;
            default:
                zzq zzqVar = (zzq) this.b;
                g8 g8Var = (g8) this.d;
                zzej zzejVar = g8Var.d;
                x4 x4Var = g8Var.a;
                if (zzejVar == null) {
                    p3 p3Var = x4Var.i;
                    x4.k(p3Var);
                    p3Var.f.a("Failed to send default event parameters to service");
                } else {
                    try {
                        zzejVar.zzr((Bundle) this.c, zzqVar);
                    } catch (RemoteException e) {
                        p3 p3Var2 = x4Var.i;
                        x4.k(p3Var2);
                        p3Var2.f.b(e, "Failed to send default event parameters to service");
                    }
                }
                break;
        }
    }
}
