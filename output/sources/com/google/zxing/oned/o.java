package com.google.zxing.oned;

import com.google.zxing.FormatException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class o extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f46655a = {1, 1, 1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f46656b = {1, 1, 1, 1, 1};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f46657c = {1, 1, 1, 1, 1, 1};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[][] f46658d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[][] f46659e;

    static {
        int[][] iArr = {new int[]{3, 2, 1, 1}, new int[]{2, 2, 2, 1}, new int[]{2, 1, 2, 2}, new int[]{1, 4, 1, 1}, new int[]{1, 1, 3, 2}, new int[]{1, 2, 3, 1}, new int[]{1, 1, 1, 4}, new int[]{1, 3, 1, 2}, new int[]{1, 2, 1, 3}, new int[]{3, 1, 1, 2}};
        f46658d = iArr;
        int[][] iArr2 = new int[20][];
        f46659e = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, 10);
        for (int i12 = 10; i12 < 20; i12++) {
            int[] iArr3 = f46658d[i12 - 10];
            int[] iArr4 = new int[iArr3.length];
            for (int i13 = 0; i13 < iArr3.length; i13++) {
                iArr4[i13] = iArr3[(iArr3.length - i13) - 1];
            }
            f46659e[i12] = iArr4;
        }
    }

    public static boolean a(String str) throws FormatException {
        int length = str.length();
        if (length != 0) {
            int i12 = length - 1;
            if (b(str.subSequence(0, i12)) == Character.digit(str.charAt(i12), 10)) {
                return true;
            }
        }
        return false;
    }

    public static int b(CharSequence charSequence) throws FormatException {
        int length = charSequence.length();
        int i12 = 0;
        for (int i13 = length - 1; i13 >= 0; i13 -= 2) {
            int iCharAt = charSequence.charAt(i13) - '0';
            if (iCharAt < 0 || iCharAt > 9) {
                throw FormatException.getFormatInstance();
            }
            i12 += iCharAt;
        }
        int i14 = i12 * 3;
        for (int i15 = length - 2; i15 >= 0; i15 -= 2) {
            int iCharAt2 = charSequence.charAt(i15) - '0';
            if (iCharAt2 < 0 || iCharAt2 > 9) {
                throw FormatException.getFormatInstance();
            }
            i14 += iCharAt2;
        }
        return (1000 - i14) % 10;
    }
}
