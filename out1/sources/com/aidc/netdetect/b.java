package com.aidc.netdetect;

import android.os.RemoteException;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.measurement.internal.g8;
import com.google.android.gms.measurement.internal.p3;
import com.google.android.gms.measurement.internal.p5;
import com.google.android.gms.measurement.internal.x4;
import com.google.android.gms.measurement.internal.zzej;
import com.google.android.gms.measurement.internal.zzq;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6325c;

    public /* synthetic */ b(Object obj, Object obj2, int i10) {
        this.f6323a = i10;
        this.f6325c = obj;
        this.f6324b = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6323a) {
            case 0:
                k kVar = ((a) this.f6325c).f6317b;
                HashMap map = (HashMap) this.f6324b;
                synchronized (kVar.f6362d) {
                    try {
                        for (Map.Entry entry : map.entrySet()) {
                            String str = (String) entry.getKey();
                            List list = (List) entry.getValue();
                            if (kVar.f6362d.get(str) == null && list != null && !list.isEmpty()) {
                                ArrayList arrayList = new ArrayList();
                                arrayList.addAll(list);
                                kVar.f6362d.put(str, arrayList);
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
            default:
                zzq zzqVar = (zzq) this.f6324b;
                g8 g8Var = (g8) this.f6325c;
                zzej zzejVar = g8Var.d;
                x4 x4Var = ((p5) g8Var).a;
                if (zzejVar == null) {
                    p3 p3Var = x4Var.i;
                    x4.k(p3Var);
                    p3Var.f.a("Discarding data. Failed to send app launch");
                    return;
                }
                try {
                    zzejVar.zzj(zzqVar);
                    x4Var.p().m();
                    g8Var.k(zzejVar, (AbstractSafeParcelable) null, zzqVar);
                    g8Var.r();
                    return;
                } catch (RemoteException e10) {
                    p3 p3Var2 = x4Var.i;
                    x4.k(p3Var2);
                    p3Var2.f.b(e10, "Failed to send app launch to the service");
                    return;
                }
        }
    }
}
