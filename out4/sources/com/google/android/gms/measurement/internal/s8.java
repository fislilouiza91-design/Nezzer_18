package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class s8 implements Runnable {
    public final long a;
    public final long b;
    public final /* synthetic */ t8 c;

    public s8(t8 t8Var, long j, long j2) {
        this.c = t8Var;
        this.a = j;
        this.b = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v4 v4Var = this.c.b.a.j;
        x4.k(v4Var);
        v4Var.o(new r8(this, 0));
    }
}
