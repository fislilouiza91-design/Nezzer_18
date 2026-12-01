package com.ta.utdid2.android.utils;

import android.annotation.SuppressLint;
import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class Base64 {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final int CRLF = 4;
    public static final int DEFAULT = 0;
    public static final int NO_CLOSE = 16;
    public static final int NO_PADDING = 1;
    public static final int NO_WRAP = 2;
    public static final int URL_SAFE = 8;

    public static abstract class a {
    }

    public static class b extends a {
        public static final int[] a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
        public static final int[] b = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, 63, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    }

    public static class c extends a {
        public static final byte[] a = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
        public static final byte[] b = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};
    }

    private Base64() {
    }

    public static byte[] decode(String str, int i) {
        return decode(str.getBytes(), i);
    }

    public static byte[] encode(byte[] bArr, int i) {
        return encode(bArr, 0, bArr.length, i);
    }

    public static String encodeToString(byte[] bArr, int i) {
        try {
            return new String(encode(bArr, i), "US-ASCII");
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }

    public static byte[] decode(byte[] bArr, int i) {
        return decode(bArr, 0, bArr.length, i);
    }

    @SuppressLint({"Assert"})
    public static byte[] encode(byte[] bArr, int i, int i2, int i3) {
        boolean z = (i3 & 1) == 0;
        boolean z2 = (i3 & 2) == 0;
        boolean z3 = (i3 & 4) != 0;
        byte[] bArr2 = (i3 & 8) == 0 ? c.a : c.b;
        int i4 = z2 ? 19 : -1;
        int iA = (i2 / 3) * 4;
        if (!z) {
            int i5 = i2 % 3;
            if (i5 == 1) {
                iA += 2;
            } else if (i5 == 2) {
                iA += 3;
            }
        } else if (i2 % 3 > 0) {
            iA += 4;
        }
        if (z2 && i2 > 0) {
            iA += androidx.appcompat.widget.a.a(i2, 1, 57, 1) * (z3 ? 2 : 1);
        }
        byte[] bArr3 = new byte[iA];
        int i6 = i2 + i;
        int i7 = i;
        int i8 = i4;
        int i9 = 0;
        while (true) {
            i7 += 3;
            if (i7 > i6) {
                break;
            }
            int i10 = (bArr[i7 + 2] & Draft_75.END_OF_FRAME) | ((bArr[i7] & Draft_75.END_OF_FRAME) << 16) | ((bArr[i7 + 1] & Draft_75.END_OF_FRAME) << 8);
            bArr3[i9] = bArr2[(i10 >> 18) & 63];
            bArr3[i9 + 1] = bArr2[(i10 >> 12) & 63];
            bArr3[i9 + 2] = bArr2[(i10 >> 6) & 63];
            bArr3[i9 + 3] = bArr2[i10 & 63];
            int i11 = i9 + 4;
            i8--;
            if (i8 == 0) {
                if (z3) {
                    bArr3[i11] = Draft_75.CR;
                    i11 = i9 + 5;
                }
                i9 = i11 + 1;
                bArr3[i11] = 10;
                i8 = 19;
            } else {
                i9 = i11;
            }
        }
        int i12 = i7 + 0;
        if (i12 == i6 - 1) {
            int i13 = (bArr[i7] & Draft_75.END_OF_FRAME) << 4;
            bArr3[i9] = bArr2[(i13 >> 6) & 63];
            int i14 = i9 + 2;
            bArr3[i9 + 1] = bArr2[i13 & 63];
            if (z) {
                bArr3[i14] = 61;
                i14 = i9 + 4;
                bArr3[i9 + 3] = 61;
            }
            if (z2) {
                if (z3) {
                    bArr3[i14] = Draft_75.CR;
                    i14++;
                }
                bArr3[i14] = 10;
            }
        } else if (i12 == i6 - 2) {
            int i15 = ((bArr[i7 + 1] & Draft_75.END_OF_FRAME) << 2) | ((bArr[i7] & Draft_75.END_OF_FRAME) << 10);
            bArr3[i9] = bArr2[(i15 >> 12) & 63];
            bArr3[i9 + 1] = bArr2[(i15 >> 6) & 63];
            int i16 = i9 + 3;
            bArr3[i9 + 2] = bArr2[i15 & 63];
            if (z) {
                bArr3[i16] = 61;
                i16 = i9 + 4;
            }
            if (z2) {
                if (z3) {
                    bArr3[i16] = Draft_75.CR;
                    i16++;
                }
                bArr3[i16] = 10;
            }
        } else if (z2 && i9 > 0 && i8 != 19) {
            if (z3) {
                bArr3[i9] = Draft_75.CR;
                i9++;
            }
            bArr3[i9] = 10;
        }
        return bArr3;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00b8  */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00e2, code lost:
    
        if (r3 != 4) goto L61;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static byte[] decode(byte[] r11, int r12, int r13, int r14) {
        /*
            Method dump skipped, instruction units count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ta.utdid2.android.utils.Base64.decode(byte[], int, int, int):byte[]");
    }

    public static String encodeToString(byte[] bArr, int i, int i2, int i3) {
        try {
            return new String(encode(bArr, i, i2, i3), "US-ASCII");
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }
}
