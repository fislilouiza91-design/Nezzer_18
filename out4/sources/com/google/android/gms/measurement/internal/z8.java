package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class z8 extends m {
    public final /* synthetic */ a9 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z8(a9 a9Var, r5 r5Var) {
        super(r5Var);
        this.e = a9Var;
    }

    @Override // com.google.android.gms.measurement.internal.m
    public final void b() {
        a9 a9Var = this.e;
        a9Var.k();
        p3 p3Var = a9Var.a.i;
        x4.k(p3Var);
        p3Var.n.a("Starting upload from DelayedRunnable");
        a9Var.b.u();
    }
}
