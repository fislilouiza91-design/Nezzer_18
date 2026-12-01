package com.alibaba.felin.optional.gestrueimageview;

import android.graphics.PointF;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f12809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f12810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f.a f12811c;

    @Override // com.alibaba.felin.optional.gestrueimageview.a
    public final boolean a(GestureImageView gestureImageView, long j12) {
        float f12 = j12 / 1000.0f;
        float f13 = this.f12809a;
        float f14 = f13 * f12;
        float f15 = this.f12810b;
        float f16 = f12 * f15;
        float f17 = f13 * 0.85f;
        this.f12809a = f17;
        this.f12810b = f15 * 0.85f;
        boolean z12 = Math.abs(f17) > 10.0f && Math.abs(this.f12810b) > 10.0f;
        f.a aVar = this.f12811c;
        if (aVar != null) {
            f fVar = f.this;
            PointF pointF = fVar.f12816c;
            fVar.d(pointF.x + f14, pointF.y + f16);
            if (!z12) {
                this.f12811c.getClass();
            }
        }
        return z12;
    }
}
