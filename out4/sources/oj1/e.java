package oj1;

import androidx.annotation.NonNull;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e extends d {
    @Override // oj1.d
    public final void a(@NonNull com.google.android.material.shape.c cVar, float f, float f2) {
        cVar.f(BitmapDescriptorFactory.HUE_RED, f2 * f, 180.0f, 90.0f);
        double d = f2;
        double d2 = f;
        cVar.e((float) (Math.sin(Math.toRadians(90.0f)) * d * d2), (float) (Math.sin(Math.toRadians(BitmapDescriptorFactory.HUE_RED)) * d * d2));
    }
}
