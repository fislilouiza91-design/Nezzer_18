package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.annotation.GuardedBy;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.facebook.AuthenticationTokenClaims;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class l7 extends v3 {
    public volatile f7 c;
    public volatile f7 d;

    @VisibleForTesting
    public f7 e;
    public final ConcurrentHashMap f;

    @GuardedBy("activityLock")
    public Activity g;

    @GuardedBy("activityLock")
    public volatile boolean h;
    public volatile f7 i;
    public f7 j;

    @GuardedBy("activityLock")
    public boolean k;
    public final Object l;

    public l7(x4 x4Var) {
        super(x4Var);
        this.l = new Object();
        this.f = new ConcurrentHashMap();
    }

    @Override // com.google.android.gms.measurement.internal.v3
    public final boolean j() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002d  */
    @WorkerThread
    public final void k(f7 f7Var, f7 f7Var2, long j, boolean z, Bundle bundle) {
        boolean z2;
        long j2;
        g();
        boolean z3 = false;
        if (f7Var2 != null) {
            if (f7Var2.c == f7Var.c && u0.a(f7Var2.b, f7Var.b) && u0.a(f7Var2.a, f7Var.a)) {
                z2 = false;
            } else {
                z2 = true;
            }
        } else {
            z2 = true;
        }
        if (z && this.e != null) {
            z3 = true;
        }
        boolean z4 = f7Var.e;
        x4 x4Var = this.a;
        if (z2) {
            Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            s9.s(f7Var, bundle2, true);
            if (f7Var2 != null) {
                String str = f7Var2.a;
                if (str != null) {
                    bundle2.putString("_pn", str);
                }
                String str2 = f7Var2.b;
                if (str2 != null) {
                    bundle2.putString("_pc", str2);
                }
                bundle2.putLong("_pi", f7Var2.c);
            }
            if (z3) {
                x8 x8Var = x4Var.k;
                x4.j(x8Var);
                v8 v8Var = x8Var.f;
                j2 = 0;
                long j3 = j - v8Var.b;
                v8Var.b = j;
                if (j3 > 0) {
                    s9 s9Var = x4Var.l;
                    x4.i(s9Var);
                    s9Var.q(bundle2, j3);
                }
            } else {
                j2 = 0;
            }
            if (!x4Var.g.p()) {
                bundle2.putLong("_mst", 1L);
            }
            String str3 = true != z4 ? "auto" : "app";
            x4Var.n.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (z4) {
                long j4 = f7Var.f;
                if (j4 != j2) {
                    jCurrentTimeMillis = j4;
                }
            }
            z6 z6Var = x4Var.p;
            x4.j(z6Var);
            z6Var.o(str3, "_vs", bundle2, jCurrentTimeMillis);
        }
        if (z3) {
            l(this.e, true, j);
        }
        this.e = f7Var;
        if (z4) {
            this.j = f7Var;
        }
        g8 g8VarS = x4Var.s();
        g8VarS.g();
        g8VarS.h();
        g8VarS.s(new com.aidc.netdetect.c(g8VarS, f7Var, 1));
    }

    @WorkerThread
    public final void l(f7 f7Var, boolean z, long j) {
        x4 x4Var = this.a;
        z1 z1VarM = x4Var.m();
        x4Var.n.getClass();
        z1VarM.j(SystemClock.elapsedRealtime());
        boolean z2 = f7Var != null && f7Var.d;
        x8 x8Var = x4Var.k;
        x4.j(x8Var);
        if (!x8Var.f.a(j, z2, z) || f7Var == null) {
            return;
        }
        f7Var.d = false;
    }

    @WorkerThread
    public final f7 m(boolean z) {
        h();
        g();
        if (!z) {
            return this.e;
        }
        f7 f7Var = this.e;
        return f7Var != null ? f7Var : this.j;
    }

    @VisibleForTesting
    public final String n(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            return "Activity";
        }
        String[] strArrSplit = canonicalName.split("\\.");
        int length = strArrSplit.length;
        String str = length > 0 ? strArrSplit[length - 1] : "";
        int length2 = str.length();
        this.a.getClass();
        return length2 > 100 ? str.substring(0, 100) : str;
    }

    @MainThread
    public final void o(Activity activity, Bundle bundle) {
        Bundle bundle2;
        if (!this.a.g.p() || bundle == null || (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) == null) {
            return;
        }
        this.f.put(activity, new f7(bundle2.getString(AuthenticationTokenClaims.JSON_KEY_NAME), bundle2.getString("referrer_name"), bundle2.getLong(ProtocolConst.KEY_ID)));
    }

    @MainThread
    public final f7 p(@NonNull Activity activity) {
        com.google.android.gms.common.internal.g.i(activity);
        f7 f7Var = (f7) this.f.get(activity);
        if (f7Var == null) {
            String strN = n(activity.getClass());
            s9 s9Var = this.a.l;
            x4.i(s9Var);
            f7 f7Var2 = new f7(null, strN, s9Var.j0());
            this.f.put(activity, f7Var2);
            f7Var = f7Var2;
        }
        return this.i != null ? this.i : f7Var;
    }

    @MainThread
    public final void q(Activity activity, f7 f7Var, boolean z) {
        f7 f7Var2;
        f7 f7Var3 = this.c == null ? this.d : this.c;
        if (f7Var.b == null) {
            f7Var2 = new f7(f7Var.a, f7Var.c, f7Var.f, activity != null ? n(activity.getClass()) : null, f7Var.e);
        } else {
            f7Var2 = f7Var;
        }
        this.d = this.c;
        this.c = f7Var2;
        this.a.n.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        v4 v4Var = this.a.j;
        x4.k(v4Var);
        v4Var.o(new h7(this, f7Var2, f7Var3, jElapsedRealtime, z));
    }
}
