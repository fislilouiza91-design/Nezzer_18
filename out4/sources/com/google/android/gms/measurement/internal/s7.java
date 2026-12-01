package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class s7 extends m {
    public final /* synthetic */ g8 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s7(g8 g8Var, x4 x4Var) {
        super(x4Var);
        this.e = g8Var;
    }

    @Override // com.google.android.gms.measurement.internal.m
    public final void b() {
        g8 g8Var = this.e;
        g8Var.g();
        if (g8Var.m()) {
            p3 p3Var = g8Var.a.i;
            x4.k(p3Var);
            p3Var.n.a("Inactivity, disconnecting from the service");
            g8Var.v();
        }
    }
}
