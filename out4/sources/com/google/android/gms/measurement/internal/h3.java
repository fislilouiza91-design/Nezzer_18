package com.google.android.gms.measurement.internal;

import androidx.annotation.WorkerThread;
import java.math.BigInteger;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h3 extends v3 {
    public String c;
    public String d;
    public int e;
    public String f;
    public long g;
    public final long h;
    public List i;
    public String j;
    public int k;
    public String l;
    public String m;
    public String n;
    public long o;
    public String p;

    public h3(x4 x4Var, long j) {
        super(x4Var);
        this.o = 0L;
        this.p = null;
        this.h = j;
    }

    @Override // com.google.android.gms.measurement.internal.v3
    public final boolean j() {
        return true;
    }

    @WorkerThread
    public final String k() {
        h();
        com.google.android.gms.common.internal.g.i(this.c);
        return this.c;
    }

    @WorkerThread
    public final String l() {
        g();
        h();
        com.google.android.gms.common.internal.g.i(this.l);
        return this.l;
    }

    @WorkerThread
    public final void m() {
        String str;
        g();
        x4 x4Var = this.a;
        d4 d4Var = x4Var.h;
        x4.i(d4Var);
        boolean zF = d4Var.l().f(zzha.ANALYTICS_STORAGE);
        p3 p3Var = x4Var.i;
        if (zF) {
            byte[] bArr = new byte[16];
            s9 s9Var = x4Var.l;
            x4.i(s9Var);
            s9Var.o().nextBytes(bArr);
            str = String.format(Locale.US, "%032x", new BigInteger(1, bArr));
        } else {
            x4.k(p3Var);
            p3Var.m.a("Analytics Storage consent is not granted");
            str = null;
        }
        x4.k(p3Var);
        p3Var.m.a("Resetting session stitching token to ".concat(str == null ? "null" : "not null"));
        this.n = str;
        x4Var.n.getClass();
        this.o = System.currentTimeMillis();
    }
}
