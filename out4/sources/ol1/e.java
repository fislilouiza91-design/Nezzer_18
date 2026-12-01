package ol1;

import com.google.zxing.WriterException;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.f;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e {
    public static final int[][] a = {new int[]{1, 1, 1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1, 1, 1}};
    public static final int[][] b = {new int[]{1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 0, 1, 0, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1}};
    public static final int[][] c = {new int[]{-1, -1, -1, -1, -1, -1, -1}, new int[]{6, 18, -1, -1, -1, -1, -1}, new int[]{6, 22, -1, -1, -1, -1, -1}, new int[]{6, 26, -1, -1, -1, -1, -1}, new int[]{6, 30, -1, -1, -1, -1, -1}, new int[]{6, 34, -1, -1, -1, -1, -1}, new int[]{6, 22, 38, -1, -1, -1, -1}, new int[]{6, 24, 42, -1, -1, -1, -1}, new int[]{6, 26, 46, -1, -1, -1, -1}, new int[]{6, 28, 50, -1, -1, -1, -1}, new int[]{6, 30, 54, -1, -1, -1, -1}, new int[]{6, 32, 58, -1, -1, -1, -1}, new int[]{6, 34, 62, -1, -1, -1, -1}, new int[]{6, 26, 46, 66, -1, -1, -1}, new int[]{6, 26, 48, 70, -1, -1, -1}, new int[]{6, 26, 50, 74, -1, -1, -1}, new int[]{6, 30, 54, 78, -1, -1, -1}, new int[]{6, 30, 56, 82, -1, -1, -1}, new int[]{6, 30, 58, 86, -1, -1, -1}, new int[]{6, 34, 62, 90, -1, -1, -1}, new int[]{6, 28, 50, 72, 94, -1, -1}, new int[]{6, 26, 50, 74, 98, -1, -1}, new int[]{6, 30, 54, 78, 102, -1, -1}, new int[]{6, 28, 54, 80, 106, -1, -1}, new int[]{6, 32, 58, 84, 110, -1, -1}, new int[]{6, 30, 58, 86, 114, -1, -1}, new int[]{6, 34, 62, 90, 118, -1, -1}, new int[]{6, 26, 50, 74, 98, 122, -1}, new int[]{6, 30, 54, 78, 102, 126, -1}, new int[]{6, 26, 52, 78, 104, 130, -1}, new int[]{6, 30, 56, 82, 108, 134, -1}, new int[]{6, 34, 60, 86, 112, 138, -1}, new int[]{6, 30, 58, 86, 114, 142, -1}, new int[]{6, 34, 62, 90, 118, 146, -1}, new int[]{6, 30, 54, 78, 102, 126, 150}, new int[]{6, 24, 50, 76, 102, 128, 154}, new int[]{6, 28, 54, 80, 106, 132, 158}, new int[]{6, 32, 58, 84, 110, 136, 162}, new int[]{6, 26, 54, 82, 110, 138, 166}, new int[]{6, 30, 58, 86, 114, 142, 170}};
    public static final int[][] d = {new int[]{8, 0}, new int[]{8, 1}, new int[]{8, 2}, new int[]{8, 3}, new int[]{8, 4}, new int[]{8, 5}, new int[]{8, 7}, new int[]{8, 8}, new int[]{7, 8}, new int[]{5, 8}, new int[]{4, 8}, new int[]{3, 8}, new int[]{2, 8}, new int[]{1, 8}, new int[]{0, 8}};

    /* JADX WARN: Code duplicated, block: B:103:0x0215  */
    /* JADX WARN: Code duplicated, block: B:104:0x0217  */
    /* JADX WARN: Code duplicated, block: B:106:0x021a  */
    public static void a(hl1.a aVar, ErrorCorrectionLevel errorCorrectionLevel, f fVar, int i, b bVar) throws WriterException {
        char c2;
        char c3;
        boolean zD;
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z;
        for (byte[] bArr : bVar.a) {
            Arrays.fill(bArr, (byte) -1);
        }
        int length = a[0].length;
        d(0, 0, bVar);
        int i6 = bVar.b;
        int i7 = i6 - length;
        d(i7, 0, bVar);
        d(0, i7, bVar);
        c(0, 7, bVar);
        int i8 = i6 - 8;
        c(i8, 7, bVar);
        c(0, i8, bVar);
        e(7, 0, bVar);
        int i9 = bVar.c;
        int i10 = i9 - 8;
        e(i10, 0, bVar);
        int i11 = i9 - 7;
        e(7, i11, bVar);
        if (bVar.a(8, i10) == 0) {
            throw new WriterException();
        }
        bVar.b(8, i10, 1);
        int i12 = fVar.a;
        int i13 = 5;
        if (i12 < 2) {
            c2 = 0;
            c3 = 1;
        } else {
            int[] iArr = c[i12 - 1];
            c2 = 0;
            int length2 = iArr.length;
            int i14 = 0;
            c3 = 1;
            while (i14 < length2) {
                int i15 = iArr[i14];
                if (i15 >= 0) {
                    int length3 = iArr.length;
                    int i16 = 0;
                    while (i16 < length3) {
                        int i17 = iArr[i16];
                        if (i17 >= 0 && f(bVar.a(i17, i15))) {
                            int i18 = i17 - 2;
                            int i19 = i15 - 2;
                            int i20 = 0;
                            while (i20 < i13) {
                                int[] iArr2 = b[i20];
                                int i21 = i20;
                                int i22 = 0;
                                while (i22 < i13) {
                                    int i23 = i22;
                                    bVar.b(i18 + i22, i19 + i21, iArr2[i23]);
                                    i22 = i23 + 1;
                                    i6 = i6;
                                    i13 = 5;
                                }
                                i20 = i21 + 1;
                                i13 = 5;
                            }
                        }
                        i16++;
                        i6 = i6;
                        i13 = 5;
                    }
                }
                i14++;
                i6 = i6;
                i13 = 5;
            }
        }
        int i24 = i6;
        int i25 = 8;
        while (i25 < i8) {
            int i26 = i25 + 1;
            int i27 = i26 % 2;
            if (f(bVar.a(i25, 6))) {
                bVar.b(i25, 6, i27);
            }
            if (f(bVar.a(6, i25))) {
                bVar.b(6, i25, i27);
            }
            i25 = i26;
        }
        hl1.a aVar2 = new hl1.a();
        if (i < 0 || i >= 8) {
            throw new WriterException("Invalid mask pattern");
        }
        int bits = (errorCorrectionLevel.getBits() << 3) | i;
        aVar2.b(bits, 5);
        aVar2.b(b(bits, 1335), 10);
        hl1.a aVar3 = new hl1.a();
        aVar3.b(21522, 15);
        if (aVar2.b != aVar3.b) {
            throw new IllegalArgumentException("Sizes don't match");
        }
        int i28 = 0;
        while (true) {
            int[] iArr3 = aVar2.a;
            if (i28 >= iArr3.length) {
                break;
            }
            iArr3[i28] = iArr3[i28] ^ aVar3.a[i28];
            i28++;
        }
        if (aVar2.b != 15) {
            throw new WriterException("should not happen but we got: " + aVar2.b);
        }
        int i29 = 0;
        while (true) {
            int i30 = aVar2.b;
            if (i29 >= i30) {
                break;
            }
            boolean zD2 = aVar2.d((i30 - 1) - i29);
            int[] iArr4 = d[i29];
            bVar.c(iArr4[c2], iArr4[c3], zD2);
            if (i29 < 8) {
                bVar.c((i24 - i29) - 1, 8, zD2);
            } else {
                bVar.c(8, (i29 - 8) + i11, zD2);
            }
            i29++;
        }
        if (i12 >= 7) {
            hl1.a aVar4 = new hl1.a();
            aVar4.b(i12, 6);
            aVar4.b(b(i12, 7973), 12);
            if (aVar4.b != 18) {
                throw new WriterException("should not happen but we got: " + aVar4.b);
            }
            int i31 = 17;
            for (int i32 = 0; i32 < 6; i32++) {
                for (int i33 = 0; i33 < 3; i33++) {
                    boolean zD3 = aVar4.d(i31);
                    i31--;
                    int i34 = (i9 - 11) + i33;
                    bVar.c(i32, i34, zD3);
                    bVar.c(i34, i32, zD3);
                }
            }
        }
        int i35 = i24 - 1;
        int i36 = i9 - 1;
        int i37 = 0;
        int i38 = -1;
        while (i35 > 0) {
            if (i35 == 6) {
                i35--;
            }
            while (i36 >= 0 && i36 < i9) {
                for (int i39 = 0; i39 < 2; i39++) {
                    int i40 = i35 - i39;
                    if (f(bVar.a(i40, i36))) {
                        if (i37 < aVar.b) {
                            zD = aVar.d(i37);
                            i37++;
                        } else {
                            zD = false;
                        }
                        if (i != -1) {
                            switch (i) {
                                case 0:
                                    i2 = i36 + i40;
                                    i3 = i2 & 1;
                                    if (i3 == 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        zD = !zD;
                                    }
                                    break;
                                case 1:
                                    i3 = i36 & 1;
                                    if (i3 == 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        zD = !zD;
                                    }
                                    break;
                                case 2:
                                    i3 = i40 % 3;
                                    if (i3 == 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        zD = !zD;
                                    }
                                    break;
                                case 3:
                                    i3 = (i36 + i40) % 3;
                                    if (i3 == 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        zD = !zD;
                                    }
                                    break;
                                case 4:
                                    i3 = ((i40 / 3) + (i36 / 2)) & 1;
                                    if (i3 == 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        zD = !zD;
                                    }
                                    break;
                                case 5:
                                    int i41 = i36 * i40;
                                    i3 = (i41 % 3) + (i41 & 1);
                                    if (i3 == 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        zD = !zD;
                                    }
                                    break;
                                case 6:
                                    int i42 = i36 * i40;
                                    i4 = i42 & 1;
                                    i5 = i42 % 3;
                                    i2 = i5 + i4;
                                    i3 = i2 & 1;
                                    if (i3 == 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        zD = !zD;
                                    }
                                    break;
                                case 7:
                                    i5 = (i36 * i40) % 3;
                                    i4 = (i36 + i40) & 1;
                                    i2 = i5 + i4;
                                    i3 = i2 & 1;
                                    if (i3 == 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        zD = !zD;
                                    }
                                    break;
                                default:
                                    throw new IllegalArgumentException("Invalid mask pattern: ".concat(String.valueOf(i)));
                            }
                        }
                        bVar.c(i40, i36, zD);
                    }
                }
                i36 += i38;
            }
            i38 = -i38;
            i36 += i38;
            i35 -= 2;
        }
        if (i37 == aVar.b) {
            return;
        }
        throw new WriterException("Not all bits consumed: " + i37 + '/' + aVar.b);
    }

    public static int b(int i, int i2) {
        if (i2 == 0) {
            throw new IllegalArgumentException("0 polynomial");
        }
        int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i2);
        int i3 = 32 - iNumberOfLeadingZeros;
        int iNumberOfLeadingZeros2 = i << (31 - iNumberOfLeadingZeros);
        while (32 - Integer.numberOfLeadingZeros(iNumberOfLeadingZeros2) >= i3) {
            iNumberOfLeadingZeros2 ^= i2 << ((32 - Integer.numberOfLeadingZeros(iNumberOfLeadingZeros2)) - i3);
        }
        return iNumberOfLeadingZeros2;
    }

    public static void c(int i, int i2, b bVar) throws WriterException {
        for (int i3 = 0; i3 < 8; i3++) {
            int i4 = i + i3;
            if (!f(bVar.a(i4, i2))) {
                throw new WriterException();
            }
            bVar.b(i4, i2, 0);
        }
    }

    public static void d(int i, int i2, b bVar) {
        for (int i3 = 0; i3 < 7; i3++) {
            int[] iArr = a[i3];
            for (int i4 = 0; i4 < 7; i4++) {
                bVar.b(i + i4, i2 + i3, iArr[i4]);
            }
        }
    }

    public static void e(int i, int i2, b bVar) throws WriterException {
        for (int i3 = 0; i3 < 7; i3++) {
            int i4 = i2 + i3;
            if (!f(bVar.a(i, i4))) {
                throw new WriterException();
            }
            bVar.b(i, i4, 0);
        }
    }

    public static boolean f(int i) {
        return i == -1;
    }
}
