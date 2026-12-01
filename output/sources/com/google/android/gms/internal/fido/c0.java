package com.google.android.gms.internal.fido;

import java.math.RoundingMode;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c0 {
    public static int a(int i12, int i13) {
        RoundingMode roundingMode = RoundingMode.CEILING;
        roundingMode.getClass();
        if (i13 == 0) {
            throw new ArithmeticException("/ by zero");
        }
        int i14 = i12 / i13;
        int i15 = i12 - (i13 * i14);
        if (i15 == 0) {
            return i14;
        }
        int i16 = ((i12 ^ i13) >> 31) | 1;
        switch (b0.f43784a[roundingMode.ordinal()]) {
            case 1:
                throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
            case 2:
                return i14;
            case 3:
                if (i16 >= 0) {
                    return i14;
                }
                break;
            case 4:
                break;
            case 5:
                if (i16 <= 0) {
                    return i14;
                }
                break;
            case 6:
            case 7:
            case 8:
                int iAbs = Math.abs(i15);
                int iAbs2 = iAbs - (Math.abs(i13) - iAbs);
                if (iAbs2 == 0) {
                    RoundingMode roundingMode2 = RoundingMode.HALF_UP;
                    RoundingMode roundingMode3 = RoundingMode.HALF_EVEN;
                    return i14;
                }
                if (iAbs2 <= 0) {
                    return i14;
                }
                break;
            default:
                throw new AssertionError();
        }
        return i14 + i16;
    }
}
