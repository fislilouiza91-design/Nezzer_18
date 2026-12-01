package com.google.android.gms.internal.fido;

import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class o0 extends s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f43808a;

    public o0(long j12) {
        this.f43808a = j12;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        s0 s0Var = (s0) obj;
        if (zza() != s0Var.zza()) {
            return zza() - s0Var.zza();
        }
        long jAbs = Math.abs(this.f43808a);
        long jAbs2 = Math.abs(((o0) s0Var).f43808a);
        if (jAbs < jAbs2) {
            return -1;
        }
        return jAbs > jAbs2 ? 1 : 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && o0.class == obj.getClass() && this.f43808a == ((o0) obj).f43808a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(zza()), Long.valueOf(this.f43808a)});
    }

    public final String toString() {
        return Long.toString(this.f43808a);
    }

    @Override // com.google.android.gms.internal.fido.s0
    public final int zza() {
        return s0.d(this.f43808a >= 0 ? (byte) 0 : (byte) 32);
    }
}
