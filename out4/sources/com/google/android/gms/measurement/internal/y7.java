package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzcf;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class y7 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ zzq c;
    public final /* synthetic */ zzcf d;
    public final /* synthetic */ g8 e;

    public y7(g8 g8Var, String str, String str2, zzq zzqVar, zzcf zzcfVar) {
        this.e = g8Var;
        this.a = str;
        this.b = str2;
        this.c = zzqVar;
        this.d = zzcfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzq zzqVar = this.c;
        String str = this.b;
        String str2 = this.a;
        zzcf zzcfVar = this.d;
        g8 g8Var = this.e;
        x4 x4Var = g8Var.a;
        ArrayList arrayList = new ArrayList();
        try {
            try {
                zzej zzejVar = g8Var.d;
                if (zzejVar != null) {
                    ArrayList arrayListP = s9.p(zzejVar.zzf(str2, str, zzqVar));
                    g8Var.r();
                    s9 s9Var = x4Var.l;
                    x4.i(s9Var);
                    s9Var.z(zzcfVar, arrayListP);
                    return;
                }
                p3 p3Var = x4Var.i;
                x4.k(p3Var);
                p3Var.f.c(str2, str, "Failed to get conditional properties; not connected to service");
                s9 s9Var2 = x4Var.l;
                x4.i(s9Var2);
                s9Var2.z(zzcfVar, arrayList);
            } catch (RemoteException e) {
                p3 p3Var2 = x4Var.i;
                x4.k(p3Var2);
                p3Var2.f.d("Failed to get conditional properties; remote exception", str2, str, e);
                s9 s9Var3 = x4Var.l;
                x4.i(s9Var3);
                s9Var3.z(zzcfVar, arrayList);
            }
        } catch (Throwable th) {
            s9 s9Var4 = x4Var.l;
            x4.i(s9Var4);
            s9Var4.z(zzcfVar, arrayList);
            throw th;
        }
    }
}
