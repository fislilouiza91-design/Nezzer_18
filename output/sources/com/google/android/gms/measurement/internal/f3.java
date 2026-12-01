package com.google.android.gms.measurement.internal;

import androidx.annotation.GuardedBy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f3 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object f44033g = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f44034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d3 f44035b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f44036c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f44037d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f44038e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @GuardedBy("cachingLock")
    public volatile Object f44039f = null;

    public /* synthetic */ f3(String str, Object obj, Object obj2, d3 d3Var) {
        this.f44034a = str;
        this.f44036c = obj;
        this.f44037d = obj2;
        this.f44035b = d3Var;
    }

    public final Object a(Object obj) {
        synchronized (this.f44038e) {
        }
        if (obj != null) {
            return obj;
        }
        if (e3.f44016a == null) {
            return this.f44036c;
        }
        synchronized (f44033g) {
            try {
                if (w5.a()) {
                    return this.f44039f == null ? this.f44036c : this.f44039f;
                }
                try {
                    for (f3 f3Var : g3.f44062a) {
                        if (w5.a()) {
                            throw new IllegalStateException("Refreshing flag cache must be done on a worker thread.");
                        }
                        Object objZza = null;
                        try {
                            d3 d3Var = f3Var.f44035b;
                            if (d3Var != null) {
                                objZza = d3Var.zza();
                            }
                        } catch (IllegalStateException unused) {
                        }
                        synchronized (f44033g) {
                            f3Var.f44039f = objZza;
                        }
                    }
                } catch (SecurityException unused2) {
                }
                d3 d3Var2 = this.f44035b;
                if (d3Var2 == null) {
                    return this.f44036c;
                }
                try {
                    return d3Var2.zza();
                } catch (IllegalStateException unused3) {
                    return this.f44036c;
                } catch (SecurityException unused4) {
                    return this.f44036c;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
