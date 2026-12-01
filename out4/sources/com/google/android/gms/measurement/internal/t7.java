package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzcf;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class t7 implements Runnable {
    public final /* synthetic */ zzau a;
    public final /* synthetic */ String b;
    public final /* synthetic */ zzcf c;
    public final /* synthetic */ g8 d;

    public t7(g8 g8Var, zzau zzauVar, String str, zzcf zzcfVar) {
        this.d = g8Var;
        this.a = zzauVar;
        this.b = str;
        this.c = zzcfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzcf zzcfVar = this.c;
        g8 g8Var = this.d;
        try {
            try {
                zzej zzejVar = g8Var.d;
                if (zzejVar != null) {
                    byte[] bArrZzu = zzejVar.zzu(this.a, this.b);
                    g8Var.r();
                    s9 s9Var = g8Var.a.l;
                    x4.i(s9Var);
                    s9Var.B(zzcfVar, bArrZzu);
                    return;
                }
                p3 p3Var = g8Var.a.i;
                x4.k(p3Var);
                p3Var.f.a("Discarding data. Failed to send event to service to bundle");
                s9 s9Var2 = g8Var.a.l;
                x4.i(s9Var2);
                s9Var2.B(zzcfVar, null);
            } catch (RemoteException e) {
                p3 p3Var2 = g8Var.a.i;
                x4.k(p3Var2);
                p3Var2.f.b(e, "Failed to send event to the service to bundle");
                s9 s9Var3 = g8Var.a.l;
                x4.i(s9Var3);
                s9Var3.B(zzcfVar, null);
            }
        } catch (Throwable th) {
            s9 s9Var4 = g8Var.a.l;
            x4.i(s9Var4);
            s9Var4.B(zzcfVar, null);
            throw th;
        }
    }
}
