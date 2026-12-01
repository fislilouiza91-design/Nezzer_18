package com.google.android.gms.internal.auth;

import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class u0 implements s0 {
    public volatile s0 a;

    @CheckForNull
    public Object b;

    public final String toString() {
        Object objB = this.a;
        if (objB == t0.a) {
            objB = android.taobao.windvane.extra.uc.i.b("<supplier that returned ", String.valueOf(this.b), ">");
        }
        return android.taobao.windvane.extra.uc.i.b("Suppliers.memoize(", String.valueOf(objB), ")");
    }

    @Override // com.google.android.gms.internal.auth.s0
    public final Object zza() {
        s0 s0Var = this.a;
        t0 t0Var = t0.a;
        if (s0Var != t0Var) {
            synchronized (this) {
                try {
                    if (this.a != t0Var) {
                        Object objZza = this.a.zza();
                        this.b = objZza;
                        this.a = t0Var;
                        return objZza;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.b;
    }
}
