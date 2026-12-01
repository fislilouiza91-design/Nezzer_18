package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class q5 extends p5 {
    public boolean b;

    public q5(x4 x4Var) {
        super(x4Var);
        this.a.E++;
    }

    public abstract boolean h();

    public final void i() {
        if (!this.b) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void j() {
        if (this.b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (h()) {
            return;
        }
        this.a.e();
        this.b = true;
    }
}
