package com.google.android.gms.common;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.common.internal.zzaf;
import com.google.android.gms.common.internal.zzag;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.errorprone.annotations.CheckReturnValue;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@CheckReturnValue
public final class s {
    public static final zzh a;
    public static final zzi b;
    public static volatile zzag c;
    public static final Object d;
    public static Context e;

    static {
        new zzf(zzj.zze("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u0010\u008ae\bsù/\u008eQí"));
        new zzg(zzj.zze("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014\u0003£²\u00ad×árÊkì"));
        a = new zzh(zzj.zze("0\u0082\u0004C0\u0082\u0003+ \u0003\u0002\u0001\u0002\u0002\t\u0000Âà\u0087FdJ0\u008d0"));
        b = new zzi(zzj.zze("0\u0082\u0004¨0\u0082\u0003\u0090 \u0003\u0002\u0001\u0002\u0002\t\u0000Õ\u0085¸l}ÓNõ0"));
        d = new Object();
    }

    public static synchronized void a(Context context) {
        if (e == null) {
            if (context != null) {
                e = context.getApplicationContext();
            }
        }
    }

    public static x b(String str, zzk zzkVar, boolean z, boolean z2) {
        try {
            c();
            com.google.android.gms.common.internal.g.i(e);
            try {
                return c.zzh(new zzs(str, (zzj) zzkVar, z, z2), ObjectWrapper.wrap(e.getPackageManager())) ? x.c : new w(new q(z, str, zzkVar));
            } catch (RemoteException e2) {
                return new x("module call", e2, false);
            }
        } catch (DynamiteModule.LoadingException e3) {
            return new x("module init: ".concat(String.valueOf(e3.getMessage())), e3, false);
        }
    }

    public static void c() throws DynamiteModule.LoadingException {
        if (c != null) {
            return;
        }
        com.google.android.gms.common.internal.g.i(e);
        synchronized (d) {
            try {
                if (c == null) {
                    c = zzaf.zzb(DynamiteModule.c(e, DynamiteModule.d, "com.google.android.gms.googlecertificates").b("com.google.android.gms.common.GoogleCertificatesImpl"));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
