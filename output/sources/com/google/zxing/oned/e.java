package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.taobao.ju.track.csv.CsvReader;
import com.taobao.tao.util.OssImageUrlStrategy;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e extends m {
    public static void e(int[] iArr, int i12) {
        for (int i13 = 0; i13 < 9; i13++) {
            int i14 = 1;
            if (((1 << (8 - i13)) & i12) != 0) {
                i14 = 2;
            }
            iArr[i13] = i14;
        }
    }

    @Override // com.google.zxing.oned.m, com.google.zxing.j
    public final hl1.b a(String str, BarcodeFormat barcodeFormat, int i12, int i13, Map<EncodeHintType, ?> map) throws WriterException {
        if (barcodeFormat == BarcodeFormat.CODE_39) {
            return super.a(str, barcodeFormat, 200, 200, map);
        }
        throw new IllegalArgumentException("Can only encode CODE_39, but got ".concat(String.valueOf(barcodeFormat)));
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00ee  */
    @Override // com.google.zxing.oned.m
    public final boolean[] c(String str) {
        int[] iArr;
        int length = str.length();
        if (length > 80) {
            throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got ".concat(String.valueOf(length)));
        }
        for (int i12 = 0; i12 < length; i12++) {
            if ("0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(str.charAt(i12)) < 0) {
                int length2 = str.length();
                StringBuilder sb2 = new StringBuilder();
                for (int i13 = 0; i13 < length2; i13++) {
                    char cCharAt = str.charAt(i13);
                    if (cCharAt == 0) {
                        sb2.append("%U");
                    } else if (cCharAt == ' ') {
                        sb2.append(cCharAt);
                    } else if (cCharAt == '@') {
                        sb2.append("%V");
                    } else if (cCharAt == '`') {
                        sb2.append("%W");
                    } else if (cCharAt == '-' || cCharAt == '.') {
                        sb2.append(cCharAt);
                    } else if (cCharAt <= 26) {
                        sb2.append('$');
                        sb2.append((char) (cCharAt + OssImageUrlStrategy.FIRST_LEVEL_CONCAT));
                    } else if (cCharAt < ' ') {
                        sb2.append('%');
                        sb2.append((char) (cCharAt + '&'));
                    } else if (cCharAt <= ',' || cCharAt == '/' || cCharAt == ':') {
                        sb2.append('/');
                        sb2.append((char) (cCharAt + ' '));
                    } else if (cCharAt <= '9') {
                        sb2.append(cCharAt);
                    } else if (cCharAt <= '?') {
                        sb2.append('%');
                        sb2.append((char) (cCharAt + CsvReader.Letters.VERTICAL_TAB));
                    } else if (cCharAt <= 'Z') {
                        sb2.append(cCharAt);
                    } else if (cCharAt <= '_') {
                        sb2.append('%');
                        sb2.append((char) (cCharAt - 16));
                    } else if (cCharAt <= 'z') {
                        sb2.append('+');
                        sb2.append((char) (cCharAt - ' '));
                    } else {
                        if (cCharAt > 127) {
                            throw new IllegalArgumentException("Requested content contains a non-encodable character: '" + str.charAt(i13) + "'");
                        }
                        sb2.append('%');
                        sb2.append((char) (cCharAt - '+'));
                    }
                }
                str = sb2.toString();
                length = str.length();
                if (length <= 80) {
                    break;
                }
                throw new IllegalArgumentException(androidx.core.os.l.c(length, "Requested contents should be less than 80 digits long, but got ", " (extended full ASCII mode)"));
            }
        }
        int[] iArr2 = new int[9];
        int i14 = length + 25;
        int i15 = 0;
        while (true) {
            iArr = d.f46648a;
            if (i15 >= length) {
                break;
            }
            e(iArr2, iArr["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(str.charAt(i15))]);
            for (int i16 = 0; i16 < 9; i16++) {
                i14 += iArr2[i16];
            }
            i15++;
        }
        boolean[] zArr = new boolean[i14];
        e(iArr2, 148);
        int iB = m.b(zArr, 0, iArr2, true);
        int[] iArr3 = {1};
        int iB2 = m.b(zArr, iB, iArr3, false) + iB;
        for (int i17 = 0; i17 < length; i17++) {
            e(iArr2, iArr["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(str.charAt(i17))]);
            int iB3 = m.b(zArr, iB2, iArr2, true) + iB2;
            iB2 = m.b(zArr, iB3, iArr3, false) + iB3;
        }
        e(iArr2, 148);
        m.b(zArr, iB2, iArr2, true);
        return zArr;
    }
}
