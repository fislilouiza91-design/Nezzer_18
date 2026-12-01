package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class v3 extends a3 {
    public boolean b;

    public v3(x4 x4Var) {
        super(x4Var);
        this.a.E++;
    }

    public final void h() {
        if (!this.b) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void i() {
        if (this.b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (j()) {
            return;
        }
        this.a.e();
        this.b = true;
    }

    public abstract boolean j();
}
