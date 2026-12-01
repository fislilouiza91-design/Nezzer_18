package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.taobao.tao.util.OssImageUrlStrategy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class Code128Writer extends m {

    public enum CType {
        UNCODABLE,
        ONE_DIGIT,
        TWO_DIGITS,
        FNC_1
    }

    public static CType e(int i12, String str) {
        int length = str.length();
        if (i12 >= length) {
            return CType.UNCODABLE;
        }
        char cCharAt = str.charAt(i12);
        if (cCharAt == 241) {
            return CType.FNC_1;
        }
        if (cCharAt < '0' || cCharAt > '9') {
            return CType.UNCODABLE;
        }
        int i13 = i12 + 1;
        if (i13 >= length) {
            return CType.ONE_DIGIT;
        }
        char cCharAt2 = str.charAt(i13);
        return (cCharAt2 < '0' || cCharAt2 > '9') ? CType.ONE_DIGIT : CType.TWO_DIGITS;
    }

    @Override // com.google.zxing.oned.m, com.google.zxing.j
    public final hl1.b a(String str, BarcodeFormat barcodeFormat, int i12, int i13, Map<EncodeHintType, ?> map) throws WriterException {
        if (barcodeFormat == BarcodeFormat.CODE_128) {
            return super.a(str, barcodeFormat, 200, 200, map);
        }
        throw new IllegalArgumentException("Can only encode CODE_128, but got ".concat(String.valueOf(barcodeFormat)));
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0112 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x0038 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0097  */
    /* JADX WARN: Code duplicated, block: B:62:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x00c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x00f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x00fa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:82:0x0102  */
    /* JADX WARN: Code duplicated, block: B:83:0x0105  */
    @Override // com.google.zxing.oned.m
    public final boolean[] c(String str) {
        int i12;
        CType cTypeE;
        char cCharAt;
        int i13;
        char cCharAt2;
        int length = str.length();
        if (length <= 0 || length > 80) {
            throw new IllegalArgumentException("Contents length should be between 1 and 80 characters, but got ".concat(String.valueOf(length)));
        }
        for (int i14 = 0; i14 < length; i14++) {
            char cCharAt3 = str.charAt(i14);
            switch (cCharAt3) {
                case 241:
                case 242:
                case 243:
                case 244:
                    break;
                default:
                    if (cCharAt3 > 127) {
                        throw new IllegalArgumentException("Bad character in input: ".concat(String.valueOf(cCharAt3)));
                    }
                    break;
                    break;
            }
        }
        ArrayList<int[]> arrayList = new ArrayList();
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 1;
        while (true) {
            int[][] iArr = c.f46647a;
            if (i15 >= length) {
                arrayList.add(iArr[i16 % 103]);
                arrayList.add(iArr[106]);
                int i19 = 0;
                for (int[] iArr2 : arrayList) {
                    for (int i22 : iArr2) {
                        i19 += i22;
                    }
                }
                boolean[] zArr = new boolean[i19];
                Iterator it = arrayList.iterator();
                int iB = 0;
                while (it.hasNext()) {
                    iB += m.b(zArr, iB, (int[]) it.next(), true);
                }
                return zArr;
            }
            CType cTypeE2 = e(i15, str);
            CType cType = CType.ONE_DIGIT;
            int iCharAt = 96;
            if (cTypeE2 == cType) {
                i12 = 100;
            } else {
                CType cType2 = CType.UNCODABLE;
                if (cTypeE2 == cType2) {
                    i12 = (i15 >= str.length() || ((cCharAt = str.charAt(i15)) >= ' ' && (i17 != 101 || cCharAt >= '`'))) ? 100 : 101;
                } else {
                    i12 = 99;
                    if (i17 != 99) {
                        if (i17 == 100) {
                            CType cType3 = CType.FNC_1;
                            if (cTypeE2 != cType3 && (cTypeE = e(i15 + 2, str)) != cType2 && cTypeE != cType) {
                                if (cTypeE != cType3) {
                                    int i23 = i15 + 4;
                                    while (true) {
                                        CType cTypeE3 = e(i23, str);
                                        if (cTypeE3 == CType.TWO_DIGITS) {
                                            i23 += 2;
                                        } else if (cTypeE3 != CType.ONE_DIGIT) {
                                            i12 = 99;
                                        }
                                    }
                                } else if (e(i15 + 3, str) == CType.TWO_DIGITS) {
                                    i12 = 99;
                                }
                            }
                            i12 = 100;
                        } else {
                            if (cTypeE2 == CType.FNC_1) {
                                cTypeE2 = e(i15 + 1, str);
                            }
                            if (cTypeE2 == CType.TWO_DIGITS) {
                                i12 = 99;
                            } else {
                                i12 = 100;
                            }
                        }
                    }
                }
                if (i12 == i17) {
                    switch (str.charAt(i15)) {
                        case 241:
                            iCharAt = 102;
                            break;
                        case 242:
                            iCharAt = 97;
                            break;
                        case 243:
                            break;
                        case 244:
                            if (i17 == 101) {
                                iCharAt = 101;
                            } else {
                                iCharAt = 100;
                            }
                            break;
                        default:
                            if (i17 != 100) {
                                iCharAt = str.charAt(i15) - ' ';
                            } else if (i17 != 101) {
                                iCharAt = Integer.parseInt(str.substring(i15, i15 + 2));
                                i15++;
                            } else {
                                cCharAt2 = str.charAt(i15);
                                iCharAt = cCharAt2 - ' ';
                                if (iCharAt < 0) {
                                    iCharAt = cCharAt2 + OssImageUrlStrategy.FIRST_LEVEL_CONCAT;
                                }
                            }
                            break;
                    }
                    i15++;
                } else {
                    if (i17 == 0) {
                        i13 = i12;
                    } else if (i12 != 100) {
                        i13 = 104;
                    } else if (i12 != 101) {
                        i13 = 105;
                    } else {
                        i13 = 103;
                    }
                    iCharAt = i13;
                    i17 = i12;
                }
                arrayList.add(iArr[iCharAt]);
                i16 += iCharAt * i18;
                if (i15 != 0) {
                    i18++;
                }
            }
            if (i12 == i17) {
                switch (str.charAt(i15)) {
                    case 241:
                        iCharAt = 102;
                        break;
                    case 242:
                        iCharAt = 97;
                        break;
                    case 243:
                        break;
                    case 244:
                        if (i17 == 101) {
                            iCharAt = 101;
                        } else {
                            iCharAt = 100;
                        }
                        break;
                    default:
                        if (i17 != 100) {
                            iCharAt = str.charAt(i15) - ' ';
                        } else if (i17 != 101) {
                            iCharAt = Integer.parseInt(str.substring(i15, i15 + 2));
                            i15++;
                        } else {
                            cCharAt2 = str.charAt(i15);
                            iCharAt = cCharAt2 - ' ';
                            if (iCharAt < 0) {
                                iCharAt = cCharAt2 + OssImageUrlStrategy.FIRST_LEVEL_CONCAT;
                            }
                        }
                        break;
                }
                i15++;
            } else {
                if (i17 == 0) {
                    i13 = i12;
                } else if (i12 != 100) {
                    i13 = 104;
                } else if (i12 != 101) {
                    i13 = 105;
                } else {
                    i13 = 103;
                }
                iCharAt = i13;
                i17 = i12;
            }
            arrayList.add(iArr[iCharAt]);
            i16 += iCharAt * i18;
            if (i15 != 0) {
                i18++;
            }
        }
    }
}
