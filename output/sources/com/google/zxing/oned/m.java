package com.google.zxing.oned;

import androidx.fragment.app.g0;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class m implements com.google.zxing.j {
    public static int b(boolean[] zArr, int i12, int[] iArr, boolean z12) {
        int i13 = 0;
        for (int i14 : iArr) {
            int i15 = 0;
            while (i15 < i14) {
                zArr[i12] = z12;
                i15++;
                i12++;
            }
            i13 += i14;
            z12 = !z12;
        }
        return i13;
    }

    @Override // com.google.zxing.j
    public hl1.b a(String str, BarcodeFormat barcodeFormat, int i12, int i13, Map<EncodeHintType, ?> map) throws WriterException {
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        int iD = d();
        EncodeHintType encodeHintType = EncodeHintType.MARGIN;
        EnumMap enumMap = (EnumMap) map;
        if (enumMap.containsKey(encodeHintType)) {
            iD = Integer.parseInt(enumMap.get(encodeHintType).toString());
        }
        boolean[] zArrC = c(str);
        int length = zArrC.length;
        int i14 = iD + length;
        int iMax = Math.max(200, i14);
        int iMax2 = Math.max(1, 200);
        int i15 = iMax / i14;
        int iA = g0.a(length, i15, iMax, 2);
        hl1.b bVar = new hl1.b(iMax, iMax2);
        int i16 = 0;
        while (i16 < length) {
            if (zArrC[i16]) {
                bVar.d(iA, 0, i15, iMax2);
            }
            i16++;
            iA += i15;
        }
        return bVar;
    }

    public abstract boolean[] c(String str);

    public int d() {
        return 10;
    }
}
