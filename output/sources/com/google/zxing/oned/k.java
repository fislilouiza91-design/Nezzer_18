package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f46651a = {1, 1, 1, 1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f46652b = {3, 1, 1};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[][] f46653c = {new int[]{1, 1, 3, 3, 1}, new int[]{3, 1, 1, 1, 3}, new int[]{1, 3, 1, 1, 3}, new int[]{3, 3, 1, 1, 1}, new int[]{1, 1, 3, 1, 3}, new int[]{3, 1, 3, 1, 1}, new int[]{1, 3, 3, 1, 1}, new int[]{1, 1, 1, 3, 3}, new int[]{3, 1, 1, 3, 1}, new int[]{1, 3, 1, 3, 1}};

    @Override // com.google.zxing.oned.m, com.google.zxing.j
    public final hl1.b a(String str, BarcodeFormat barcodeFormat, int i12, int i13, Map<EncodeHintType, ?> map) throws WriterException {
        if (barcodeFormat == BarcodeFormat.ITF) {
            return super.a(str, barcodeFormat, 200, 200, map);
        }
        throw new IllegalArgumentException("Can only encode ITF, but got ".concat(String.valueOf(barcodeFormat)));
    }

    @Override // com.google.zxing.oned.m
    public final boolean[] c(String str) {
        int length = str.length();
        if (length % 2 != 0) {
            throw new IllegalArgumentException("The length of the input should be even");
        }
        if (length > 80) {
            throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got ".concat(String.valueOf(length)));
        }
        boolean[] zArr = new boolean[(length * 9) + 9];
        int iB = m.b(zArr, 0, f46651a, true);
        for (int i12 = 0; i12 < length; i12 += 2) {
            int iDigit = Character.digit(str.charAt(i12), 10);
            int iDigit2 = Character.digit(str.charAt(i12 + 1), 10);
            int[] iArr = new int[10];
            for (int i13 = 0; i13 < 5; i13++) {
                int i14 = i13 * 2;
                int[][] iArr2 = f46653c;
                iArr[i14] = iArr2[iDigit][i13];
                iArr[i14 + 1] = iArr2[iDigit2][i13];
            }
            iB += m.b(zArr, iB, iArr, true);
        }
        m.b(zArr, iB, f46652b, true);
        return zArr;
    }
}
