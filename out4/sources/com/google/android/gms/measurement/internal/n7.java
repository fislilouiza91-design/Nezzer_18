package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzcf;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class n7 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ zzq c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ zzcf e;
    public final /* synthetic */ g8 f;

    public n7(g8 g8Var, String str, String str2, zzq zzqVar, boolean z, zzcf zzcfVar) {
        this.f = g8Var;
        this.a = str;
        this.b = str2;
        this.c = zzqVar;
        this.d = z;
        this.e = zzcfVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        zzq zzqVar = this.c;
        String str = this.a;
        zzcf zzcfVar = this.e;
        g8 g8Var = this.f;
        x4 x4Var = g8Var.a;
        Bundle bundle = new Bundle();
        try {
            try {
                zzej zzejVar = g8Var.d;
                String str2 = this.b;
                if (zzejVar == null) {
                    p3 p3Var = x4Var.i;
                    x4.k(p3Var);
                    p3Var.f.c(str, str2, "Failed to get user properties; not connected to service");
                    s9 s9Var = x4Var.l;
                    x4.i(s9Var);
                    s9Var.A(zzcfVar, bundle);
                    return;
                }
                List<zzlk> listZzh = zzejVar.zzh(str, str2, this.d, zzqVar);
                Bundle bundle2 = new Bundle();
                if (listZzh != null) {
                    for (zzlk zzlkVar : listZzh) {
                        String str3 = zzlkVar.zze;
                        if (str3 != null) {
                            bundle2.putString(zzlkVar.zzb, str3);
                        } else {
                            Long l = zzlkVar.zzd;
                            if (l != null) {
                                bundle2.putLong(zzlkVar.zzb, l.longValue());
                            } else {
                                Double d = zzlkVar.zzg;
                                if (d != null) {
                                    bundle2.putDouble(zzlkVar.zzb, d.doubleValue());
                                }
                            }
                        }
                    }
                }
                try {
                    g8Var.r();
                    s9 s9Var2 = x4Var.l;
                    x4.i(s9Var2);
                    s9Var2.A(zzcfVar, bundle2);
                } catch (RemoteException e) {
                    e = e;
                    bundle = bundle2;
                    p3 p3Var2 = x4Var.i;
                    x4.k(p3Var2);
                    p3Var2.f.c(str, e, "Failed to get user properties; remote exception");
                    s9 s9Var3 = x4Var.l;
                    x4.i(s9Var3);
                    s9Var3.A(zzcfVar, bundle);
                } catch (Throwable th) {
                    th = th;
                    bundle = bundle2;
                    s9 s9Var4 = x4Var.l;
                    x4.i(s9Var4);
                    s9Var4.A(zzcfVar, bundle);
                    throw th;
                }
            } catch (RemoteException e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
