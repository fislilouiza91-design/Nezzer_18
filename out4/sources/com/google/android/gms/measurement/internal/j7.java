package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j7 implements Runnable {
    public final /* synthetic */ f7 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ l7 c;

    public j7(l7 l7Var, f7 f7Var, long j) {
        this.c = l7Var;
        this.a = f7Var;
        this.b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f7 f7Var = this.a;
        long j = this.b;
        l7 l7Var = this.c;
        l7Var.l(f7Var, false, j);
        l7Var.e = null;
        g8 g8VarS = l7Var.a.s();
        g8VarS.g();
        g8VarS.h();
        g8VarS.s(new com.aidc.netdetect.c(g8VarS, (Object) null, 1));
    }
}
