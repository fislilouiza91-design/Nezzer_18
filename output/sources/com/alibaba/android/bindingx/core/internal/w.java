package com.alibaba.android.bindingx.core.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f11263b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f11262a = 0.0d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f11264c = 1.0d;

    public w(double d12) {
        this.f11263b = d12;
    }

    public final void a(r rVar) {
        double d12 = this.f11262a;
        double d13 = this.f11263b;
        double d14 = this.f11264c;
        double d15 = rVar.f11237a;
        double d16 = rVar.f11238b;
        double d17 = rVar.f11239c;
        double d18 = rVar.f11240d;
        double d19 = ((d16 * d14) + (d18 * d12)) - (d17 * d13);
        double d22 = ((d17 * d12) + (d18 * d13)) - (d15 * d14);
        double d23 = ((d15 * d13) + (d18 * d14)) - (d16 * d12);
        double d24 = -d15;
        double d25 = ((d12 * d24) - (d13 * d16)) - (d14 * d17);
        double d26 = -d17;
        double d27 = (d22 * d26) + (d25 * d24) + (d19 * d18);
        double d28 = -d16;
        this.f11262a = d27 - (d23 * d28);
        this.f11263b = ((d23 * d24) + ((d25 * d28) + (d22 * d18))) - (d19 * d26);
        double d29 = d19 * d28;
        this.f11264c = (d29 + ((d25 * d26) + (d23 * d18))) - (d22 * d24);
    }
}
