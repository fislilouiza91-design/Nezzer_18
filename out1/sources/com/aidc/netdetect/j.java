package com.aidc.netdetect;

import android.os.RemoteException;
import com.google.android.gms.measurement.internal.g8;
import com.google.android.gms.measurement.internal.p3;
import com.google.android.gms.measurement.internal.p5;
import com.google.android.gms.measurement.internal.x4;
import com.google.android.gms.measurement.internal.zzej;
import com.google.android.gms.measurement.internal.zzq;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6358c;

    public /* synthetic */ j(Object obj, Object obj2, int i10) {
        this.f6356a = i10;
        this.f6358c = obj;
        this.f6357b = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6356a) {
            case 0:
                ArrayList<g> arrayList = (ArrayList) this.f6357b;
                if (!arrayList.isEmpty()) {
                    for (g gVar : arrayList) {
                        String str = gVar.f6343d;
                        fh.b.b("netd.NetDetectScheduleMgr", "非周期任务开始调度, task: " + str);
                        ((k) this.f6358c).b(gVar, str);
                        fh.b.b("netd.NetDetectScheduleMgr", "非周期任务执行完成, task:" + str);
                        try {
                            Thread.sleep(2000L);
                        } catch (InterruptedException e10) {
                            e10.printStackTrace();
                        }
                    }
                    break;
                }
                break;
            default:
                zzq zzqVar = (zzq) this.f6357b;
                g8 g8Var = (g8) this.f6358c;
                zzej zzejVar = g8Var.d;
                x4 x4Var = ((p5) g8Var).a;
                if (zzejVar == null) {
                    p3 p3Var = x4Var.i;
                    x4.k(p3Var);
                    p3Var.f.a("Failed to send measurementEnabled to service");
                } else {
                    try {
                        zzejVar.zzs(zzqVar);
                        g8Var.r();
                    } catch (RemoteException e11) {
                        p3 p3Var2 = x4Var.i;
                        x4.k(p3Var2);
                        p3Var2.f.b(e11, "Failed to send measurementEnabled to the service");
                    }
                }
                break;
        }
    }
}
