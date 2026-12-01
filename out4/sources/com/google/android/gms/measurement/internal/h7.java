package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h7 implements Runnable {
    public final /* synthetic */ f7 a;
    public final /* synthetic */ f7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ l7 e;

    public h7(l7 l7Var, f7 f7Var, f7 f7Var2, long j, boolean z) {
        this.e = l7Var;
        this.a = f7Var;
        this.b = f7Var2;
        this.c = j;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.e.k(this.a, this.b, this.c, this.d, null);
    }
}
