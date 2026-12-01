package com.google.android.gms.internal.auth;

import java.io.Serializable;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
final class zzdk implements Serializable, s0 {
    final s0 zza;
    volatile transient boolean zzb;

    @CheckForNull
    transient Object zzc;

    public zzdk(s0 s0Var) {
        this.zza = s0Var;
    }

    public final String toString() {
        return android.taobao.windvane.extra.uc.i.b("Suppliers.memoize(", (this.zzb ? android.taobao.windvane.extra.uc.i.b("<supplier that returned ", String.valueOf(this.zzc), ">") : this.zza).toString(), ")");
    }

    @Override // com.google.android.gms.internal.auth.s0
    public final Object zza() {
        if (!this.zzb) {
            synchronized (this) {
                try {
                    if (!this.zzb) {
                        Object objZza = this.zza.zza();
                        this.zzc = objZza;
                        this.zzb = true;
                        return objZza;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.zzc;
    }
}
