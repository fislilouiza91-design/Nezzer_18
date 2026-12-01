package com.google.android.gms.internal.auth;

import android.content.Context;
import android.net.Uri;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class q0 {
    public static final Object f = new Object();

    @Nullable
    public static volatile x g;
    public static final AtomicInteger h;
    public final o0 a;
    public final String b;
    public final Object c;
    public volatile int d = -1;
    public volatile Object e;

    static {
        new AtomicReference();
        h = new AtomicInteger();
    }

    public /* synthetic */ q0(o0 o0Var, String str, Object obj) {
        if (o0Var.a == null) {
            throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
        }
        this.a = o0Var;
        this.b = str;
        this.c = obj;
    }

    public static void c(Context context) {
        if (g != null || context == null) {
            return;
        }
        Object obj = f;
        synchronized (obj) {
            try {
                if (g == null) {
                    synchronized (obj) {
                        x xVar = g;
                        Context applicationContext = context.getApplicationContext();
                        if (applicationContext != null) {
                            context = applicationContext;
                        }
                        if (xVar == null || xVar.a != context) {
                            z.b();
                            r0.b();
                            f0.c();
                            g = new x(context, v0.a(new androidx.constraintlayout.motion.widget.e(context)));
                            h.incrementAndGet();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract Object a(Object obj);

    /* JADX WARN: Code duplicated, block: B:20:0x0058 A[PHI: r2
      0x0058: PHI (r2v1 com.google.android.gms.internal.auth.zzdh) = 
      (r2v0 com.google.android.gms.internal.auth.zzdh)
      (r2v5 com.google.android.gms.internal.auth.zzdh)
      (r2v5 com.google.android.gms.internal.auth.zzdh)
     binds: [B:8:0x0016, B:10:0x0024, B:16:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
    public final Object b() {
        String str;
        c0 c0VarA;
        Object objZzb;
        int i = h.get();
        if (this.d < i) {
            synchronized (this) {
                try {
                    if (this.d < i) {
                        x xVar = g;
                        zzdh zzdhVarZzc = zzdh.zzc();
                        Object objA = null;
                        if (xVar != null) {
                            zzdhVarZzc = (zzdh) xVar.b.zza();
                            if (zzdhVarZzc.zzb()) {
                                b0 b0Var = (b0) zzdhVarZzc.zza();
                                Uri uri = this.a.a;
                                String str2 = this.b;
                                b0Var.getClass();
                                androidx.collection.h hVar = uri != null ? (androidx.collection.h) b0Var.a.get(uri.toString()) : null;
                                if (hVar == null) {
                                    str = null;
                                } else {
                                    str = (String) hVar.get("".concat(str2));
                                }
                            } else {
                                str = null;
                            }
                        } else {
                            str = null;
                        }
                        if (xVar == null) {
                            throw new IllegalStateException("Must call PhenotypeFlag.init() first");
                        }
                        Uri uri2 = this.a.a;
                        if (uri2 != null) {
                            c0VarA = h0.a(xVar.a, uri2) ? z.a(xVar.a.getContentResolver(), this.a.a) : null;
                        } else {
                            c0VarA = r0.a();
                        }
                        Object objA2 = (c0VarA == null || (objZzb = c0VarA.zzb(this.b)) == null) ? null : a(objZzb);
                        if (objA2 == null) {
                            if (!this.a.b) {
                                String strB = f0.a(xVar.a).zzb(this.a.b ? null : this.b);
                                if (strB != null) {
                                    objA = a(strB);
                                }
                            }
                            objA2 = objA == null ? this.c : objA;
                        }
                        if (zzdhVarZzc.zzb()) {
                            objA2 = str == null ? this.c : a(str);
                        }
                        this.e = objA2;
                        this.d = i;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.e;
    }
}
