package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.taobao.downloader.util.DownloadErrorCode;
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

    public static CType e(int i, String str) {
        int length = str.length();
        if (i >= length) {
            return CType.UNCODABLE;
        }
        char cCharAt = str.charAt(i);
        if (cCharAt == 241) {
            return CType.FNC_1;
        }
        if (cCharAt < '0' || cCharAt > '9') {
            return CType.UNCODABLE;
        }
        int i2 = i + 1;
        if (i2 >= length) {
            return CType.ONE_DIGIT;
        }
        char cCharAt2 = str.charAt(i2);
        return (cCharAt2 < '0' || cCharAt2 > '9') ? CType.ONE_DIGIT : CType.TWO_DIGITS;
    }

    @Override // com.google.zxing.oned.m, com.google.zxing.j
    public final hl1.b a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<EncodeHintType, ?> map) throws WriterException {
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
        int i;
        CType cTypeE;
        char cCharAt;
        int i2;
        char cCharAt2;
        int length = str.length();
        if (length <= 0 || length > 80) {
            throw new IllegalArgumentException("Contents length should be between 1 and 80 characters, but got ".concat(String.valueOf(length)));
        }
        for (int i3 = 0; i3 < length; i3++) {
            char cCharAt3 = str.charAt(i3);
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
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 1;
        while (true) {
            int[][] iArr = c.a;
            if (i4 >= length) {
                arrayList.add(iArr[i5 % 103]);
                arrayList.add(iArr[106]);
                int i8 = 0;
                for (int[] iArr2 : arrayList) {
                    for (int i9 : iArr2) {
                        i8 += i9;
                    }
                }
                boolean[] zArr = new boolean[i8];
                Iterator it = arrayList.iterator();
                int iB = 0;
                while (it.hasNext()) {
                    iB += m.b(zArr, iB, (int[]) it.next(), true);
                }
                return zArr;
            }
            CType cTypeE2 = e(i4, str);
            CType cType = CType.ONE_DIGIT;
            int iCharAt = 96;
            if (cTypeE2 == cType) {
                i = 100;
            } else {
                CType cType2 = CType.UNCODABLE;
                if (cTypeE2 == cType2) {
                    i = (i4 >= str.length() || ((cCharAt = str.charAt(i4)) >= ' ' && (i6 != 101 || cCharAt >= '`'))) ? 100 : 101;
                } else {
                    i = 99;
                    if (i6 != 99) {
                        if (i6 == 100) {
                            CType cType3 = CType.FNC_1;
                            if (cTypeE2 != cType3 && (cTypeE = e(i4 + 2, str)) != cType2 && cTypeE != cType) {
                                if (cTypeE != cType3) {
                                    int i10 = i4 + 4;
                                    while (true) {
                                        CType cTypeE3 = e(i10, str);
                                        if (cTypeE3 == CType.TWO_DIGITS) {
                                            i10 += 2;
                                        } else if (cTypeE3 != CType.ONE_DIGIT) {
                                            i = 99;
                                        }
                                    }
                                } else if (e(i4 + 3, str) == CType.TWO_DIGITS) {
                                    i = 99;
                                }
                            }
                            i = 100;
                        } else {
                            if (cTypeE2 == CType.FNC_1) {
                                cTypeE2 = e(i4 + 1, str);
                            }
                            if (cTypeE2 == CType.TWO_DIGITS) {
                                i = 99;
                            } else {
                                i = 100;
                            }
                        }
                    }
                }
                if (i == i6) {
                    switch (str.charAt(i4)) {
                        case 241:
                            iCharAt = 102;
                            break;
                        case 242:
                            iCharAt = 97;
                            break;
                        case 243:
                            break;
                        case 244:
                            if (i6 == 101) {
                                iCharAt = 101;
                            } else {
                                iCharAt = 100;
                            }
                            break;
                        default:
                            if (i6 != 100) {
                                iCharAt = str.charAt(i4) - ' ';
                            } else if (i6 != 101) {
                                iCharAt = Integer.parseInt(str.substring(i4, i4 + 2));
                                i4++;
                            } else {
                                cCharAt2 = str.charAt(i4);
                                iCharAt = cCharAt2 - ' ';
                                if (iCharAt < 0) {
                                    iCharAt = cCharAt2 + '@';
                                }
                            }
                            break;
                    }
                    i4++;
                } else {
                    if (i6 == 0) {
                        i2 = i;
                    } else if (i != 100) {
                        i2 = 104;
                    } else if (i != 101) {
                        i2 = DownloadErrorCode.MV_CANTWRITE;
                    } else {
                        i2 = 103;
                    }
                    iCharAt = i2;
                    i6 = i;
                }
                arrayList.add(iArr[iCharAt]);
                i5 += iCharAt * i7;
                if (i4 != 0) {
                    i7++;
                }
            }
            if (i == i6) {
                switch (str.charAt(i4)) {
                    case 241:
                        iCharAt = 102;
                        break;
                    case 242:
                        iCharAt = 97;
                        break;
                    case 243:
                        break;
                    case 244:
                        if (i6 == 101) {
                            iCharAt = 101;
                        } else {
                            iCharAt = 100;
                        }
                        break;
                    default:
                        if (i6 != 100) {
                            iCharAt = str.charAt(i4) - ' ';
                        } else if (i6 != 101) {
                            iCharAt = Integer.parseInt(str.substring(i4, i4 + 2));
                            i4++;
                        } else {
                            cCharAt2 = str.charAt(i4);
                            iCharAt = cCharAt2 - ' ';
                            if (iCharAt < 0) {
                                iCharAt = cCharAt2 + '@';
                            }
                        }
                        break;
                }
                i4++;
            } else {
                if (i6 == 0) {
                    i2 = i;
                } else if (i != 100) {
                    i2 = 104;
                } else if (i != 101) {
                    i2 = DownloadErrorCode.MV_CANTWRITE;
                } else {
                    i2 = 103;
                }
                iCharAt = i2;
                i6 = i;
            }
            arrayList.add(iArr[iCharAt]);
            i5 += iCharAt * i7;
            if (i4 != 0) {
                i7++;
            }
        }
    }
}
