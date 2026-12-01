package com.google.android.gms.internal.fido;

import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class n0 extends s0 {
    public final zzcz a;

    public n0(zzcz zzczVar) {
        this.a = zzczVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        s0 s0Var = (s0) obj;
        int iZza = s0Var.zza();
        int iD = s0.d((byte) 64);
        if (iD != iZza) {
            return iD - s0Var.zza();
        }
        zzcz zzczVar = this.a;
        int iZzd = zzczVar.zzd();
        zzcz zzczVar2 = ((n0) s0Var).a;
        if (iZzd != zzczVar2.zzd()) {
            return zzczVar.zzd() - zzczVar2.zzd();
        }
        return e0.a.compare(zzczVar.zzm(), zzczVar2.zzm());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && n0.class == obj.getClass()) {
            return this.a.equals(((n0) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(s0.d((byte) 64)), this.a});
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        x xVar = a0.a;
        a0 a0VarC = xVar.d;
        if (a0VarC == null) {
            w wVar = xVar.b;
            char[] cArr = wVar.b;
            for (char c : cArr) {
                if (c >= 'a' && c <= 'z') {
                    int length = cArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            char[] cArr2 = new char[cArr.length];
                            for (int i2 = 0; i2 < cArr.length; i2++) {
                                char c2 = cArr[i2];
                                if (c2 >= 97 && c2 <= 122) {
                                    c2 ^= 32;
                                }
                                cArr2[i2] = (char) c2;
                            }
                            w wVar2 = new w(wVar.a.concat(".upperCase()"), cArr2);
                            if (wVar.h && !wVar2.h) {
                                byte[] bArr = wVar2.g;
                                byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                                for (int i3 = 65; i3 <= 90; i3++) {
                                    int i4 = i3 | 32;
                                    byte b = bArr[i3];
                                    byte b2 = bArr[i4];
                                    if (b == -1) {
                                        bArrCopyOf[i3] = b2;
                                    } else {
                                        char c3 = (char) i3;
                                        char c4 = (char) i4;
                                        if (b2 != -1) {
                                            throw new IllegalStateException(k.a("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c3), Character.valueOf(c4)));
                                        }
                                        bArrCopyOf[i4] = b;
                                    }
                                }
                                wVar = new w(wVar2.a.concat(".ignoreCase()"), wVar2.b, bArrCopyOf, true);
                                break;
                            }
                            wVar = wVar2;
                            break;
                        }
                        char c5 = cArr[i];
                        if (c5 >= 'A' && c5 <= 'Z') {
                            throw new IllegalStateException("Cannot call upperCase() on a mixed-case alphabet");
                        }
                        i++;
                    }
                }
            }
            a0VarC = wVar == xVar.b ? xVar : xVar.c(wVar, xVar.c);
            xVar.d = a0VarC;
        }
        byte[] bArrZzm = this.a.zzm();
        return android.taobao.windvane.extra.uc.i.b("h'", a0VarC.b(bArrZzm.length, bArrZzm), "'");
    }

    @Override // com.google.android.gms.internal.fido.s0
    public final int zza() {
        return s0.d((byte) 64);
    }
}
