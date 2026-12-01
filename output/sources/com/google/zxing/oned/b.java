package com.google.zxing.oned;

import com.taobao.tao.image.Logger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f46643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final char[] f46644b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final char[] f46645c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final char f46646d;

    static {
        char[] cArr = {'A', 'B', 'C', Logger.LEVEL_D};
        f46643a = cArr;
        f46644b = new char[]{'T', 'N', '*', Logger.LEVEL_E};
        f46645c = new char[]{'/', ':', '+', '.'};
        f46646d = cArr[0];
    }

    @Override // com.google.zxing.oned.m
    public final boolean[] c(String str) {
        int i12;
        int length = str.length();
        char c12 = f46646d;
        if (length < 2) {
            str = c12 + str + c12;
        } else {
            char upperCase = Character.toUpperCase(str.charAt(0));
            char upperCase2 = Character.toUpperCase(str.charAt(str.length() - 1));
            char[] cArr = f46643a;
            boolean zA = a.a(cArr, upperCase);
            boolean zA2 = a.a(cArr, upperCase2);
            char[] cArr2 = f46644b;
            boolean zA3 = a.a(cArr2, upperCase);
            boolean zA4 = a.a(cArr2, upperCase2);
            if (zA) {
                if (!zA2) {
                    throw new IllegalArgumentException("Invalid start/end guards: ".concat(str));
                }
            } else if (!zA3) {
                if (zA2 || zA4) {
                    throw new IllegalArgumentException("Invalid start/end guards: ".concat(str));
                }
                str = c12 + str + c12;
            } else if (!zA4) {
                throw new IllegalArgumentException("Invalid start/end guards: ".concat(str));
            }
        }
        int i13 = 20;
        for (int i14 = 1; i14 < str.length() - 1; i14++) {
            if (Character.isDigit(str.charAt(i14)) || str.charAt(i14) == '-' || str.charAt(i14) == '$') {
                i13 += 9;
            } else {
                if (!a.a(f46645c, str.charAt(i14))) {
                    throw new IllegalArgumentException("Cannot encode : '" + str.charAt(i14) + '\'');
                }
                i13 += 10;
            }
        }
        boolean[] zArr = new boolean[(str.length() - 1) + i13];
        int i15 = 0;
        for (int i16 = 0; i16 < str.length(); i16++) {
            char upperCase3 = Character.toUpperCase(str.charAt(i16));
            if (i16 == 0 || i16 == str.length() - 1) {
                if (upperCase3 == '*') {
                    upperCase3 = 'C';
                } else if (upperCase3 == 'E') {
                    upperCase3 = Logger.LEVEL_D;
                } else if (upperCase3 == 'N') {
                    upperCase3 = 'B';
                } else if (upperCase3 == 'T') {
                    upperCase3 = 'A';
                }
            }
            int i17 = 0;
            while (true) {
                char[] cArr3 = a.f46641a;
                if (i17 >= cArr3.length) {
                    i12 = 0;
                    break;
                }
                if (upperCase3 == cArr3[i17]) {
                    i12 = a.f46642b[i17];
                    break;
                }
                i17++;
            }
            int i18 = 0;
            boolean z12 = true;
            while (true) {
                int i19 = 0;
                while (i18 < 7) {
                    zArr[i15] = z12;
                    i15++;
                    if (((i12 >> (6 - i18)) & 1) == 0 || i19 == 1) {
                        z12 = !z12;
                        i18++;
                    } else {
                        i19++;
                    }
                }
                break;
            }
            if (i16 < str.length() - 1) {
                zArr[i15] = false;
                i15++;
            }
        }
        return zArr;
    }
}
