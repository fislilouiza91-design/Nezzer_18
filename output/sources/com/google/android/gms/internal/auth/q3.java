package com.google.android.gms.internal.auth;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class q3 extends r3 {
    @Override // com.google.android.gms.internal.auth.r3
    public final double a(Object obj, long j12) {
        return Double.longBitsToDouble(this.f43707a.getLong(obj, j12));
    }

    @Override // com.google.android.gms.internal.auth.r3
    public final float b(Object obj, long j12) {
        return Float.intBitsToFloat(this.f43707a.getInt(obj, j12));
    }

    @Override // com.google.android.gms.internal.auth.r3
    public final void c(Object obj, long j12, boolean z12) {
        if (s3.f43713f) {
            s3.f(obj, j12, z12);
        } else {
            s3.g(obj, j12, z12);
        }
    }

    @Override // com.google.android.gms.internal.auth.r3
    public final void d(Object obj, long j12, double d12) {
        this.f43707a.putLong(obj, j12, Double.doubleToLongBits(d12));
    }

    @Override // com.google.android.gms.internal.auth.r3
    public final void e(Object obj, long j12, float f12) {
        this.f43707a.putInt(obj, j12, Float.floatToIntBits(f12));
    }

    @Override // com.google.android.gms.internal.auth.r3
    public final boolean f(long j12, Object obj) {
        return s3.f43713f ? s3.k(j12, obj) : s3.l(j12, obj);
    }
}
