package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g extends m {
    public static void e(boolean[] zArr, int i12, int[] iArr) {
        int length = iArr.length;
        int i13 = 0;
        while (i13 < length) {
            int i14 = i12 + 1;
            zArr[i12] = iArr[i13] != 0;
            i13++;
            i12 = i14;
        }
    }

    public static int f(int i12, String str) {
        int iIndexOf = 0;
        int i13 = 1;
        for (int length = str.length() - 1; length >= 0; length--) {
            iIndexOf += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(str.charAt(length)) * i13;
            i13++;
            if (i13 > i12) {
                i13 = 1;
            }
        }
        return iIndexOf % 47;
    }

    public static void g(int[] iArr, int i12) {
        for (int i13 = 0; i13 < 9; i13++) {
            int i14 = 1;
            if (((1 << (8 - i13)) & i12) == 0) {
                i14 = 0;
            }
            iArr[i13] = i14;
        }
    }

    @Override // com.google.zxing.oned.m, com.google.zxing.j
    public final hl1.b a(String str, BarcodeFormat barcodeFormat, int i12, int i13, Map<EncodeHintType, ?> map) throws WriterException {
        if (barcodeFormat == BarcodeFormat.CODE_93) {
            return super.a(str, barcodeFormat, 200, 200, map);
        }
        throw new IllegalArgumentException("Can only encode CODE_93, but got ".concat(String.valueOf(barcodeFormat)));
    }

    @Override // com.google.zxing.oned.m
    public final boolean[] c(String str) {
        int length = str.length();
        if (length > 80) {
            throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got ".concat(String.valueOf(length)));
        }
        int i12 = 9;
        int[] iArr = new int[9];
        int length2 = ((str.length() + 4) * 9) + 1;
        g(iArr, f.f46649a[47]);
        boolean[] zArr = new boolean[length2];
        e(zArr, 0, iArr);
        for (int i13 = 0; i13 < length; i13++) {
            g(iArr, f.f46649a["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(str.charAt(i13))]);
            e(zArr, i12, iArr);
            i12 += 9;
        }
        int iF = f(20, str);
        int[] iArr2 = f.f46649a;
        g(iArr, iArr2[iF]);
        e(zArr, i12, iArr);
        StringBuilder sbA = m0.b.a(str);
        sbA.append("0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".charAt(iF));
        g(iArr, iArr2[f(15, sbA.toString())]);
        e(zArr, i12 + 9, iArr);
        g(iArr, iArr2[47]);
        e(zArr, i12 + 18, iArr);
        zArr[i12 + 27] = true;
        return zArr;
    }
}
