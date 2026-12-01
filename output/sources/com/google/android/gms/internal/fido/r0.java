package com.google.android.gms.internal.fido;

import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class r0 extends s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f43813a;

    public r0(String str) {
        this.f43813a = str;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        s0 s0Var = (s0) obj;
        int iZza = s0Var.zza();
        int iD = s0.d((byte) 96);
        if (iD != iZza) {
            return iD - s0Var.zza();
        }
        String str = this.f43813a;
        int length = str.length();
        String str2 = ((r0) s0Var).f43813a;
        return length != str2.length() ? str.length() - str2.length() : str.compareTo(str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && r0.class == obj.getClass()) {
            return this.f43813a.equals(((r0) obj).f43813a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(s0.d((byte) 96)), this.f43813a});
    }

    public final String toString() {
        return aq0.a0.b(new StringBuilder("\""), this.f43813a, "\"");
    }

    @Override // com.google.android.gms.internal.fido.s0
    public final int zza() {
        return s0.d((byte) 96);
    }
}
