package com.alibaba.android.bindingx.core.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f9130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f9131b = 0.0d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f9132c = 0.0d;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f9133d;

    public r(double d10, double d11) {
        this.f9130a = d10;
        this.f9133d = d11;
    }

    public final void a(r rVar) {
        double d10 = this.f9130a;
        double d11 = this.f9131b;
        double d12 = this.f9132c;
        double d13 = this.f9133d;
        double d14 = rVar.f9130a;
        double d15 = rVar.f9131b;
        double d16 = rVar.f9132c;
        double d17 = rVar.f9133d;
        this.f9130a = ((d11 * d16) + ((d13 * d14) + (d10 * d17))) - (d12 * d15);
        this.f9131b = ((d12 * d14) + ((d13 * d15) + (d11 * d17))) - (d10 * d16);
        double d18 = d10 * d15;
        this.f9132c = (d18 + ((d13 * d16) + (d12 * d17))) - (d11 * d14);
        this.f9133d = (((d13 * d17) - (d10 * d14)) - (d11 * d15)) - (d12 * d16);
    }

    public final String toString() {
        return "Quaternion{x=" + this.f9130a + ", y=" + this.f9131b + ", z=" + this.f9132c + ", w=" + this.f9133d + '}';
    }
}
