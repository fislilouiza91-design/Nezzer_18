package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.SystemClock;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.google.android.gms.internal.measurement.zzph;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class v8 {

    @VisibleForTesting
    public long a;

    @VisibleForTesting
    public long b;
    public final u8 c;
    public final /* synthetic */ x8 d;

    public v8(x8 x8Var) {
        this.d = x8Var;
        this.c = new u8(this, x8Var.a);
        x8Var.a.n.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.a = jElapsedRealtime;
        this.b = jElapsedRealtime;
    }

    @WorkerThread
    public final boolean a(long j, boolean z, boolean z2) {
        x8 x8Var = this.d;
        x8Var.g();
        x8Var.h();
        zzph.zzc();
        x4 x4Var = x8Var.a;
        if (!x4Var.g.o(null, g3.f0)) {
            d4 d4Var = x4Var.h;
            x4.i(d4Var);
            x4Var.n.getClass();
            d4Var.n.b(System.currentTimeMillis());
        } else if (x4Var.g()) {
            d4 d4Var2 = x4Var.h;
            x4.i(d4Var2);
            x4Var.n.getClass();
            d4Var2.n.b(System.currentTimeMillis());
        }
        long j2 = j - this.a;
        if (!z && j2 < 1000) {
            p3 p3Var = x4Var.i;
            x4.k(p3Var);
            p3Var.n.b(Long.valueOf(j2), "Screen exposed for less than 1000 ms. Event not sent. time");
            return false;
        }
        if (!z2) {
            j2 = j - this.b;
            this.b = j;
        }
        p3 p3Var2 = x4Var.i;
        x4.k(p3Var2);
        p3Var2.n.b(Long.valueOf(j2), "Recording user engagement, ms");
        Bundle bundle = new Bundle();
        bundle.putLong("_et", j2);
        boolean z3 = !x4Var.g.p();
        l7 l7Var = x4Var.o;
        x4.j(l7Var);
        s9.s(l7Var.m(z3), bundle, true);
        if (!z2) {
            z6 z6Var = x4Var.p;
            x4.j(z6Var);
            z6Var.n(bundle, "auto", "_e");
        }
        this.a = j;
        u8 u8Var = this.c;
        u8Var.a();
        u8Var.c(3600000L);
        return true;
    }
}
