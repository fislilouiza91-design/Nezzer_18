package oj1;

import androidx.annotation.NonNull;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i extends f {
    public final float a;

    public i(float f) {
        this.a = f - 0.001f;
    }

    @Override // oj1.f
    public final boolean a() {
        return true;
    }

    @Override // oj1.f
    public final void b(float f, float f2, float f3, @NonNull com.google.android.material.shape.c cVar) {
        double d = this.a;
        float fSqrt = (float) ((Math.sqrt(2.0d) * d) / 2.0d);
        float fSqrt2 = (float) Math.sqrt(Math.pow(d, 2.0d) - Math.pow(fSqrt, 2.0d));
        cVar.f(f2 - fSqrt, ((float) (-((Math.sqrt(2.0d) * d) - d))) + fSqrt2, 270.0f, BitmapDescriptorFactory.HUE_RED);
        cVar.e(f2, (float) (-((Math.sqrt(2.0d) * d) - d)));
        cVar.e(f2 + fSqrt, ((float) (-((Math.sqrt(2.0d) * d) - d))) + fSqrt2);
    }
}
