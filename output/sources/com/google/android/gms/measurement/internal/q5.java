package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class q5 extends p5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f44440b;

    public q5(x4 x4Var) {
        super(x4Var);
        this.f44415a.E++;
    }

    public abstract boolean h();

    public final void i() {
        if (!this.f44440b) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void j() {
        if (this.f44440b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (h()) {
            return;
        }
        this.f44415a.e();
        this.f44440b = true;
    }
}
