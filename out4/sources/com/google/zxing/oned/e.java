package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e extends m {
    public static void e(int[] iArr, int i) {
        for (int i2 = 0; i2 < 9; i2++) {
            int i3 = 1;
            if (((1 << (8 - i2)) & i) != 0) {
                i3 = 2;
            }
            iArr[i2] = i3;
        }
    }

    @Override // com.google.zxing.oned.m, com.google.zxing.j
    public final hl1.b a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<EncodeHintType, ?> map) throws WriterException {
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
        for (int i = 0; i < length; i++) {
            if ("0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(str.charAt(i)) < 0) {
                int length2 = str.length();
                StringBuilder sb = new StringBuilder();
                for (int i2 = 0; i2 < length2; i2++) {
                    char cCharAt = str.charAt(i2);
                    if (cCharAt == 0) {
                        sb.append("%U");
                    } else if (cCharAt == ' ') {
                        sb.append(cCharAt);
                    } else if (cCharAt == '@') {
                        sb.append("%V");
                    } else if (cCharAt == '`') {
                        sb.append("%W");
                    } else if (cCharAt == '-' || cCharAt == '.') {
                        sb.append(cCharAt);
                    } else if (cCharAt <= 26) {
                        sb.append('$');
                        sb.append((char) (cCharAt + '@'));
                    } else if (cCharAt < ' ') {
                        sb.append('%');
                        sb.append((char) (cCharAt + '&'));
                    } else if (cCharAt <= ',' || cCharAt == '/' || cCharAt == ':') {
                        sb.append('/');
                        sb.append((char) (cCharAt + ' '));
                    } else if (cCharAt <= '9') {
                        sb.append(cCharAt);
                    } else if (cCharAt <= '?') {
                        sb.append('%');
                        sb.append((char) (cCharAt + 11));
                    } else if (cCharAt <= 'Z') {
                        sb.append(cCharAt);
                    } else if (cCharAt <= '_') {
                        sb.append('%');
                        sb.append((char) (cCharAt - 16));
                    } else if (cCharAt <= 'z') {
                        sb.append('+');
                        sb.append((char) (cCharAt - ' '));
                    } else {
                        if (cCharAt > 127) {
                            throw new IllegalArgumentException("Requested content contains a non-encodable character: '" + str.charAt(i2) + "'");
                        }
                        sb.append('%');
                        sb.append((char) (cCharAt - '+'));
                    }
                }
                str = sb.toString();
                length = str.length();
                if (length <= 80) {
                    break;
                }
                throw new IllegalArgumentException(androidx.core.os.l.c(length, "Requested contents should be less than 80 digits long, but got ", " (extended full ASCII mode)"));
            }
        }
        int[] iArr2 = new int[9];
        int i3 = length + 25;
        int i4 = 0;
        while (true) {
            iArr = d.a;
            if (i4 >= length) {
                break;
            }
            e(iArr2, iArr["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(str.charAt(i4))]);
            for (int i5 = 0; i5 < 9; i5++) {
                i3 += iArr2[i5];
            }
            i4++;
        }
        boolean[] zArr = new boolean[i3];
        e(iArr2, 148);
        int iB = m.b(zArr, 0, iArr2, true);
        int[] iArr3 = {1};
        int iB2 = m.b(zArr, iB, iArr3, false) + iB;
        for (int i6 = 0; i6 < length; i6++) {
            e(iArr2, iArr["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(str.charAt(i6))]);
            int iB3 = m.b(zArr, iB2, iArr2, true) + iB2;
            iB2 = m.b(zArr, iB3, iArr3, false) + iB3;
        }
        e(iArr2, 148);
        m.b(zArr, iB2, iArr2, true);
        return zArr;
    }
}
