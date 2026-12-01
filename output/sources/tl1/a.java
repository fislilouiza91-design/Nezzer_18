package tl1;

import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f69439a = "0123456789ABCDEF".toCharArray();

    public static byte[] a(String str) {
        char[] charArray = str.toCharArray();
        if ((charArray.length & 1) != 0) {
            throw new IllegalArgumentException("Odd number of characters.");
        }
        byte[] bArr = new byte[charArray.length >> 1];
        int i12 = 0;
        int i13 = 0;
        while (i12 < charArray.length) {
            int iDigit = Character.digit(charArray[i12], 16);
            if (iDigit == -1) {
                throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(i12, "Illegal hexadecimal character at index "));
            }
            int i14 = i12 + 1;
            int iDigit2 = Character.digit(charArray[i14], 16);
            if (iDigit2 == -1) {
                throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(i14, "Illegal hexadecimal character at index "));
            }
            i12 += 2;
            bArr[i13] = (byte) (((iDigit << 4) | iDigit2) & CommonSearchBar.STROKE_ALPHA_OPAQUE);
            i13++;
        }
        return bArr;
    }

    public static String b(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder(bArr.length * 2);
        for (byte b12 : bArr) {
            char[] cArr = f69439a;
            sb2.append(cArr[(b12 >> 4) & 15]);
            sb2.append(cArr[b12 & 15]);
        }
        return sb2.toString();
    }
}
