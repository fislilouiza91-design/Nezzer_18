package com.google.android.gms.internal.auth;

import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b1 {
    public static int a(byte[] bArr, int i, a1 a1Var) throws zzfb {
        int iE = e(bArr, i, a1Var);
        int i2 = a1Var.a;
        if (i2 < 0) {
            throw zzfb.zzc();
        }
        if (i2 > bArr.length - iE) {
            throw zzfb.zzf();
        }
        if (i2 == 0) {
            a1Var.c = zzef.zzb;
            return iE;
        }
        a1Var.c = zzef.zzk(bArr, iE, i2);
        return iE + i2;
    }

    public static int b(byte[] bArr, int i) {
        int i2 = bArr[i] & Draft_75.END_OF_FRAME;
        int i3 = bArr[i + 1] & Draft_75.END_OF_FRAME;
        int i4 = bArr[i + 2] & Draft_75.END_OF_FRAME;
        return ((bArr[i + 3] & Draft_75.END_OF_FRAME) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }

    public static int c(w2 w2Var, int i, byte[] bArr, int i2, int i3, v1 v1Var, a1 a1Var) throws IOException {
        s1 s1VarZzd = w2Var.zzd();
        w2 w2Var2 = w2Var;
        byte[] bArr2 = bArr;
        int i4 = i3;
        a1 a1Var2 = a1Var;
        int i5 = i(s1VarZzd, w2Var2, bArr2, i2, i4, a1Var2);
        w2Var2.a(s1VarZzd);
        a1Var2.c = s1VarZzd;
        v1Var.add(s1VarZzd);
        while (i5 < i4) {
            a1 a1Var3 = a1Var2;
            int i6 = i4;
            int iE = e(bArr2, i5, a1Var3);
            if (i != a1Var3.a) {
                break;
            }
            byte[] bArr3 = bArr2;
            w2 w2Var3 = w2Var2;
            s1 s1VarZzd2 = w2Var3.zzd();
            i5 = i(s1VarZzd2, w2Var3, bArr3, iE, i6, a1Var3);
            w2Var2 = w2Var3;
            bArr2 = bArr3;
            i4 = i6;
            a1Var2 = a1Var3;
            w2Var2.a(s1VarZzd2);
            a1Var2.c = s1VarZzd2;
            v1Var.add(s1VarZzd2);
        }
        return i5;
    }

    public static int d(int i, byte[] bArr, int i2, int i3, j3 j3Var, a1 a1Var) throws zzfb {
        if ((i >>> 3) == 0) {
            throw zzfb.zza();
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iH = h(bArr, i2, a1Var);
            j3Var.b(i, Long.valueOf(a1Var.b));
            return iH;
        }
        if (i4 == 1) {
            j3Var.b(i, Long.valueOf(j(i2, bArr)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iE = e(bArr, i2, a1Var);
            int i5 = a1Var.a;
            if (i5 < 0) {
                throw zzfb.zzc();
            }
            if (i5 > bArr.length - iE) {
                throw zzfb.zzf();
            }
            if (i5 == 0) {
                j3Var.b(i, zzef.zzb);
            } else {
                j3Var.b(i, zzef.zzk(bArr, iE, i5));
            }
            return iE + i5;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw zzfb.zza();
            }
            j3Var.b(i, Integer.valueOf(b(bArr, i2)));
            return i2 + 4;
        }
        int i6 = (i & (-8)) | 4;
        j3 j3VarA = j3.a();
        int i7 = 0;
        while (i2 < i3) {
            int iE2 = e(bArr, i2, a1Var);
            i7 = a1Var.a;
            if (i7 == i6) {
                i2 = iE2;
                break;
            }
            i2 = d(i7, bArr, iE2, i3, j3VarA, a1Var);
        }
        if (i2 > i3 || i7 != i6) {
            throw zzfb.zzd();
        }
        j3Var.b(i, j3VarA);
        return i2;
    }

    public static int e(byte[] bArr, int i, a1 a1Var) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return f(b, bArr, i2, a1Var);
        }
        a1Var.a = b;
        return i2;
    }

    public static int f(int i, byte[] bArr, int i2, a1 a1Var) {
        byte b = bArr[i2];
        int i3 = i2 + 1;
        int i4 = i & 127;
        if (b >= 0) {
            a1Var.a = i4 | (b << 7);
            return i3;
        }
        int i5 = i4 | ((b & 127) << 7);
        int i6 = i2 + 2;
        byte b2 = bArr[i3];
        if (b2 >= 0) {
            a1Var.a = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & 127) << 14);
        int i8 = i2 + 3;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            a1Var.a = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & 127) << 21);
        int i10 = i2 + 4;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            a1Var.a = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & 127) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                a1Var.a = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    public static int g(int i, byte[] bArr, int i2, int i3, v1 v1Var, a1 a1Var) {
        t1 t1Var = (t1) v1Var;
        int iE = e(bArr, i2, a1Var);
        t1Var.b(a1Var.a);
        while (iE < i3) {
            int iE2 = e(bArr, iE, a1Var);
            if (i != a1Var.a) {
                break;
            }
            iE = e(bArr, iE2, a1Var);
            t1Var.b(a1Var.a);
        }
        return iE;
    }

    public static int h(byte[] bArr, int i, a1 a1Var) {
        long j = bArr[i];
        int i2 = i + 1;
        if (j >= 0) {
            a1Var.b = j;
            return i2;
        }
        int i3 = i + 2;
        byte b = bArr[i2];
        long j2 = (j & 127) | (((long) (b & 127)) << 7);
        int i4 = 7;
        while (b < 0) {
            int i5 = i3 + 1;
            byte b2 = bArr[i3];
            i4 += 7;
            j2 |= ((long) (b2 & 127)) << i4;
            b = b2;
            i3 = i5;
        }
        a1Var.b = j2;
        return i3;
    }

    public static int i(Object obj, w2 w2Var, byte[] bArr, int i, int i2, a1 a1Var) throws IOException {
        int iF = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iF = f(i3, bArr, iF, a1Var);
            i3 = a1Var.a;
        }
        int i4 = iF;
        if (i3 < 0 || i3 > i2 - i4) {
            throw zzfb.zzf();
        }
        int i5 = i4 + i3;
        w2Var.d(obj, bArr, i4, i5, a1Var);
        a1Var.c = obj;
        return i5;
    }

    public static long j(int i, byte[] bArr) {
        return (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48) | ((((long) bArr[i + 7]) & 255) << 56);
    }
}
