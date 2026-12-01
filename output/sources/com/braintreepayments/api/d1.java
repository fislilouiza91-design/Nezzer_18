package com.braintreepayments.api;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d1 implements f1 {
    public static float a(float f12, float f13, float f14, float f15) {
        double d12 = 0.0f - f12;
        double d13 = 0.0f - f13;
        float fHypot = (float) Math.hypot(d12, d13);
        double d14 = f14 - f12;
        float fHypot2 = (float) Math.hypot(d14, d13);
        double d15 = f15 - f13;
        float fHypot3 = (float) Math.hypot(d14, d15);
        float fHypot4 = (float) Math.hypot(d12, d15);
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
