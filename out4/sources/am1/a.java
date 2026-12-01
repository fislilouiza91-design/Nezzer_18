package am1;

import android.annotation.SuppressLint;
import android.os.Build;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    @SuppressLint({"NewApi"})
    public static byte[] a(String str, String str2, String str3, byte[] bArr, int i, boolean z) {
        byte[] bArrD = d.d(str);
        byte[] bArrD2 = d.d(str2);
        byte[] bArrD3 = d.d(str3);
        int length = bArrD.length;
        int length2 = bArrD2.length;
        int length3 = bArrD3.length;
        if (length2 < length) {
            length = length2;
        }
        if (length3 >= length) {
            length3 = length;
        }
        if (!(bArr.length >= 16) || !(length3 >= 16)) {
            throw new IllegalArgumentException("key length must be more than 128bit.");
        }
        char[] cArr = new char[length3];
        for (int i2 = 0; i2 < length3; i2++) {
            cArr[i2] = (char) ((bArrD[i2] ^ bArrD2[i2]) ^ bArrD3[i2]);
        }
        if (z) {
            return Build.VERSION.SDK_INT < 26 ? new byte[0] : yl1.a.a(cArr, true, bArr, i * 8);
        }
        return yl1.a.a(cArr, false, bArr, i * 8);
    }
}
