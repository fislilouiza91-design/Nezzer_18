package oj1;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f64369a;

    public g(float f12) {
        this.f64369a = f12 - 0.001f;
    }

    @Override // oj1.f
    public final void b(float f12, float f13, float f14, @NonNull com.google.android.material.shape.c cVar) {
        double d12 = this.f64369a;
        float fSqrt = (float) ((Math.sqrt(2.0d) * d12) / 2.0d);
        float f15 = (float) (-((Math.sqrt(2.0d) * d12) - d12));
        float f16 = (5.0f * fSqrt) / 12.0f;
        float f17 = fSqrt / 4.0f;
        cVar.f(f13 - fSqrt, 0.0f, 270.0f, 0.0f);
        cVar.d(f13 - f16, 0.0f, f13 - f17, f15, f13, f15);
        cVar.d(f17 + f13, f15, f16 + f13, 0.0f, f13 + fSqrt, 0.0f);
    }
}
