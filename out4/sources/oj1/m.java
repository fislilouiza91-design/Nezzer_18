package oj1;

import androidx.annotation.NonNull;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class m extends d {
    @Override // oj1.d
    public final void a(@NonNull com.google.android.material.shape.c cVar, float f, float f2) {
        cVar.f(BitmapDescriptorFactory.HUE_RED, f2 * f, 180.0f, 90.0f);
        float f3 = f2 * 2.0f * f;
        cVar.a(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, f3, f3, 180.0f, 90.0f);
    }
}
