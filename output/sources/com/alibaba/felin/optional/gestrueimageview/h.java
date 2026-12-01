package com.alibaba.felin.optional.gestrueimageview;

import android.graphics.PointF;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f12848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f12849b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f12850c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f12851d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f12852e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f12853f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f12854g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f12855h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f12856i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f12857j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f12858k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public f.b f12859l;

    @Override // com.alibaba.felin.optional.gestrueimageview.a
    public final boolean a(GestureImageView gestureImageView, long j12) {
        if (this.f12848a) {
            this.f12848a = false;
            this.f12852e = gestureImageView.getImageX();
            this.f12853f = gestureImageView.getImageY();
            float scale = gestureImageView.getScale();
            this.f12854g = scale;
            float f12 = (this.f12851d * scale) - scale;
            this.f12857j = f12;
            if (f12 > 0.0f) {
                PointF pointF = new PointF();
                PointF pointF2 = new PointF();
                PointF pointF3 = new PointF(this.f12849b, this.f12850c);
                pointF.x = pointF3.x;
                pointF.y = pointF3.y;
                PointF pointF4 = new PointF(this.f12852e, this.f12853f);
                float f13 = pointF4.x;
                pointF2.x = f13;
                float f14 = pointF4.y;
                pointF2.y = f14;
                float fAtan2 = (float) Math.atan2(f14 - pointF.y, f13 - pointF.x);
                float f15 = pointF.x - pointF2.x;
                float f16 = pointF.y - pointF2.y;
                float fSqrt = ((float) Math.sqrt((f16 * f16) + (f15 * f15))) * this.f12851d;
                pointF2.x = (float) ((Math.cos(fAtan2) * ((double) fSqrt)) + ((double) pointF.x));
                pointF2.y = (float) ((Math.sin(fAtan2) * ((double) fSqrt)) + ((double) pointF.y));
                this.f12855h = pointF2.x - this.f12852e;
                this.f12856i = pointF2.y - this.f12853f;
            } else {
                this.f12855h = gestureImageView.getCenterX() - this.f12852e;
                this.f12856i = gestureImageView.getCenterY() - this.f12853f;
            }
        }
        long j13 = this.f12858k + j12;
        this.f12858k = j13;
        float f17 = j13 / 200;
        if (f17 < 1.0f) {
            if (f17 > 0.0f) {
                float f18 = (this.f12857j * f17) + this.f12854g;
                float f19 = (this.f12855h * f17) + this.f12852e;
                float f22 = (f17 * this.f12856i) + this.f12853f;
                f.b bVar = this.f12859l;
                if (bVar != null) {
                    f fVar = f.this;
                    if (f18 <= fVar.f12832s && f18 >= fVar.f12833t) {
                        fVar.e(f18, f19, f22);
                    }
                }
            }
            return true;
        }
        float f23 = this.f12857j + this.f12854g;
        float f24 = this.f12855h + this.f12852e;
        float f25 = this.f12856i + this.f12853f;
        f.b bVar2 = this.f12859l;
        if (bVar2 != null) {
            f fVar2 = f.this;
            if (f23 <= fVar2.f12832s && f23 >= fVar2.f12833t) {
                fVar2.e(f23, f24, f25);
            }
            f fVar3 = f.this;
            fVar3.f12823j = false;
            fVar3.f();
            fVar3.c();
            fVar3.f12824k = ((double) fVar3.K.f12851d) > 1.0d;
        }
        return false;
    }
}
