package com.google.android.gms.internal.auth;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class q3 extends r3 {
    @Override // com.google.android.gms.internal.auth.r3
    public final double a(Object obj, long j) {
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }

    @Override // com.google.android.gms.internal.auth.r3
    public final float b(Object obj, long j) {
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // com.google.android.gms.internal.auth.r3
    public final void c(Object obj, long j, boolean z) {
        if (s3.f) {
            s3.f(obj, j, z);
        } else {
            s3.g(obj, j, z);
        }
    }

    @Override // com.google.android.gms.internal.auth.r3
    public final void d(Object obj, long j, double d) {
        this.a.putLong(obj, j, Double.doubleToLongBits(d));
    }

    @Override // com.google.android.gms.internal.auth.r3
    public final void e(Object obj, long j, float f) {
        this.a.putInt(obj, j, Float.floatToIntBits(f));
    }

    @Override // com.google.android.gms.internal.auth.r3
    public final boolean f(long j, Object obj) {
        return s3.f ? s3.k(j, obj) : s3.l(j, obj);
    }
}
