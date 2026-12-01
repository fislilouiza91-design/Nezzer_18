package com.braintreepayments.api;

import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d1 implements f1 {
    public static float a(float f, float f2, float f3, float f4) {
        double d = BitmapDescriptorFactory.HUE_RED - f;
        double d2 = BitmapDescriptorFactory.HUE_RED - f2;
        float fHypot = (float) Math.hypot(d, d2);
        double d3 = f3 - f;
        float fHypot2 = (float) Math.hypot(d3, d2);
        double d4 = f4 - f2;
        float fHypot3 = (float) Math.hypot(d3, d4);
        float fHypot4 = (float) Math.hypot(d, d4);
        if (fHypot > fHypot2 && fHypot > fHypot3 && fHypot > fHypot4) {
            return fHypot;
        }
        if (fHypot2 <= fHypot3 || fHypot2 <= fHypot4) {
            return fHypot3 > fHypot4 ? fHypot3 : fHypot4;
        }
        return fHypot2;
    }

    @Override // com.braintreepayments.api.f1
    public void b(String str, Exception exc) {
    }
}
