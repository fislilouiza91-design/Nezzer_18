package com.google.zxing.oned;

import androidx.fragment.app.g0;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class m implements com.google.zxing.j {
    public static int b(boolean[] zArr, int i, int[] iArr, boolean z) {
        int i2 = 0;
        for (int i3 : iArr) {
            int i4 = 0;
            while (i4 < i3) {
                zArr[i] = z;
                i4++;
                i++;
            }
            i2 += i3;
            z = !z;
        }
        return i2;
    }

    @Override // com.google.zxing.j
    public hl1.b a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<EncodeHintType, ?> map) throws WriterException {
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
        int i3 = iD + length;
        int iMax = Math.max(200, i3);
        int iMax2 = Math.max(1, 200);
        int i4 = iMax / i3;
        int iA = g0.a(length, i4, iMax, 2);
        hl1.b bVar = new hl1.b(iMax, iMax2);
        int i5 = 0;
        while (i5 < length) {
            if (zArrC[i5]) {
                bVar.d(iA, 0, i4, iMax2);
            }
            i5++;
            iA += i4;
        }
        return bVar;
    }

    public abstract boolean[] c(String str);

    public int d() {
        return 10;
    }
}
