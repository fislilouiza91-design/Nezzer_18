package oj1;

import androidx.annotation.NonNull;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g extends f {
    public final float a;

    public g(float f) {
        this.a = f - 0.001f;
    }

    @Override // oj1.f
    public final void b(float f, float f2, float f3, @NonNull com.google.android.material.shape.c cVar) {
        double d = this.a;
        float fSqrt = (float) ((Math.sqrt(2.0d) * d) / 2.0d);
        float f4 = (float) (-((Math.sqrt(2.0d) * d) - d));
        float f5 = (5.0f * fSqrt) / 12.0f;
        float f6 = fSqrt / 4.0f;
        cVar.f(f2 - fSqrt, BitmapDescriptorFactory.HUE_RED, 270.0f, BitmapDescriptorFactory.HUE_RED);
        cVar.d(f2 - f5, BitmapDescriptorFactory.HUE_RED, f2 - f6, f4, f2, f4);
        cVar.d(f6 + f2, f4, f5 + f2, BitmapDescriptorFactory.HUE_RED, f2 + fSqrt, BitmapDescriptorFactory.HUE_RED);
    }
}
