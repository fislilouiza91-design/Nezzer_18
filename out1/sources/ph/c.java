package ph;

import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.io.IOException;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f15314a = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f15315b = {-9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -5, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 62, -9, -9, -9, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -9, -9, -9, -1, -9, -9, -9, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -9, -9, -9, -9, -9, -9, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f15316c = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f15317d = {-9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -5, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 62, -9, -9, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -9, -9, -9, -1, -9, -9, -9, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -9, -9, -9, -9, 63, -9, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f15318e = {45, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 95, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f15319f = {-9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -5, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 0, -9, -9, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, -9, -9, -9, -1, -9, -9, -9, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, -9, -9, -9, -9, 37, -9, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9};

    /* JADX WARN: Code duplicated, block: B:33:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:54:0x0128 A[EDGE_INSN: B:54:0x0128->B:43:0x0128 BREAK  A[LOOP:0: B:10:0x0022->B:40:0x0102], SYNTHETIC] */
    public static byte[] a(byte[] bArr) throws IOException {
        int i10;
        int i11 = 3;
        int i12 = 1;
        int length = bArr.length;
        if (length > bArr.length) {
            throw new IllegalArgumentException(String.format("Source array with length %d cannot have offset of %d and process %d bytes.", Integer.valueOf(bArr.length), 0, Integer.valueOf(length)));
        }
        if (length == 0) {
            return new byte[0];
        }
        if (length < 4) {
            throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(length, "Base64-encoded string must have at least four characters, but length specified was "));
        }
        byte[] bArrE = e(0);
        byte[] bArr2 = new byte[(length * 3) / 4];
        byte[] bArr3 = new byte[4];
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        while (i13 < length) {
            byte b10 = bArr[i13];
            byte b11 = bArrE[b10 & 255];
            if (b11 < -5) {
                throw new IOException(String.format("Bad Base64 input character decimal %d in array position %d", Integer.valueOf(bArr[i13] & 255), Integer.valueOf(i13)));
            }
            if (b11 >= -1) {
                int i16 = i14 + 1;
                bArr3[i14] = b10;
                if (i16 <= i11) {
                    i14 = i16;
                } else {
                    if (i11 >= bArr3.length) {
                        throw new IllegalArgumentException(String.format("Source array with length %d cannot have offset of %d and still process four bytes.", Integer.valueOf(bArr3.length), 0));
                    }
                    if (i15 < 0 || (i10 = i15 + 2) >= bArr2.length) {
                        throw new IllegalArgumentException(String.format("Destination array with length %d cannot have offset of %d and still store three bytes.", Integer.valueOf(bArr2.length), Integer.valueOf(i15)));
                    }
                    byte[] bArrE2 = e(0);
                    byte b12 = bArr3[2];
                    if (b12 == 61) {
                        bArr2[i15] = (byte) ((((bArrE2[bArr3[0]] & 255) << 18) | ((bArrE2[bArr3[i12]] & 255) << 12)) >>> 16);
                    } else {
                        byte b13 = bArr3[i11];
                        if (b13 == 61) {
                            int i17 = ((bArrE2[bArr3[0]] & 255) << 18) | ((bArrE2[bArr3[i12]] & 255) << 12) | ((bArrE2[b12] & 255) << 6);
                            bArr2[i15] = (byte) (i17 >>> 16);
                            bArr2[i15 + 1] = (byte) (i17 >>> 8);
                            i12 = 2;
                        } else {
                            int i18 = ((bArrE2[bArr3[1]] & 255) << 12) | ((bArrE2[bArr3[0]] & 255) << 18) | ((bArrE2[b12] & 255) << 6) | (bArrE2[b13] & 255);
                            bArr2[i15] = (byte) (i18 >> 16);
                            bArr2[i15 + 1] = (byte) (i18 >> 8);
                            bArr2[i10] = (byte) i18;
                            i12 = 3;
                        }
                        i15 += i12;
                        if (bArr[i13] == 61) {
                            break;
                        }
                        i14 = 0;
                    }
                    i15 += i12;
                    if (bArr[i13] == 61) {
                        break;
                        break;
                    }
                    i14 = 0;
                }
            }
            i13++;
            i11 = 3;
            i12 = 1;
        }
        byte[] bArr4 = new byte[i15];
        System.arraycopy(bArr2, 0, bArr4, 0, i15);
        return bArr4;
    }

    public static void b(byte[] bArr, int i10, int i11, byte[] bArr2, int i12, int i13) {
        byte[] bArr3;
        if ((i13 & 16) == 16) {
            bArr3 = f15316c;
        } else {
            bArr3 = (i13 & 32) == 32 ? f15318e : f15314a;
        }
        int i14 = (i11 > 1 ? (bArr[i10 + 1] << 24) >>> 16 : 0) | (i11 > 0 ? (bArr[i10] << 24) >>> 8 : 0) | (i11 > 2 ? (bArr[i10 + 2] << 24) >>> 24 : 0);
        if (i11 == 1) {
            bArr2[i12] = bArr3[i14 >>> 18];
            bArr2[i12 + 1] = bArr3[(i14 >>> 12) & 63];
            bArr2[i12 + 2] = 61;
            bArr2[i12 + 3] = 61;
            return;
        }
        if (i11 == 2) {
            bArr2[i12] = bArr3[i14 >>> 18];
            bArr2[i12 + 1] = bArr3[(i14 >>> 12) & 63];
            bArr2[i12 + 2] = bArr3[(i14 >>> 6) & 63];
            bArr2[i12 + 3] = 61;
            return;
        }
        if (i11 != 3) {
            return;
        }
        bArr2[i12] = bArr3[i14 >>> 18];
        bArr2[i12 + 1] = bArr3[(i14 >>> 12) & 63];
        bArr2[i12 + 2] = bArr3[(i14 >>> 6) & 63];
        bArr2[i12 + 3] = bArr3[i14 & 63];
    }

    public static String c(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return CodeInputView.EMPTY_TEXT;
        }
        try {
            return d(bArr, bArr.length);
        } catch (IOException unused) {
            return null;
        }
    }

    public static String d(byte[] bArr, int i10) throws IOException {
        if (bArr == null) {
            throw new NullPointerException("Cannot serialize a null array.");
        }
        if (i10 < 0) {
            throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(i10, "Cannot have length offset: "));
        }
        if (i10 > bArr.length) {
            throw new IllegalArgumentException(String.format("Cannot have offset of %d and length of %d with array of length %d", 0, Integer.valueOf(i10), Integer.valueOf(bArr.length)));
        }
        int i11 = ((i10 / 3) * 4) + (i10 % 3 > 0 ? 4 : 0);
        byte[] bArr2 = new byte[i11];
        int i12 = i10 - 2;
        int i13 = 0;
        int i14 = 0;
        while (i13 < i12) {
            byte[] bArr3 = bArr;
            b(bArr3, i13, 3, bArr2, i14, 0);
            i13 += 3;
            i14 += 4;
            bArr = bArr3;
        }
        byte[] bArr4 = bArr;
        if (i13 < i10) {
            b(bArr4, i13, i10 - i13, bArr2, i14, 0);
            i14 += 4;
        }
        if (i14 <= i11 - 1) {
            byte[] bArr5 = new byte[i14];
            System.arraycopy(bArr2, 0, bArr5, 0, i14);
            bArr2 = bArr5;
        }
        try {
            return new String(bArr2, "US-ASCII");
        } catch (UnsupportedEncodingException unused) {
            return new String(bArr2);
        }
    }

    public static final byte[] e(int i10) {
        if ((i10 & 16) == 16) {
            return f15317d;
        }
        return (i10 & 32) == 32 ? f15319f : f15315b;
    }
}
