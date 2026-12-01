package com.google.android.play.core.splitinstall.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class m0 implements o0, l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f46289c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile o0 f46290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Object f46291b = f46289c;

    public m0(o0 o0Var) {
        this.f46290a = o0Var;
    }

    public static l0 a(o0 o0Var) {
        return o0Var instanceof l0 ? (l0) o0Var : new m0(o0Var);
    }

    public static o0 b(o0 o0Var) {
        return o0Var instanceof m0 ? o0Var : new m0(o0Var);
    }

    @Override // com.google.android.play.core.splitinstall.internal.o0
    public final Object zza() {
        Object objZza;
        Object obj = this.f46291b;
        Object obj2 = f46289c;
        if (obj != obj2) {
            return obj;
        }
        synchronized (this) {
            try {
                objZza = this.f46291b;
                if (objZza == obj2) {
                    objZza = this.f46290a.zza();
                    Object obj3 = this.f46291b;
                    if (obj3 != obj2 && obj3 != objZza) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + objZza + ". This is likely due to a circular dependency.");
                    }
                    this.f46291b = objZza;
                    this.f46290a = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return objZza;
    }
}
