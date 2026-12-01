package com.google.android.gms.internal.fido;

import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class o0 extends s0 {
    public final long a;

    public o0(long j) {
        this.a = j;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        s0 s0Var = (s0) obj;
        if (zza() != s0Var.zza()) {
            return zza() - s0Var.zza();
        }
        long jAbs = Math.abs(this.a);
        long jAbs2 = Math.abs(((o0) s0Var).a);
        if (jAbs < jAbs2) {
            return -1;
        }
        return jAbs > jAbs2 ? 1 : 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && o0.class == obj.getClass() && this.a == ((o0) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(zza()), Long.valueOf(this.a)});
    }

    public final String toString() {
        return Long.toString(this.a);
    }

    @Override // com.google.android.gms.internal.fido.s0
    public final int zza() {
        return s0.d(this.a >= 0 ? (byte) 0 : (byte) 32);
    }
}
