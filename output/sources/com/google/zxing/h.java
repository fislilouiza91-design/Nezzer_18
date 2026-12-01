package com.google.zxing;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f46639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f46640b;

    public h(float f12, float f13) {
        this.f46639a = f12;
        this.f46640b = f13;
    }

    public static float a(h hVar, h hVar2) {
        float f12 = hVar.f46639a - hVar2.f46639a;
        float f13 = hVar.f46640b - hVar2.f46640b;
        return (float) Math.sqrt((f13 * f13) + (f12 * f12));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (this.f46639a == hVar.f46639a && this.f46640b == hVar.f46640b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f46640b) + (Float.floatToIntBits(this.f46639a) * 31);
    }

    public final String toString() {
        return "(" + this.f46639a + ',' + this.f46640b + ')';
    }
}
