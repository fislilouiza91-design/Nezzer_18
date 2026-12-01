package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.WriterException;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i extends p {
    @Override // com.google.zxing.oned.m, com.google.zxing.j
    public final hl1.b a(String str, BarcodeFormat barcodeFormat, int i12, int i13, Map<EncodeHintType, ?> map) throws WriterException {
        if (barcodeFormat == BarcodeFormat.EAN_13) {
            return super.a(str, barcodeFormat, 200, 200, map);
        }
        throw new IllegalArgumentException("Can only encode EAN_13, but got ".concat(String.valueOf(barcodeFormat)));
    }

    @Override // com.google.zxing.oned.m
    public final boolean[] c(String str) {
        int length = str.length();
        if (length == 12) {
            try {
                str = str + o.b(str);
            } catch (FormatException e12) {
                throw new IllegalArgumentException(e12);
            }
        } else {
            if (length != 13) {
                throw new IllegalArgumentException("Requested contents should be 12 or 13 digits long, but got ".concat(String.valueOf(length)));
            }
            try {
                if (!o.a(str)) {
                    throw new IllegalArgumentException("Contents do not pass checksum");
                }
            } catch (FormatException unused) {
                throw new IllegalArgumentException("Illegal contents");
            }
        }
        int i12 = h.f46650f[Character.digit(str.charAt(0), 10)];
        boolean[] zArr = new boolean[95];
        int iB = m.b(zArr, 0, o.f46655a, true);
        for (int i13 = 1; i13 <= 6; i13++) {
            int iDigit = Character.digit(str.charAt(i13), 10);
            if (((i12 >> (6 - i13)) & 1) == 1) {
                iDigit += 10;
            }
            iB += m.b(zArr, iB, o.f46659e[iDigit], false);
        }
        int iB2 = m.b(zArr, iB, o.f46656b, false) + iB;
        for (int i14 = 7; i14 <= 12; i14++) {
            iB2 += m.b(zArr, iB2, o.f46658d[Character.digit(str.charAt(i14), 10)], true);
        }
        m.b(zArr, iB2, o.f46655a, true);
        return zArr;
    }
}
