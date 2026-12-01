package com.google.android.gms.measurement.internal;

import android.app.ActivityManager;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.google.android.gms.internal.measurement.zzos;
import com.google.android.gms.internal.measurement.zzqu;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class w8 {
    public final /* synthetic */ x8 a;

    public w8(x8 x8Var) {
        this.a = x8Var;
    }

    @WorkerThread
    public final void a() {
        x8 x8Var = this.a;
        x8Var.g();
        x4 x4Var = x8Var.a;
        d4 d4Var = x4Var.h;
        x4.i(d4Var);
        x4Var.n.getClass();
        if (d4Var.n(System.currentTimeMillis())) {
            d4 d4Var2 = x4Var.h;
            x4.i(d4Var2);
            d4Var2.k.a(true);
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (runningAppProcessInfo.importance == 100) {
                p3 p3Var = x4Var.i;
                x4.k(p3Var);
                p3Var.n.a("Detected application was in foreground");
                x4Var.n.getClass();
                c(System.currentTimeMillis(), false);
            }
        }
    }

    @WorkerThread
    public final void b(long j, boolean z) {
        x8 x8Var = this.a;
        x8Var.g();
        x8Var.k();
        x4 x4Var = x8Var.a;
        d4 d4Var = x4Var.h;
        x4.i(d4Var);
        if (d4Var.n(j)) {
            d4 d4Var2 = x4Var.h;
            x4.i(d4Var2);
            d4Var2.k.a(true);
            zzqu.zzc();
            if (x4Var.g.o(null, g3.k0)) {
                x4Var.o().m();
            }
        }
        d4 d4Var3 = x4Var.h;
        x4.i(d4Var3);
        d4Var3.n.b(j);
        d4 d4Var4 = x4Var.h;
        x4.i(d4Var4);
        if (d4Var4.k.b()) {
            c(j, z);
        }
    }

    @VisibleForTesting
    @WorkerThread
    public final void c(long j, boolean z) {
        x8 x8Var = this.a;
        x8Var.g();
        x4 x4Var = x8Var.a;
        if (x4Var.g()) {
            d4 d4Var = x4Var.h;
            x4.i(d4Var);
            d4Var.n.b(j);
            x4Var.n.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            p3 p3Var = x4Var.i;
            x4.k(p3Var);
            p3Var.n.b(Long.valueOf(jElapsedRealtime), "Session started, time");
            long j2 = j / 1000;
            Long lValueOf = Long.valueOf(j2);
            z6 z6Var = x4Var.p;
            x4.j(z6Var);
            z6Var.w("auto", j, lValueOf, "_sid");
            d4 d4Var2 = x4Var.h;
            x4.i(d4Var2);
            d4Var2.o.b(j2);
            d4 d4Var3 = x4Var.h;
            x4.i(d4Var3);
            d4Var3.k.a(false);
            Bundle bundle = new Bundle();
            bundle.putLong("_sid", j2);
            if (x4Var.g.o(null, g3.b0) && z) {
                bundle.putLong("_aib", 1L);
            }
            z6 z6Var2 = x4Var.p;
            x4.j(z6Var2);
            z6Var2.o("auto", "_s", bundle, j);
            zzos.zzc();
            if (x4Var.g.o(null, g3.e0)) {
                d4 d4Var4 = x4Var.h;
                x4.i(d4Var4);
                String strA = d4Var4.t.a();
                if (TextUtils.isEmpty(strA)) {
                    return;
                }
                Bundle bundleA = androidx.recyclerview.widget.c.a("_ffr", strA);
                z6 z6Var3 = x4Var.p;
                x4.j(z6Var3);
                z6Var3.o("auto", "_ssr", bundleA, j);
            }
        }
    }
}
