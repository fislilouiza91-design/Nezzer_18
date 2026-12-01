package ol1;

import com.alibaba.wireless.security.SecExceptionCode;
import com.google.zxing.WriterException;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.f;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[][] f64918a = {new int[]{1, 1, 1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1, 1, 1}};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[][] f64919b = {new int[]{1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 0, 1, 0, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1}};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[][] f64920c = {new int[]{-1, -1, -1, -1, -1, -1, -1}, new int[]{6, 18, -1, -1, -1, -1, -1}, new int[]{6, 22, -1, -1, -1, -1, -1}, new int[]{6, 26, -1, -1, -1, -1, -1}, new int[]{6, 30, -1, -1, -1, -1, -1}, new int[]{6, 34, -1, -1, -1, -1, -1}, new int[]{6, 22, 38, -1, -1, -1, -1}, new int[]{6, 24, 42, -1, -1, -1, -1}, new int[]{6, 26, 46, -1, -1, -1, -1}, new int[]{6, 28, 50, -1, -1, -1, -1}, new int[]{6, 30, 54, -1, -1, -1, -1}, new int[]{6, 32, 58, -1, -1, -1, -1}, new int[]{6, 34, 62, -1, -1, -1, -1}, new int[]{6, 26, 46, 66, -1, -1, -1}, new int[]{6, 26, 48, 70, -1, -1, -1}, new int[]{6, 26, 50, 74, -1, -1, -1}, new int[]{6, 30, 54, 78, -1, -1, -1}, new int[]{6, 30, 56, 82, -1, -1, -1}, new int[]{6, 30, 58, 86, -1, -1, -1}, new int[]{6, 34, 62, 90, -1, -1, -1}, new int[]{6, 28, 50, 72, 94, -1, -1}, new int[]{6, 26, 50, 74, 98, -1, -1}, new int[]{6, 30, 54, 78, 102, -1, -1}, new int[]{6, 28, 54, 80, 106, -1, -1}, new int[]{6, 32, 58, 84, 110, -1, -1}, new int[]{6, 30, 58, 86, 114, -1, -1}, new int[]{6, 34, 62, 90, 118, -1, -1}, new int[]{6, 26, 50, 74, 98, 122, -1}, new int[]{6, 30, 54, 78, 102, SecExceptionCode.SEC_ERROR_INIT_TARGET_FILE_ERROR, -1}, new int[]{6, 26, 52, 78, 104, 130, -1}, new int[]{6, 30, 56, 82, 108, 134, -1}, new int[]{6, 34, 60, 86, 112, SecExceptionCode.SEC_ERROR_INIT_PLUGIN_CLASS_ERROR, -1}, new int[]{6, 30, 58, 86, 114, SecExceptionCode.SEC_ERROR_INIT_PLUGIN_MERGED_MIDDLE_TIER_ERROR, -1}, new int[]{6, 34, 62, 90, 118, 146, -1}, new int[]{6, 30, 54, 78, 102, SecExceptionCode.SEC_ERROR_INIT_TARGET_FILE_ERROR, 150}, new int[]{6, 24, 50, 76, 102, 128, 154}, new int[]{6, 28, 54, 80, 106, 132, 158}, new int[]{6, 32, 58, 84, 110, SecExceptionCode.SEC_ERROR_INIT_LOAD_REQUIREMENT_ERROR, 162}, new int[]{6, 26, 54, 82, 110, SecExceptionCode.SEC_ERROR_INIT_PLUGIN_CLASS_ERROR, 166}, new int[]{6, 30, 58, 86, 114, SecExceptionCode.SEC_ERROR_INIT_PLUGIN_MERGED_MIDDLE_TIER_ERROR, 170}};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[][] f64921d = {new int[]{8, 0}, new int[]{8, 1}, new int[]{8, 2}, new int[]{8, 3}, new int[]{8, 4}, new int[]{8, 5}, new int[]{8, 7}, new int[]{8, 8}, new int[]{7, 8}, new int[]{5, 8}, new int[]{4, 8}, new int[]{3, 8}, new int[]{2, 8}, new int[]{1, 8}, new int[]{0, 8}};

    /* JADX WARN: Code duplicated, block: B:103:0x0215  */
    /* JADX WARN: Code duplicated, block: B:104:0x0217  */
    /* JADX WARN: Code duplicated, block: B:106:0x021a  */
    public static void a(hl1.a aVar, ErrorCorrectionLevel errorCorrectionLevel, f fVar, int i12, b bVar) throws WriterException {
        char c12;
        char c13;
        boolean zD;
        int i13;
        int i14;
        int i15;
        int i16;
        boolean z12;
        for (byte[] bArr : bVar.f64913a) {
            Arrays.fill(bArr, (byte) -1);
        }
        int length = f64918a[0].length;
        d(0, 0, bVar);
        int i17 = bVar.f64914b;
        int i18 = i17 - length;
        d(i18, 0, bVar);
        d(0, i18, bVar);
        c(0, 7, bVar);
        int i19 = i17 - 8;
        c(i19, 7, bVar);
        c(0, i19, bVar);
        e(7, 0, bVar);
        int i22 = bVar.f64915c;
        int i23 = i22 - 8;
        e(i23, 0, bVar);
        int i24 = i22 - 7;
        e(7, i24, bVar);
        if (bVar.a(8, i23) == 0) {
            throw new WriterException();
        }
        bVar.b(8, i23, 1);
        int i25 = fVar.f46675a;
        int i26 = 5;
        if (i25 < 2) {
            c12 = 0;
            c13 = 1;
        } else {
            int[] iArr = f64920c[i25 - 1];
            c12 = 0;
            int length2 = iArr.length;
            int i27 = 0;
            c13 = 1;
            while (i27 < length2) {
                int i28 = iArr[i27];
                if (i28 >= 0) {
                    int length3 = iArr.length;
                    int i29 = 0;
                    while (i29 < length3) {
                        int i32 = iArr[i29];
                        if (i32 >= 0 && f(bVar.a(i32, i28))) {
                            int i33 = i32 - 2;
                            int i34 = i28 - 2;
                            int i35 = 0;
                            while (i35 < i26) {
                                int[] iArr2 = f64919b[i35];
                                int i36 = i35;
                                int i37 = 0;
                                while (i37 < i26) {
                                    int i38 = i37;
                                    bVar.b(i33 + i37, i34 + i36, iArr2[i38]);
                                    i37 = i38 + 1;
                                    i17 = i17;
                                    i26 = 5;
                                }
                                i35 = i36 + 1;
                                i26 = 5;
                            }
                        }
                        i29++;
                        i17 = i17;
                        i26 = 5;
                    }
                }
                i27++;
                i17 = i17;
                i26 = 5;
            }
        }
        int i39 = i17;
        int i42 = 8;
        while (i42 < i19) {
            int i43 = i42 + 1;
            int i44 = i43 % 2;
            if (f(bVar.a(i42, 6))) {
                bVar.b(i42, 6, i44);
            }
            if (f(bVar.a(6, i42))) {
                bVar.b(6, i42, i44);
            }
            i42 = i43;
        }
        hl1.a aVar2 = new hl1.a();
        if (i12 < 0 || i12 >= 8) {
            throw new WriterException("Invalid mask pattern");
        }
        int bits = (errorCorrectionLevel.getBits() << 3) | i12;
        aVar2.b(bits, 5);
        aVar2.b(b(bits, 1335), 10);
        hl1.a aVar3 = new hl1.a();
        aVar3.b(21522, 15);
        if (aVar2.f55073b != aVar3.f55073b) {
            throw new IllegalArgumentException("Sizes don't match");
        }
        int i45 = 0;
        while (true) {
            int[] iArr3 = aVar2.f55072a;
            if (i45 >= iArr3.length) {
                break;
            }
            iArr3[i45] = iArr3[i45] ^ aVar3.f55072a[i45];
            i45++;
        }
        if (aVar2.f55073b != 15) {
            throw new WriterException("should not happen but we got: " + aVar2.f55073b);
        }
        int i46 = 0;
        while (true) {
            int i47 = aVar2.f55073b;
            if (i46 >= i47) {
                break;
            }
            boolean zD2 = aVar2.d((i47 - 1) - i46);
            int[] iArr4 = f64921d[i46];
            bVar.c(iArr4[c12], iArr4[c13], zD2);
            if (i46 < 8) {
                bVar.c((i39 - i46) - 1, 8, zD2);
            } else {
                bVar.c(8, (i46 - 8) + i24, zD2);
            }
            i46++;
        }
        if (i25 >= 7) {
            hl1.a aVar4 = new hl1.a();
            aVar4.b(i25, 6);
            aVar4.b(b(i25, 7973), 12);
            if (aVar4.f55073b != 18) {
                throw new WriterException("should not happen but we got: " + aVar4.f55073b);
            }
            int i48 = 17;
            for (int i49 = 0; i49 < 6; i49++) {
                for (int i51 = 0; i51 < 3; i51++) {
                    boolean zD3 = aVar4.d(i48);
                    i48--;
                    int i52 = (i22 - 11) + i51;
                    bVar.c(i49, i52, zD3);
                    bVar.c(i52, i49, zD3);
                }
            }
        }
        int i53 = i39 - 1;
        int i54 = i22 - 1;
        int i55 = 0;
        int i56 = -1;
        while (i53 > 0) {
            if (i53 == 6) {
                i53--;
            }
            while (i54 >= 0 && i54 < i22) {
                for (int i57 = 0; i57 < 2; i57++) {
                    int i58 = i53 - i57;
                    if (f(bVar.a(i58, i54))) {
                        if (i55 < aVar.f55073b) {
                            zD = aVar.d(i55);
                            i55++;
                        } else {
                            zD = false;
                        }
                        if (i12 != -1) {
                            switch (i12) {
                                case 0:
                                    i13 = i54 + i58;
                                    i14 = i13 & 1;
                                    if (i14 == 0) {
                                        z12 = true;
                                    } else {
                                        z12 = false;
                                    }
                                    if (z12) {
                                        zD = !zD;
                                    }
                                    break;
                                case 1:
                                    i14 = i54 & 1;
                                    if (i14 == 0) {
                                        z12 = true;
                                    } else {
                                        z12 = false;
                                    }
                                    if (z12) {
                                        zD = !zD;
                                    }
                                    break;
                                case 2:
                                    i14 = i58 % 3;
                                    if (i14 == 0) {
                                        z12 = true;
                                    } else {
                                        z12 = false;
                                    }
                                    if (z12) {
                                        zD = !zD;
                                    }
                                    break;
                                case 3:
                                    i14 = (i54 + i58) % 3;
                                    if (i14 == 0) {
                                        z12 = true;
                                    } else {
                                        z12 = false;
                                    }
                                    if (z12) {
                                        zD = !zD;
                                    }
                                    break;
                                case 4:
                                    i14 = ((i58 / 3) + (i54 / 2)) & 1;
                                    if (i14 == 0) {
                                        z12 = true;
                                    } else {
                                        z12 = false;
                                    }
                                    if (z12) {
                                        zD = !zD;
                                    }
                                    break;
                                case 5:
                                    int i59 = i54 * i58;
                                    i14 = (i59 % 3) + (i59 & 1);
                                    if (i14 == 0) {
                                        z12 = true;
                                    } else {
                                        z12 = false;
                                    }
                                    if (z12) {
                                        zD = !zD;
                                    }
                                    break;
                                case 6:
                                    int i60 = i54 * i58;
                                    i15 = i60 & 1;
                                    i16 = i60 % 3;
                                    i13 = i16 + i15;
                                    i14 = i13 & 1;
                                    if (i14 == 0) {
                                        z12 = true;
                                    } else {
                                        z12 = false;
                                    }
                                    if (z12) {
                                        zD = !zD;
                                    }
                                    break;
                                case 7:
                                    i16 = (i54 * i58) % 3;
                                    i15 = (i54 + i58) & 1;
                                    i13 = i16 + i15;
                                    i14 = i13 & 1;
                                    if (i14 == 0) {
                                        z12 = true;
                                    } else {
                                        z12 = false;
                                    }
                                    if (z12) {
                                        zD = !zD;
                                    }
                                    break;
                                default:
                                    throw new IllegalArgumentException("Invalid mask pattern: ".concat(String.valueOf(i12)));
                            }
                        }
                        bVar.c(i58, i54, zD);
                    }
                }
                i54 += i56;
            }
            i56 = -i56;
            i54 += i56;
            i53 -= 2;
        }
        if (i55 == aVar.f55073b) {
            return;
        }
        throw new WriterException("Not all bits consumed: " + i55 + '/' + aVar.f55073b);
    }

    public static int b(int i12, int i13) {
        if (i13 == 0) {
            throw new IllegalArgumentException("0 polynomial");
        }
        int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i13);
        int i14 = 32 - iNumberOfLeadingZeros;
        int iNumberOfLeadingZeros2 = i12 << (31 - iNumberOfLeadingZeros);
        while (32 - Integer.numberOfLeadingZeros(iNumberOfLeadingZeros2) >= i14) {
            iNumberOfLeadingZeros2 ^= i13 << ((32 - Integer.numberOfLeadingZeros(iNumberOfLeadingZeros2)) - i14);
        }
        return iNumberOfLeadingZeros2;
    }

    public static void c(int i12, int i13, b bVar) throws WriterException {
        for (int i14 = 0; i14 < 8; i14++) {
            int i15 = i12 + i14;
            if (!f(bVar.a(i15, i13))) {
                throw new WriterException();
            }
            bVar.b(i15, i13, 0);
        }
    }

    public static void d(int i12, int i13, b bVar) {
        for (int i14 = 0; i14 < 7; i14++) {
            int[] iArr = f64918a[i14];
            for (int i15 = 0; i15 < 7; i15++) {
                bVar.b(i12 + i15, i13 + i14, iArr[i15]);
            }
        }
    }

    public static void e(int i12, int i13, b bVar) throws WriterException {
        for (int i14 = 0; i14 < 7; i14++) {
            int i15 = i13 + i14;
            if (!f(bVar.a(i12, i15))) {
                throw new WriterException();
            }
            bVar.b(i12, i15, 0);
        }
    }

    public static boolean f(int i12) {
        return i12 == -1;
    }
}
