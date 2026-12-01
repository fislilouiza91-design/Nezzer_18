package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import androidx.annotation.WorkerThread;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class z1 extends a3 {
    public final androidx.collection.a b;
    public final androidx.collection.a c;
    public long d;

    public z1(x4 x4Var) {
        super(x4Var);
        this.c = new androidx.collection.a();
        this.b = new androidx.collection.a();
    }

    public final void h(long j, String str) {
        x4 x4Var = this.a;
        if (str == null || str.length() == 0) {
            p3 p3Var = x4Var.i;
            x4.k(p3Var);
            p3Var.f.a("Ad unit id must be a non-empty string");
        } else {
            v4 v4Var = x4Var.j;
            x4.k(v4Var);
            v4Var.o(new a(this, str, j));
        }
    }

    public final void i(long j, String str) {
        x4 x4Var = this.a;
        if (str == null || str.length() == 0) {
            p3 p3Var = x4Var.i;
            x4.k(p3Var);
            p3Var.f.a("Ad unit id must be a non-empty string");
        } else {
            v4 v4Var = x4Var.j;
            x4.k(v4Var);
            v4Var.o(new x(this, str, j));
        }
    }

    @WorkerThread
    public final void j(long j) {
        l7 l7Var = this.a.o;
        x4.j(l7Var);
        f7 f7VarM = l7Var.m(false);
        androidx.collection.a aVar = this.b;
        for (String str : aVar.keySet()) {
            l(str, j - ((Long) aVar.get(str)).longValue(), f7VarM);
        }
        if (!aVar.isEmpty()) {
            k(j - this.d, f7VarM);
        }
        m(j);
    }

    @WorkerThread
    public final void k(long j, f7 f7Var) {
        x4 x4Var = this.a;
        if (f7Var == null) {
            p3 p3Var = x4Var.i;
            x4.k(p3Var);
            p3Var.n.a("Not logging ad exposure. No active activity");
        } else {
            if (j < 1000) {
                p3 p3Var2 = x4Var.i;
                x4.k(p3Var2);
                p3Var2.n.b(Long.valueOf(j), "Not logging ad exposure. Less than 1000 ms. exposure");
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putLong("_xt", j);
            s9.s(f7Var, bundle, true);
            z6 z6Var = x4Var.p;
            x4.j(z6Var);
            z6Var.n(bundle, "am", "_xa");
        }
    }

    @WorkerThread
    public final void l(String str, long j, f7 f7Var) {
        x4 x4Var = this.a;
        if (f7Var == null) {
            p3 p3Var = x4Var.i;
            x4.k(p3Var);
            p3Var.n.a("Not logging ad unit exposure. No active activity");
        } else {
            if (j < 1000) {
                p3 p3Var2 = x4Var.i;
                x4.k(p3Var2);
                p3Var2.n.b(Long.valueOf(j), "Not logging ad unit exposure. Less than 1000 ms. exposure");
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_ai", str);
            bundle.putLong("_xt", j);
            s9.s(f7Var, bundle, true);
            z6 z6Var = x4Var.p;
            x4.j(z6Var);
            z6Var.n(bundle, "am", "_xu");
        }
    }

    @WorkerThread
    public final void m(long j) {
        androidx.collection.a aVar = this.b;
        Iterator it = aVar.keySet().iterator();
        while (it.hasNext()) {
            aVar.put((String) it.next(), Long.valueOf(j));
        }
        if (aVar.isEmpty()) {
            return;
        }
        this.d = j;
    }
}
