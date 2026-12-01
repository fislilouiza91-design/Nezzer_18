package am1;

import android.annotation.SuppressLint;
import android.os.Build;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    @SuppressLint({"NewApi"})
    public static byte[] a(String str, String str2, String str3, byte[] bArr, int i12, boolean z12) {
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
        for (int i13 = 0; i13 < length3; i13++) {
            cArr[i13] = (char) ((bArrD[i13] ^ bArrD2[i13]) ^ bArrD3[i13]);
        }
        if (z12) {
            return Build.VERSION.SDK_INT < 26 ? new byte[0] : yl1.a.a(cArr, true, bArr, i12 * 8);
        }
        return yl1.a.a(cArr, false, bArr, i12 * 8);
    }
}
