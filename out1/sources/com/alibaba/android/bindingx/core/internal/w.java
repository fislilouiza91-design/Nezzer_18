package com.alibaba.android.bindingx.core.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f9156b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f9155a = 0.0d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f9157c = 1.0d;

    public w(double d10) {
        this.f9156b = d10;
    }

    public final void a(r rVar) {
        double d10 = this.f9155a;
        double d11 = this.f9156b;
        double d12 = this.f9157c;
        double d13 = rVar.f9130a;
        double d14 = rVar.f9131b;
        double d15 = rVar.f9132c;
        double d16 = rVar.f9133d;
        double d17 = ((d14 * d12) + (d16 * d10)) - (d15 * d11);
        double d18 = ((d15 * d10) + (d16 * d11)) - (d13 * d12);
        double d19 = ((d13 * d11) + (d16 * d12)) - (d14 * d10);
        double d20 = -d13;
        double d21 = ((d10 * d20) - (d11 * d14)) - (d12 * d15);
        double d22 = -d15;
        double d23 = (d18 * d22) + (d21 * d20) + (d17 * d16);
        double d24 = -d14;
        this.f9155a = d23 - (d19 * d24);
        this.f9156b = ((d19 * d20) + ((d21 * d24) + (d18 * d16))) - (d17 * d22);
        double d25 = d17 * d24;
        this.f9157c = (d25 + ((d21 * d22) + (d19 * d16))) - (d18 * d20);
    }
}
