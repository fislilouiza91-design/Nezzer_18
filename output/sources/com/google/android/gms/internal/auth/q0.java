package com.google.android.gms.internal.auth;

import android.content.Context;
import android.net.Uri;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class q0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Object f43694f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public static volatile x f43695g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final AtomicInteger f43696h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o0 f43697a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f43698b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f43699c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile int f43700d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile Object f43701e;

    static {
        new AtomicReference();
        f43696h = new AtomicInteger();
    }

    public /* synthetic */ q0(o0 o0Var, String str, Object obj) {
        if (o0Var.f43674a == null) {
            throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
        }
        this.f43697a = o0Var;
        this.f43698b = str;
        this.f43699c = obj;
    }

    public static void c(Context context) {
        if (f43695g != null || context == null) {
            return;
        }
        Object obj = f43694f;
        synchronized (obj) {
            try {
                if (f43695g == null) {
                    synchronized (obj) {
                        x xVar = f43695g;
                        Context applicationContext = context.getApplicationContext();
                        if (applicationContext != null) {
                            context = applicationContext;
                        }
                        if (xVar == null || xVar.f43749a != context) {
                            z.b();
                            r0.b();
                            f0.c();
                            f43695g = new x(context, v0.a(new androidx.constraintlayout.motion.widget.e(context)));
                            f43696h.incrementAndGet();
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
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
        int i12 = f43696h.get();
        if (this.f43700d < i12) {
            synchronized (this) {
                try {
                    if (this.f43700d < i12) {
                        x xVar = f43695g;
                        zzdh zzdhVarZzc = zzdh.zzc();
                        Object objA = null;
                        if (xVar != null) {
                            zzdhVarZzc = (zzdh) xVar.f43750b.zza();
                            if (zzdhVarZzc.zzb()) {
                                b0 b0Var = (b0) zzdhVarZzc.zza();
                                Uri uri = this.f43697a.f43674a;
                                String str2 = this.f43698b;
                                b0Var.getClass();
                                androidx.collection.h hVar = uri != null ? (androidx.collection.h) b0Var.f43604a.get(uri.toString()) : null;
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
                        Uri uri2 = this.f43697a.f43674a;
                        if (uri2 != null) {
                            c0VarA = h0.a(xVar.f43749a, uri2) ? z.a(xVar.f43749a.getContentResolver(), this.f43697a.f43674a) : null;
                        } else {
                            c0VarA = r0.a();
                        }
                        Object objA2 = (c0VarA == null || (objZzb = c0VarA.zzb(this.f43698b)) == null) ? null : a(objZzb);
                        if (objA2 == null) {
                            if (!this.f43697a.f43675b) {
                                String strZzb = f0.a(xVar.f43749a).zzb(this.f43697a.f43675b ? null : this.f43698b);
                                if (strZzb != null) {
                                    objA = a(strZzb);
                                }
                            }
                            objA2 = objA == null ? this.f43699c : objA;
                        }
                        if (zzdhVarZzc.zzb()) {
                            objA2 = str == null ? this.f43699c : a(str);
                        }
                        this.f43701e = objA2;
                        this.f43700d = i12;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f43701e;
    }
}
