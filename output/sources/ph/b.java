package ph;

import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    public static abstract class a {
    }

    /* JADX INFO: renamed from: ph.b$b, reason: collision with other inner class name */
    public static class C0853b extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final int[] f65675a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    }

    public static class c extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final byte[] f65676a = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00b2  */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00dc, code lost:
    
        if (r7 != 4) goto L57;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static byte[] a(byte[] r15) {
        /*
            Method dump skipped, instruction units count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ph.b.a(byte[]):byte[]");
    }

    public static byte[] b(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = c.f65676a;
        int i12 = (length / 3) * 4;
        if (length % 3 > 0) {
            i12 += 4;
        }
        byte[] bArr3 = new byte[i12];
        int i13 = 0;
        int i14 = 0;
        int i15 = -1;
        while (true) {
            int i16 = i13 + 3;
            if (i16 > length) {
                break;
            }
            int i17 = (bArr[i13 + 2] & Draft_75.END_OF_FRAME) | ((bArr[i13] & Draft_75.END_OF_FRAME) << 16) | ((bArr[i13 + 1] & Draft_75.END_OF_FRAME) << 8);
            bArr3[i14] = bArr2[(i17 >> 18) & 63];
            bArr3[i14 + 1] = bArr2[(i17 >> 12) & 63];
            bArr3[i14 + 2] = bArr2[(i17 >> 6) & 63];
            bArr3[i14 + 3] = bArr2[i17 & 63];
            int i18 = i14 + 4;
            i15--;
            if (i15 == 0) {
                i14 += 5;
                bArr3[i18] = 10;
                i15 = 19;
            } else {
                i14 = i18;
            }
            i13 = i16;
        }
        if (i13 == length - 1) {
            int i19 = (bArr[i13] & Draft_75.END_OF_FRAME) << 4;
            bArr3[i14] = bArr2[(i19 >> 6) & 63];
            bArr3[i14 + 1] = bArr2[i19 & 63];
            bArr3[i14 + 2] = 61;
            bArr3[i14 + 3] = 61;
            return bArr3;
        }
        if (i13 == length - 2) {
            int i22 = ((bArr[i13 + 1] & Draft_75.END_OF_FRAME) << 2) | ((bArr[i13] & Draft_75.END_OF_FRAME) << 10);
            bArr3[i14] = bArr2[(i22 >> 12) & 63];
            bArr3[i14 + 1] = bArr2[(i22 >> 6) & 63];
            bArr3[i14 + 2] = bArr2[i22 & 63];
            bArr3[i14 + 3] = 61;
        }
        return bArr3;
    }
}
