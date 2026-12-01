package com.google.android.material.bottomappbar;

import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import oj1.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c extends f implements Cloneable {
    public float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public float f;

    @Override // oj1.f
    public final void b(float f, float f2, float f3, @NonNull com.google.android.material.shape.c cVar) {
        float f4;
        float f5;
        float f6 = this.c;
        if (f6 == BitmapDescriptorFactory.HUE_RED) {
            cVar.e(f, BitmapDescriptorFactory.HUE_RED);
            return;
        }
        float f7 = ((this.b * 2.0f) + f6) / 2.0f;
        float f8 = f3 * this.a;
        float f9 = f2 + this.e;
        float fA = androidx.appcompat.graphics.drawable.a.a(1.0f, f3, f7, this.d * f3);
        if (fA / f7 >= 1.0f) {
            cVar.e(f, BitmapDescriptorFactory.HUE_RED);
            return;
        }
        float f10 = this.f;
        float f11 = f10 * f3;
        boolean z = f10 == -1.0f || Math.abs((f10 * 2.0f) - f6) < 0.1f;
        if (z) {
            f4 = fA;
            f5 = BitmapDescriptorFactory.HUE_RED;
        } else {
            f5 = 1.75f;
            f4 = BitmapDescriptorFactory.HUE_RED;
        }
        float f12 = f7 + f8;
        float f13 = f4 + f8;
        float fSqrt = (float) Math.sqrt((f12 * f12) - (f13 * f13));
        float f14 = f9 - fSqrt;
        float f15 = f9 + fSqrt;
        float degrees = (float) Math.toDegrees(Math.atan(fSqrt / f13));
        float f16 = (90.0f - degrees) + f5;
        cVar.e(f14, BitmapDescriptorFactory.HUE_RED);
        float f17 = f14 - f8;
        float f18 = f14 + f8;
        float f19 = f8 * 2.0f;
        cVar.a(f17, BitmapDescriptorFactory.HUE_RED, f18, f19, 270.0f, degrees);
        if (z) {
            cVar.a(f9 - f7, (-f7) - f4, f9 + f7, f7 - f4, 180.0f - f16, (f16 * 2.0f) - 180.0f);
        } else {
            float f20 = this.b;
            float f21 = f11 * 2.0f;
            float f22 = f20 + f21;
            float f23 = f9 - f7;
            cVar.a(f23, -(f11 + f20), f22 + f23, f20 + f11, 180.0f - f16, ((f16 * 2.0f) - 180.0f) / 2.0f);
            float f24 = f9 + f7;
            float f25 = this.b;
            cVar.e(f24 - ((f25 / 2.0f) + f11), f25 + f11);
            float f26 = this.b;
            cVar.a(f24 - (f21 + f26), -(f11 + f26), f24, f26 + f11, 90.0f, f16 - 90.0f);
        }
        cVar.a(f15 - f8, BitmapDescriptorFactory.HUE_RED, f15 + f8, f19, 270.0f - degrees, degrees);
        cVar.e(f, BitmapDescriptorFactory.HUE_RED);
    }

    public final void c(@FloatRange(from = 0.0d) float f) {
        if (f < BitmapDescriptorFactory.HUE_RED) {
            throw new IllegalArgumentException("cradleVerticalOffset must be positive.");
        }
        this.d = f;
    }
}
