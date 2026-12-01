package hl;

import java.io.IOException;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f55052a = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f55053b = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f55054c = {45, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 95, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122};

    public static void a(byte[] bArr, int i12, int i13, byte[] bArr2, int i14, int i15) {
        byte[] bArr3;
        if ((i15 & 16) == 16) {
            bArr3 = f55053b;
        } else {
            bArr3 = (i15 & 32) == 32 ? f55054c : f55052a;
        }
        int i16 = (i13 > 1 ? (bArr[i12 + 1] << 24) >>> 16 : 0) | (i13 > 0 ? (bArr[i12] << 24) >>> 8 : 0) | (i13 > 2 ? (bArr[i12 + 2] << 24) >>> 24 : 0);
        if (i13 == 1) {
            bArr2[i14] = bArr3[i16 >>> 18];
            bArr2[i14 + 1] = bArr3[(i16 >>> 12) & 63];
            bArr2[i14 + 2] = 61;
            bArr2[i14 + 3] = 61;
            return;
        }
        if (i13 == 2) {
            bArr2[i14] = bArr3[i16 >>> 18];
            bArr2[i14 + 1] = bArr3[(i16 >>> 12) & 63];
            bArr2[i14 + 2] = bArr3[(i16 >>> 6) & 63];
            bArr2[i14 + 3] = 61;
            return;
        }
        if (i13 != 3) {
            return;
        }
        bArr2[i14] = bArr3[i16 >>> 18];
        bArr2[i14 + 1] = bArr3[(i16 >>> 12) & 63];
        bArr2[i14 + 2] = bArr3[(i16 >>> 6) & 63];
        bArr2[i14 + 3] = bArr3[i16 & 63];
    }

    public static String b(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return "";
        }
        try {
            return c(bArr, bArr.length);
        } catch (IOException unused) {
            return null;
        }
    }

    public static String c(byte[] bArr, int i12) throws IOException {
        if (bArr == null) {
            throw new NullPointerException("Cannot serialize a null array.");
        }
        if (i12 < 0) {
            throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(i12, "Cannot have length offset: "));
        }
        if (i12 > bArr.length) {
            throw new IllegalArgumentException(String.format("Cannot have offset of %d and length of %d with array of length %d", 0, Integer.valueOf(i12), Integer.valueOf(bArr.length)));
        }
        int i13 = ((i12 / 3) * 4) + (i12 % 3 > 0 ? 4 : 0);
        byte[] bArr2 = new byte[i13];
        int i14 = i12 - 2;
        int i15 = 0;
        int i16 = 0;
        while (i15 < i14) {
            byte[] bArr3 = bArr;
            a(bArr3, i15, 3, bArr2, i16, 0);
            i15 += 3;
            i16 += 4;
            bArr = bArr3;
        }
        byte[] bArr4 = bArr;
        if (i15 < i12) {
            a(bArr4, i15, i12 - i15, bArr2, i16, 0);
            i16 += 4;
        }
        if (i16 <= i13 - 1) {
            byte[] bArr5 = new byte[i16];
            System.arraycopy(bArr2, 0, bArr5, 0, i16);
            bArr2 = bArr5;
        }
        try {
            return new String(bArr2, "US-ASCII");
        } catch (UnsupportedEncodingException unused) {
            return new String(bArr2);
        }
    }
}
