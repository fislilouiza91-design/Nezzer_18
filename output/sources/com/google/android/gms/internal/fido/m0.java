package com.google.android.gms.internal.fido;

import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class m0 extends s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f43803a;

    public m0(boolean z12) {
        this.f43803a = z12;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        s0 s0Var = (s0) obj;
        int iZza = s0Var.zza();
        int iD = s0.d((byte) -32);
        if (iD != iZza) {
            return iD - s0Var.zza();
        }
        return (true != this.f43803a ? 20 : 21) - (true != ((m0) s0Var).f43803a ? 20 : 21);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && m0.class == obj.getClass() && this.f43803a == ((m0) obj).f43803a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(s0.d((byte) -32)), Boolean.valueOf(this.f43803a)});
    }

    public final String toString() {
        return Boolean.toString(this.f43803a);
    }

    @Override // com.google.android.gms.internal.fido.s0
    public final int zza() {
        return s0.d((byte) -32);
    }
}
