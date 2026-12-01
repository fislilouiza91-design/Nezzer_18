package com.google.android.gms.internal.auth;

import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class u0 implements s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile s0 f43736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @CheckForNull
    public Object f43737b;

    public final String toString() {
        Object objB = this.f43736a;
        if (objB == t0.f43725a) {
            objB = android.taobao.windvane.extra.uc.i.b("<supplier that returned ", String.valueOf(this.f43737b), ">");
        }
        return android.taobao.windvane.extra.uc.i.b("Suppliers.memoize(", String.valueOf(objB), ")");
    }

    @Override // com.google.android.gms.internal.auth.s0
    public final Object zza() {
        s0 s0Var = this.f43736a;
        t0 t0Var = t0.f43725a;
        if (s0Var != t0Var) {
            synchronized (this) {
                try {
                    if (this.f43736a != t0Var) {
                        Object objZza = this.f43736a.zza();
                        this.f43737b = objZza;
                        this.f43736a = t0Var;
                        return objZza;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f43737b;
    }
}
