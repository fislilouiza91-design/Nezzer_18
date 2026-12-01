package com.alibaba.felin.optional.gestrueimageview;

import android.graphics.PointF;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f10700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f10701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f.a f10702c;

    @Override // com.alibaba.felin.optional.gestrueimageview.a
    public final boolean a(GestureImageView gestureImageView, long j10) {
        float f10 = j10 / 1000.0f;
        float f11 = this.f10700a;
        float f12 = f11 * f10;
        float f13 = this.f10701b;
        float f14 = f10 * f13;
        float f15 = f11 * 0.85f;
        this.f10700a = f15;
        this.f10701b = f13 * 0.85f;
        boolean z10 = Math.abs(f15) > 10.0f && Math.abs(this.f10701b) > 10.0f;
        f.a aVar = this.f10702c;
        if (aVar != null) {
            f fVar = f.this;
            PointF pointF = fVar.f10707c;
            fVar.d(pointF.x + f12, pointF.y + f14);
            if (!z10) {
                this.f10702c.getClass();
            }
        }
        return z10;
    }
}
