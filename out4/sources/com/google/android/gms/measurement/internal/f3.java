package com.google.android.gms.measurement.internal;

import androidx.annotation.GuardedBy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f3 {
    public static final Object g = new Object();
    public final String a;
    public final d3 b;
    public final Object c;
    public final Object d;
    public final Object e = new Object();

    @GuardedBy("cachingLock")
    public volatile Object f = null;

    public /* synthetic */ f3(String str, Object obj, Object obj2, d3 d3Var) {
        this.a = str;
        this.c = obj;
        this.d = obj2;
        this.b = d3Var;
    }

    public final Object a(Object obj) {
        synchronized (this.e) {
        }
        if (obj != null) {
            return obj;
        }
        if (e3.a == null) {
            return this.c;
        }
        synchronized (g) {
            try {
                if (w5.a()) {
                    return this.f == null ? this.c : this.f;
                }
                try {
                    for (f3 f3Var : g3.a) {
                        if (w5.a()) {
                            throw new IllegalStateException("Refreshing flag cache must be done on a worker thread.");
                        }
                        Object objZza = null;
                        try {
                            d3 d3Var = f3Var.b;
                            if (d3Var != null) {
                                objZza = d3Var.zza();
                            }
                        } catch (IllegalStateException unused) {
                        }
                        synchronized (g) {
                            f3Var.f = objZza;
                        }
                    }
                } catch (SecurityException unused2) {
                }
                d3 d3Var2 = this.b;
                if (d3Var2 == null) {
                    return this.c;
                }
                try {
                    return d3Var2.zza();
                } catch (IllegalStateException unused3) {
                    return this.c;
                } catch (SecurityException unused4) {
                    return this.c;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
