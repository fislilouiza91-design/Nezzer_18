package oj1;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f64372a;

    public i(float f12) {
        this.f64372a = f12 - 0.001f;
    }

    @Override // oj1.f
    public final boolean a() {
        return true;
    }

    @Override // oj1.f
    public final void b(float f12, float f13, float f14, @NonNull com.google.android.material.shape.c cVar) {
        double d12 = this.f64372a;
        float fSqrt = (float) ((Math.sqrt(2.0d) * d12) / 2.0d);
        float fSqrt2 = (float) Math.sqrt(Math.pow(d12, 2.0d) - Math.pow(fSqrt, 2.0d));
        cVar.f(f13 - fSqrt, ((float) (-((Math.sqrt(2.0d) * d12) - d12))) + fSqrt2, 270.0f, 0.0f);
        cVar.e(f13, (float) (-((Math.sqrt(2.0d) * d12) - d12)));
        cVar.e(f13 + fSqrt, ((float) (-((Math.sqrt(2.0d) * d12) - d12))) + fSqrt2);
    }
}
