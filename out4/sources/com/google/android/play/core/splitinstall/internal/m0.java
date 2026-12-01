package com.google.android.play.core.splitinstall.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class m0 implements o0, l0 {
    public static final Object c = new Object();
    public volatile o0 a;
    public volatile Object b = c;

    public m0(o0 o0Var) {
        this.a = o0Var;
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
        Object obj = this.b;
        Object obj2 = c;
        if (obj != obj2) {
            return obj;
        }
        synchronized (this) {
            try {
                objZza = this.b;
                if (objZza == obj2) {
                    objZza = this.a.zza();
                    Object obj3 = this.b;
                    if (obj3 != obj2 && obj3 != objZza) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + objZza + ". This is likely due to a circular dependency.");
                    }
                    this.b = objZza;
                    this.a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return objZza;
    }
}
