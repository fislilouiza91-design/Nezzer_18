package com.google.android.gms.internal.auth;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class v2 implements j2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y3 f43741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f43742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f43743c;

    public v2(y3 y3Var, Object[] objArr) {
        this.f43741a = y3Var;
        this.f43742b = objArr;
        char cCharAt = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(0);
        if (cCharAt < 55296) {
            this.f43743c = cCharAt;
            return;
        }
        int i12 = cCharAt & 8191;
        int i13 = 13;
        int i14 = 1;
        while (true) {
            int i15 = i14 + 1;
            char cCharAt2 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i14);
            if (cCharAt2 < 55296) {
                this.f43743c = i12 | (cCharAt2 << i13);
                return;
            } else {
                i12 |= (cCharAt2 & 8191) << i13;
                i13 += 13;
                i14 = i15;
            }
        }
    }

    @Override // com.google.android.gms.internal.auth.j2
    public final l2 zza() {
        return this.f43741a;
    }

    @Override // com.google.android.gms.internal.auth.j2
    public final boolean zzb() {
        return (this.f43743c & 2) == 2;
    }

    @Override // com.google.android.gms.internal.auth.j2
    public final int zzc() {
        return (this.f43743c & 1) != 0 ? 1 : 2;
    }
}
