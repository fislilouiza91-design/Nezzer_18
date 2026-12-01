package com.alibaba.felin.optional.gestrueimageview;

import android.graphics.PointF;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f10735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f10736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PointF f10737c = new PointF();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PointF f10738d = new PointF();

    public final float a() {
        PointF pointF = this.f10737c;
        PointF pointF2 = this.f10738d;
        float f10 = pointF.x - pointF2.x;
        float f11 = pointF.y - pointF2.y;
        float fSqrt = (float) Math.sqrt((f11 * f11) + (f10 * f10));
        this.f10736b = fSqrt;
        return fSqrt;
    }
}
