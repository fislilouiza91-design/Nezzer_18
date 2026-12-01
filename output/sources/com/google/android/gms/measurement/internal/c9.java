package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class c9 extends b9 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f43967c;

    public c9(m9 m9Var) {
        super(m9Var);
        this.f43945b.f44327q++;
    }

    public final void h() {
        if (!this.f43967c) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void i() {
        if (this.f43967c) {
            throw new IllegalStateException("Can't initialize twice");
        }
        j();
        this.f43945b.f44328r++;
        this.f43967c = true;
    }

    public abstract void j();
}
