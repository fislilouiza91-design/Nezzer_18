package com.alibaba.felin.optional.gestrueimageview;

import android.graphics.PointF;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f12844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f12845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PointF f12846c = new PointF();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PointF f12847d = new PointF();

    public final float a() {
        PointF pointF = this.f12846c;
        PointF pointF2 = this.f12847d;
        float f12 = pointF.x - pointF2.x;
        float f13 = pointF.y - pointF2.y;
        float fSqrt = (float) Math.sqrt((f13 * f13) + (f12 * f12));
        this.f12845b = fSqrt;
        return fSqrt;
    }
}
