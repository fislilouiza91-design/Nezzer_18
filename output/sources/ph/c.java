package ph;

import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import java.io.IOException;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f65677a = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f65678b = {-9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -5, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 62, -9, -9, -9, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -9, -9, -9, -1, -9, -9, -9, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, Draft_75.CR, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -9, -9, -9, -9, -9, -9, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f65679c = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f65680d = {-9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -5, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 62, -9, -9, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -9, -9, -9, -1, -9, -9, -9, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, Draft_75.CR, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -9, -9, -9, -9, 63, -9, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f65681e = {45, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 95, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f65682f = {-9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -5, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 0, -9, -9, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, -9, -9, -9, -1, -9, -9, -9, 11, 12, Draft_75.CR, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, -9, -9, -9, -9, 37, -9, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9};

    /* JADX WARN: Code duplicated, block: B:33:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:54:0x0128 A[EDGE_INSN: B:54:0x0128->B:43:0x0128 BREAK  A[LOOP:0: B:10:0x0022->B:40:0x0102], SYNTHETIC] */
    public static byte[] a(byte[] bArr) throws IOException {
        int i12;
        int i13 = 3;
        int i14 = 1;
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
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        while (i15 < length) {
            byte b12 = bArr[i15];
            byte b13 = bArrE[b12 & Draft_75.END_OF_FRAME];
            if (b13 < -5) {
                throw new IOException(String.format("Bad Base64 input character decimal %d in array position %d", Integer.valueOf(bArr[i15] & Draft_75.END_OF_FRAME), Integer.valueOf(i15)));
            }
            if (b13 >= -1) {
                int i18 = i16 + 1;
                bArr3[i16] = b12;
                if (i18 <= i13) {
                    i16 = i18;
                } else {
                    if (i13 >= bArr3.length) {
                        throw new IllegalArgumentException(String.format("Source array with length %d cannot have offset of %d and still process four bytes.", Integer.valueOf(bArr3.length), 0));
                    }
                    if (i17 < 0 || (i12 = i17 + 2) >= bArr2.length) {
                        throw new IllegalArgumentException(String.format("Destination array with length %d cannot have offset of %d and still store three bytes.", Integer.valueOf(bArr2.length), Integer.valueOf(i17)));
                    }
                    byte[] bArrE2 = e(0);
                    byte b14 = bArr3[2];
                    if (b14 == 61) {
                        bArr2[i17] = (byte) ((((bArrE2[bArr3[0]] & Draft_75.END_OF_FRAME) << 18) | ((bArrE2[bArr3[i14]] & Draft_75.END_OF_FRAME) << 12)) >>> 16);
                    } else {
                        byte b15 = bArr3[i13];
                        if (b15 == 61) {
                            int i19 = ((bArrE2[bArr3[0]] & Draft_75.END_OF_FRAME) << 18) | ((bArrE2[bArr3[i14]] & Draft_75.END_OF_FRAME) << 12) | ((bArrE2[b14] & Draft_75.END_OF_FRAME) << 6);
                            bArr2[i17] = (byte) (i19 >>> 16);
                            bArr2[i17 + 1] = (byte) (i19 >>> 8);
                            i14 = 2;
                        } else {
                            int i22 = ((bArrE2[bArr3[1]] & Draft_75.END_OF_FRAME) << 12) | ((bArrE2[bArr3[0]] & Draft_75.END_OF_FRAME) << 18) | ((bArrE2[b14] & Draft_75.END_OF_FRAME) << 6) | (bArrE2[b15] & Draft_75.END_OF_FRAME);
                            bArr2[i17] = (byte) (i22 >> 16);
                            bArr2[i17 + 1] = (byte) (i22 >> 8);
                            bArr2[i12] = (byte) i22;
                            i14 = 3;
                        }
                        i17 += i14;
                        if (bArr[i15] == 61) {
                            break;
                        }
                        i16 = 0;
                    }
                    i17 += i14;
                    if (bArr[i15] == 61) {
                        break;
                        break;
                    }
                    i16 = 0;
                }
            }
            i15++;
            i13 = 3;
            i14 = 1;
        }
        byte[] bArr4 = new byte[i17];
        System.arraycopy(bArr2, 0, bArr4, 0, i17);
        return bArr4;
    }

    public static void b(byte[] bArr, int i12, int i13, byte[] bArr2, int i14, int i15) {
        byte[] bArr3;
        if ((i15 & 16) == 16) {
            bArr3 = f65679c;
        } else {
            bArr3 = (i15 & 32) == 32 ? f65681e : f65677a;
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

    public static String c(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return "";
        }
        try {
            return d(bArr, bArr.length);
        } catch (IOException unused) {
            return null;
        }
    }

    public static String d(byte[] bArr, int i12) throws IOException {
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
            b(bArr3, i15, 3, bArr2, i16, 0);
            i15 += 3;
            i16 += 4;
            bArr = bArr3;
        }
        byte[] bArr4 = bArr;
        if (i15 < i12) {
            b(bArr4, i15, i12 - i15, bArr2, i16, 0);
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

    public static final byte[] e(int i12) {
        if ((i12 & 16) == 16) {
            return f65680d;
        }
        return (i12 & 32) == 32 ? f65682f : f65678b;
    }
}
