package com.google.android.gms.internal.auth;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class v2 implements j2 {
    public final y3 a;
    public final Object[] b;
    public final int c;

    public v2(y3 y3Var, Object[] objArr) {
        this.a = y3Var;
        this.b = objArr;
        char cCharAt = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(0);
        if (cCharAt < 55296) {
            this.c = cCharAt;
            return;
        }
        int i = cCharAt & 8191;
        int i2 = 13;
        int i3 = 1;
        while (true) {
            int i4 = i3 + 1;
            char cCharAt2 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i3);
            if (cCharAt2 < 55296) {
                this.c = i | (cCharAt2 << i2);
                return;
            } else {
                i |= (cCharAt2 & 8191) << i2;
                i2 += 13;
                i3 = i4;
            }
        }
    }

    @Override // com.google.android.gms.internal.auth.j2
    public final l2 zza() {
        return this.a;
    }

    @Override // com.google.android.gms.internal.auth.j2
    public final boolean zzb() {
        return (this.c & 2) == 2;
    }

    @Override // com.google.android.gms.internal.auth.j2
    public final int zzc() {
        return (this.c & 1) != 0 ? 1 : 2;
    }
}
