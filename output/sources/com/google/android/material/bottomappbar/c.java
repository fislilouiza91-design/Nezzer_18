package com.google.android.material.bottomappbar;

import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import oj1.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c extends f implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f44933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f44934b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f44935c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f44936d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f44937e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f44938f;

    @Override // oj1.f
    public final void b(float f12, float f13, float f14, @NonNull com.google.android.material.shape.c cVar) {
        float f15;
        float f16;
        float f17 = this.f44935c;
        if (f17 == 0.0f) {
            cVar.e(f12, 0.0f);
            return;
        }
        float f18 = ((this.f44934b * 2.0f) + f17) / 2.0f;
        float f19 = f14 * this.f44933a;
        float f22 = f13 + this.f44937e;
        float fA = androidx.appcompat.graphics.drawable.a.a(1.0f, f14, f18, this.f44936d * f14);
        if (fA / f18 >= 1.0f) {
            cVar.e(f12, 0.0f);
            return;
        }
        float f23 = this.f44938f;
        float f24 = f23 * f14;
        boolean z12 = f23 == -1.0f || Math.abs((f23 * 2.0f) - f17) < 0.1f;
        if (z12) {
            f15 = fA;
            f16 = 0.0f;
        } else {
            f16 = 1.75f;
            f15 = 0.0f;
        }
        float f25 = f18 + f19;
        float f26 = f15 + f19;
        float fSqrt = (float) Math.sqrt((f25 * f25) - (f26 * f26));
        float f27 = f22 - fSqrt;
        float f28 = f22 + fSqrt;
        float degrees = (float) Math.toDegrees(Math.atan(fSqrt / f26));
        float f29 = (90.0f - degrees) + f16;
        cVar.e(f27, 0.0f);
        float f32 = f27 - f19;
        float f33 = f27 + f19;
        float f34 = f19 * 2.0f;
        cVar.a(f32, 0.0f, f33, f34, 270.0f, degrees);
        if (z12) {
            cVar.a(f22 - f18, (-f18) - f15, f22 + f18, f18 - f15, 180.0f - f29, (f29 * 2.0f) - 180.0f);
        } else {
            float f35 = this.f44934b;
            float f36 = f24 * 2.0f;
            float f37 = f35 + f36;
            float f38 = f22 - f18;
            cVar.a(f38, -(f24 + f35), f37 + f38, f35 + f24, 180.0f - f29, ((f29 * 2.0f) - 180.0f) / 2.0f);
            float f39 = f22 + f18;
            float f40 = this.f44934b;
            cVar.e(f39 - ((f40 / 2.0f) + f24), f40 + f24);
            float f42 = this.f44934b;
            cVar.a(f39 - (f36 + f42), -(f24 + f42), f39, f42 + f24, 90.0f, f29 - 90.0f);
        }
        cVar.a(f28 - f19, 0.0f, f28 + f19, f34, 270.0f - degrees, degrees);
        cVar.e(f12, 0.0f);
    }

    public final void c(@FloatRange(from = 0.0d) float f12) {
        if (f12 < 0.0f) {
            throw new IllegalArgumentException("cradleVerticalOffset must be positive.");
        }
        this.f44936d = f12;
    }
}
