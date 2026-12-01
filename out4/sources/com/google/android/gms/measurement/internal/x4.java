package com.google.android.gms.measurement.internal;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.google.android.gms.internal.measurement.zzcl;
import com.google.android.gms.internal.measurement.zzib;
import java.util.concurrent.atomic.AtomicInteger;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class x4 implements r5 {
    public static volatile x4 H;
    public volatile Boolean A;

    @VisibleForTesting
    public final Boolean B;

    @VisibleForTesting
    public final Boolean C;
    public volatile boolean D;
    public int E;

    @VisibleForTesting
    public final long G;
    public final Context a;
    public final String b;
    public final String c;
    public final String d;
    public final boolean e;
    public final w5 f;
    public final f g;
    public final d4 h;
    public final p3 i;
    public final v4 j;
    public final x8 k;
    public final s9 l;
    public final k3 m;
    public final ei1.c n;
    public final l7 o;
    public final z6 p;
    public final z1 q;
    public final d7 r;
    public final String s;
    public j3 t;
    public g8 u;
    public n v;
    public h3 w;
    public Boolean y;
    public long z;
    public boolean x = false;
    public final AtomicInteger F = new AtomicInteger(0);

    public x4(a6 a6Var) {
        Bundle bundle;
        Context context = a6Var.a;
        w5 w5Var = new w5();
        this.f = w5Var;
        e3.a = w5Var;
        this.a = context;
        this.b = a6Var.b;
        this.c = a6Var.c;
        this.d = a6Var.d;
        this.e = a6Var.h;
        this.A = a6Var.e;
        this.s = a6Var.j;
        this.D = true;
        zzcl zzclVar = a6Var.g;
        if (zzclVar != null && (bundle = zzclVar.zzg) != null) {
            Object obj = bundle.get("measurementEnabled");
            if (obj instanceof Boolean) {
                this.B = (Boolean) obj;
            }
            Object obj2 = zzclVar.zzg.get("measurementDeactivated");
            if (obj2 instanceof Boolean) {
                this.C = (Boolean) obj2;
            }
        }
        zzib.zzd(context);
        this.n = ei1.c.a;
        Long l = a6Var.i;
        this.G = l != null ? l.longValue() : System.currentTimeMillis();
        f fVar = new f(this);
        fVar.c = d.a;
        this.g = fVar;
        d4 d4Var = new d4(this);
        d4Var.j();
        this.h = d4Var;
        p3 p3Var = new p3(this);
        p3Var.j();
        this.i = p3Var;
        s9 s9Var = new s9(this);
        s9Var.j();
        this.l = s9Var;
        this.m = new k3(new z5(this));
        this.q = new z1(this);
        l7 l7Var = new l7(this);
        l7Var.i();
        this.o = l7Var;
        z6 z6Var = new z6(this);
        z6Var.i();
        this.p = z6Var;
        x8 x8Var = new x8(this);
        x8Var.i();
        this.k = x8Var;
        d7 d7Var = new d7(this);
        d7Var.j();
        this.r = d7Var;
        v4 v4Var = new v4(this);
        v4Var.j();
        this.j = v4Var;
        zzcl zzclVar2 = a6Var.g;
        boolean z = zzclVar2 == null || zzclVar2.zzb == 0;
        if (context.getApplicationContext() instanceof Application) {
            j(z6Var);
            if (z6Var.a.a.getApplicationContext() instanceof Application) {
                Application application = (Application) z6Var.a.a.getApplicationContext();
                if (z6Var.c == null) {
                    z6Var.c = new y6(z6Var);
                }
                if (z) {
                    application.unregisterActivityLifecycleCallbacks(z6Var.c);
                    application.registerActivityLifecycleCallbacks(z6Var.c);
                    p3 p3Var2 = z6Var.a.i;
                    k(p3Var2);
                    p3Var2.n.a("Registered activity lifecycle callback");
                }
            }
        } else {
            k(p3Var);
            p3Var.i.a("Application context is not an Application");
        }
        v4Var.o(new w4(this, a6Var, 0));
    }

    public static final void i(p5 p5Var) {
        if (p5Var == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    public static final void j(v3 v3Var) {
        if (v3Var == null) {
            throw new IllegalStateException("Component not created");
        }
        if (!v3Var.b) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(v3Var.getClass())));
        }
    }

    public static final void k(q5 q5Var) {
        if (q5Var == null) {
            throw new IllegalStateException("Component not created");
        }
        if (!q5Var.b) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(q5Var.getClass())));
        }
    }

    public static x4 r(Context context, zzcl zzclVar, Long l) {
        Bundle bundle;
        if (zzclVar != null && (zzclVar.zze == null || zzclVar.zzf == null)) {
            zzclVar = new zzcl(zzclVar.zza, zzclVar.zzb, zzclVar.zzc, zzclVar.zzd, null, null, zzclVar.zzg, null);
        }
        com.google.android.gms.common.internal.g.i(context);
        com.google.android.gms.common.internal.g.i(context.getApplicationContext());
        if (H == null) {
            synchronized (x4.class) {
                try {
                    if (H == null) {
                        H = new x4(new a6(context, zzclVar, l));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (zzclVar != null && (bundle = zzclVar.zzg) != null && bundle.containsKey("dataCollectionDefaultEnabled")) {
            com.google.android.gms.common.internal.g.i(H);
            H.A = Boolean.valueOf(zzclVar.zzg.getBoolean("dataCollectionDefaultEnabled"));
        }
        com.google.android.gms.common.internal.g.i(H);
        return H;
    }

    @Override // com.google.android.gms.measurement.internal.r5
    @Pure
    public final ei1.b a() {
        return this.n;
    }

    @Override // com.google.android.gms.measurement.internal.r5
    @Pure
    public final w5 b() {
        return this.f;
    }

    @Override // com.google.android.gms.measurement.internal.r5
    @Pure
    public final Context c() {
        return this.a;
    }

    @Override // com.google.android.gms.measurement.internal.r5
    @Pure
    public final p3 d() {
        p3 p3Var = this.i;
        k(p3Var);
        return p3Var;
    }

    public final void e() {
        this.F.incrementAndGet();
    }

    @Override // com.google.android.gms.measurement.internal.r5
    @Pure
    public final v4 f() {
        v4 v4Var = this.j;
        k(v4Var);
        return v4Var;
    }

    @WorkerThread
    public final boolean g() {
        return l() == 0;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0034  */
    /* JADX WARN: Code duplicated, block: B:25:0x0076  */
    /* JADX WARN: Code duplicated, block: B:28:0x007f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0096  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a6  */
    @WorkerThread
    public final boolean h() {
        s9 s9Var;
        boolean z;
        boolean z2;
        String strL;
        h3 h3VarO;
        h3 h3VarO2;
        if (!this.x) {
            throw new IllegalStateException("AppMeasurement is not initialized");
        }
        v4 v4Var = this.j;
        k(v4Var);
        v4Var.g();
        Boolean bool = this.y;
        ei1.c cVar = this.n;
        if (bool == null || this.z == 0) {
            cVar.getClass();
            this.z = SystemClock.elapsedRealtime();
            s9Var = this.l;
            i(s9Var);
            z = true;
            if (s9Var.N("android.permission.INTERNET") || !s9Var.N("android.permission.ACCESS_NETWORK_STATE")) {
                z2 = false;
            } else {
                Context context = this.a;
                if (gi1.c.a(context).c() || this.g.s() || (s9.T(context) && s9.U(context))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            this.y = Boolean.valueOf(z2);
            if (z2) {
                strL = o().l();
                h3VarO = o();
                h3VarO.h();
                if (!s9Var.G(strL, h3VarO.m)) {
                    h3VarO2 = o();
                    h3VarO2.h();
                    if (TextUtils.isEmpty(h3VarO2.m)) {
                        z = false;
                    }
                }
                this.y = Boolean.valueOf(z);
            }
        } else if (!bool.booleanValue()) {
            cVar.getClass();
            if (Math.abs(SystemClock.elapsedRealtime() - this.z) > 1000) {
                cVar.getClass();
                this.z = SystemClock.elapsedRealtime();
                s9Var = this.l;
                i(s9Var);
                z = true;
                if (s9Var.N("android.permission.INTERNET")) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                this.y = Boolean.valueOf(z2);
                if (z2) {
                    strL = o().l();
                    h3VarO = o();
                    h3VarO.h();
                    if (!s9Var.G(strL, h3VarO.m)) {
                        h3VarO2 = o();
                        h3VarO2.h();
                        if (TextUtils.isEmpty(h3VarO2.m)) {
                            z = false;
                        }
                    }
                    this.y = Boolean.valueOf(z);
                }
            }
        }
        return this.y.booleanValue();
    }

    @WorkerThread
    public final int l() {
        v4 v4Var = this.j;
        k(v4Var);
        v4Var.g();
        if (this.g.q()) {
            return 1;
        }
        Boolean bool = this.C;
        if (bool != null && bool.booleanValue()) {
            return 2;
        }
        v4 v4Var2 = this.j;
        k(v4Var2);
        v4Var2.g();
        if (!this.D) {
            return 8;
        }
        d4 d4Var = this.h;
        i(d4Var);
        d4Var.g();
        Boolean boolValueOf = d4Var.k().contains("measurement_enabled") ? Boolean.valueOf(d4Var.k().getBoolean("measurement_enabled", true)) : null;
        if (boolValueOf != null) {
            return boolValueOf.booleanValue() ? 0 : 3;
        }
        f fVar = this.g;
        w5 w5Var = fVar.a.f;
        Boolean boolN = fVar.n("firebase_analytics_collection_enabled");
        if (boolN != null) {
            return boolN.booleanValue() ? 0 : 4;
        }
        Boolean bool2 = this.B;
        if (bool2 != null) {
            return bool2.booleanValue() ? 0 : 5;
        }
        return (this.A == null || this.A.booleanValue()) ? 0 : 7;
    }

    @Pure
    public final z1 m() {
        z1 z1Var = this.q;
        if (z1Var != null) {
            return z1Var;
        }
        throw new IllegalStateException("Component not created");
    }

    @Pure
    public final n n() {
        k(this.v);
        return this.v;
    }

    @Pure
    public final h3 o() {
        j(this.w);
        return this.w;
    }

    @Pure
    public final j3 p() {
        j(this.t);
        return this.t;
    }

    @Pure
    public final k3 q() {
        return this.m;
    }

    @Pure
    public final g8 s() {
        j(this.u);
        return this.u;
    }
}
