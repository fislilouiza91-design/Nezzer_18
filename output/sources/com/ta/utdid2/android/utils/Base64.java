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

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final int[] f48871a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int[] f48872b = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, 63, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    }

    public static class c extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final byte[] f48873a = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final byte[] f48874b = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};
    }

    private Base64() {
    }

    public static byte[] decode(String str, int i12) {
        return decode(str.getBytes(), i12);
    }

    public static byte[] encode(byte[] bArr, int i12) {
        return encode(bArr, 0, bArr.length, i12);
    }

    public static String encodeToString(byte[] bArr, int i12) {
        try {
            return new String(encode(bArr, i12), "US-ASCII");
        } catch (UnsupportedEncodingException e12) {
            throw new AssertionError(e12);
        }
    }

    public static byte[] decode(byte[] bArr, int i12) {
        return decode(bArr, 0, bArr.length, i12);
    }

    @SuppressLint({"Assert"})
    public static byte[] encode(byte[] bArr, int i12, int i13, int i14) {
        boolean z12 = (i14 & 1) == 0;
        boolean z13 = (i14 & 2) == 0;
        boolean z14 = (i14 & 4) != 0;
        byte[] bArr2 = (i14 & 8) == 0 ? c.f48873a : c.f48874b;
        int i15 = z13 ? 19 : -1;
        int iA = (i13 / 3) * 4;
        if (!z12) {
            int i16 = i13 % 3;
            if (i16 == 1) {
                iA += 2;
            } else if (i16 == 2) {
                iA += 3;
            }
        } else if (i13 % 3 > 0) {
            iA += 4;
        }
        if (z13 && i13 > 0) {
            iA += androidx.appcompat.widget.a.a(i13, 1, 57, 1) * (z14 ? 2 : 1);
        }
        byte[] bArr3 = new byte[iA];
        int i17 = i13 + i12;
        int i18 = i12;
        int i19 = i15;
        int i22 = 0;
        while (true) {
            i18 += 3;
            if (i18 > i17) {
                break;
            }
            int i23 = (bArr[i18 + 2] & Draft_75.END_OF_FRAME) | ((bArr[i18] & Draft_75.END_OF_FRAME) << 16) | ((bArr[i18 + 1] & Draft_75.END_OF_FRAME) << 8);
            bArr3[i22] = bArr2[(i23 >> 18) & 63];
            bArr3[i22 + 1] = bArr2[(i23 >> 12) & 63];
            bArr3[i22 + 2] = bArr2[(i23 >> 6) & 63];
            bArr3[i22 + 3] = bArr2[i23 & 63];
            int i24 = i22 + 4;
            i19--;
            if (i19 == 0) {
                if (z14) {
                    bArr3[i24] = Draft_75.CR;
                    i24 = i22 + 5;
                }
                i22 = i24 + 1;
                bArr3[i24] = 10;
                i19 = 19;
            } else {
                i22 = i24;
            }
        }
        int i25 = i18 + 0;
        if (i25 == i17 - 1) {
            int i26 = (bArr[i18] & Draft_75.END_OF_FRAME) << 4;
            bArr3[i22] = bArr2[(i26 >> 6) & 63];
            int i27 = i22 + 2;
            bArr3[i22 + 1] = bArr2[i26 & 63];
            if (z12) {
                bArr3[i27] = 61;
                i27 = i22 + 4;
                bArr3[i22 + 3] = 61;
            }
            if (z13) {
                if (z14) {
                    bArr3[i27] = Draft_75.CR;
                    i27++;
                }
                bArr3[i27] = 10;
            }
        } else if (i25 == i17 - 2) {
            int i28 = ((bArr[i18 + 1] & Draft_75.END_OF_FRAME) << 2) | ((bArr[i18] & Draft_75.END_OF_FRAME) << 10);
            bArr3[i22] = bArr2[(i28 >> 12) & 63];
            bArr3[i22 + 1] = bArr2[(i28 >> 6) & 63];
            int i29 = i22 + 3;
            bArr3[i22 + 2] = bArr2[i28 & 63];
            if (z12) {
                bArr3[i29] = 61;
                i29 = i22 + 4;
            }
            if (z13) {
                if (z14) {
                    bArr3[i29] = Draft_75.CR;
                    i29++;
                }
                bArr3[i29] = 10;
            }
        } else if (z13 && i22 > 0 && i19 != 19) {
            if (z14) {
                bArr3[i22] = Draft_75.CR;
                i22++;
            }
            bArr3[i22] = 10;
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

    public static String encodeToString(byte[] bArr, int i12, int i13, int i14) {
        try {
            return new String(encode(bArr, i12, i13, i14), "US-ASCII");
        } catch (UnsupportedEncodingException e12) {
            throw new AssertionError(e12);
        }
    }
}
