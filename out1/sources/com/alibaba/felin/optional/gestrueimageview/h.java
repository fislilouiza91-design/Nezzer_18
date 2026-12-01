package com.alibaba.felin.optional.gestrueimageview;

import android.graphics.PointF;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f10739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f10740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f10741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f10742d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f10743e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f10744f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f10745g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f10746h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f10747i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f10748j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f10749k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public f.b f10750l;

    @Override // com.alibaba.felin.optional.gestrueimageview.a
    public final boolean a(GestureImageView gestureImageView, long j10) {
        if (this.f10739a) {
            this.f10739a = false;
            this.f10743e = gestureImageView.getImageX();
            this.f10744f = gestureImageView.getImageY();
            float scale = gestureImageView.getScale();
            this.f10745g = scale;
            float f10 = (this.f10742d * scale) - scale;
            this.f10748j = f10;
            if (f10 > 0.0f) {
                PointF pointF = new PointF();
                PointF pointF2 = new PointF();
                PointF pointF3 = new PointF(this.f10740b, this.f10741c);
                pointF.x = pointF3.x;
                pointF.y = pointF3.y;
                PointF pointF4 = new PointF(this.f10743e, this.f10744f);
                float f11 = pointF4.x;
                pointF2.x = f11;
                float f12 = pointF4.y;
                pointF2.y = f12;
                float fAtan2 = (float) Math.atan2(f12 - pointF.y, f11 - pointF.x);
                float f13 = pointF.x - pointF2.x;
                float f14 = pointF.y - pointF2.y;
                float fSqrt = ((float) Math.sqrt((f14 * f14) + (f13 * f13))) * this.f10742d;
                pointF2.x = (float) ((Math.cos(fAtan2) * ((double) fSqrt)) + ((double) pointF.x));
                pointF2.y = (float) ((Math.sin(fAtan2) * ((double) fSqrt)) + ((double) pointF.y));
                this.f10746h = pointF2.x - this.f10743e;
                this.f10747i = pointF2.y - this.f10744f;
            } else {
                this.f10746h = gestureImageView.getCenterX() - this.f10743e;
                this.f10747i = gestureImageView.getCenterY() - this.f10744f;
            }
        }
        long j11 = this.f10749k + j10;
        this.f10749k = j11;
        float f15 = j11 / 200;
        if (f15 < 1.0f) {
            if (f15 > 0.0f) {
                float f16 = (this.f10748j * f15) + this.f10745g;
                float f17 = (this.f10746h * f15) + this.f10743e;
                float f18 = (f15 * this.f10747i) + this.f10744f;
                f.b bVar = this.f10750l;
                if (bVar != null) {
                    f fVar = f.this;
                    if (f16 <= fVar.f10723s && f16 >= fVar.f10724t) {
                        fVar.e(f16, f17, f18);
                    }
                }
            }
            return true;
        }
        float f19 = this.f10748j + this.f10745g;
        float f20 = this.f10746h + this.f10743e;
        float f21 = this.f10747i + this.f10744f;
        f.b bVar2 = this.f10750l;
        if (bVar2 != null) {
            f fVar2 = f.this;
            if (f19 <= fVar2.f10723s && f19 >= fVar2.f10724t) {
                fVar2.e(f19, f20, f21);
            }
            f fVar3 = f.this;
            fVar3.f10714j = false;
            fVar3.f();
            fVar3.c();
            fVar3.f10715k = ((double) fVar3.K.f10742d) > 1.0d;
        }
        return false;
    }
}
