package oj1;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e extends d {
    @Override // oj1.d
    public final void a(@NonNull com.google.android.material.shape.c cVar, float f12, float f13) {
        cVar.f(0.0f, f13 * f12, 180.0f, 90.0f);
        double d12 = f13;
        double d13 = f12;
        cVar.e((float) (Math.sin(Math.toRadians(90.0f)) * d12 * d13), (float) (Math.sin(Math.toRadians(0.0f)) * d12 * d13));
    }
}
