package com.alibaba.android.bindingx.core.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f11237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f11238b = 0.0d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f11239c = 0.0d;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f11240d;

    public r(double d12, double d13) {
        this.f11237a = d12;
        this.f11240d = d13;
    }

    public final void a(r rVar) {
        double d12 = this.f11237a;
        double d13 = this.f11238b;
        double d14 = this.f11239c;
        double d15 = this.f11240d;
        double d16 = rVar.f11237a;
        double d17 = rVar.f11238b;
        double d18 = rVar.f11239c;
        double d19 = rVar.f11240d;
        this.f11237a = ((d13 * d18) + ((d15 * d16) + (d12 * d19))) - (d14 * d17);
        this.f11238b = ((d14 * d16) + ((d15 * d17) + (d13 * d19))) - (d12 * d18);
        double d22 = d12 * d17;
        this.f11239c = (d22 + ((d15 * d18) + (d14 * d19))) - (d13 * d16);
        this.f11240d = (((d15 * d19) - (d12 * d16)) - (d13 * d17)) - (d14 * d18);
    }

    public final String toString() {
        return "Quaternion{x=" + this.f11237a + ", y=" + this.f11238b + ", z=" + this.f11239c + ", w=" + this.f11240d + '}';
    }
}
