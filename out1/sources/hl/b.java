package hl;

import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.io.IOException;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f13829a = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f13830b = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f13831c = {45, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 95, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122};

    public static void a(byte[] bArr, int i10, int i11, byte[] bArr2, int i12, int i13) {
        byte[] bArr3;
        if ((i13 & 16) == 16) {
            bArr3 = f13830b;
        } else {
            bArr3 = (i13 & 32) == 32 ? f13831c : f13829a;
        }
        int i14 = (i11 > 1 ? (bArr[i10 + 1] << 24) >>> 16 : 0) | (i11 > 0 ? (bArr[i10] << 24) >>> 8 : 0) | (i11 > 2 ? (bArr[i10 + 2] << 24) >>> 24 : 0);
        if (i11 == 1) {
            bArr2[i12] = bArr3[i14 >>> 18];
            bArr2[i12 + 1] = bArr3[(i14 >>> 12) & 63];
            bArr2[i12 + 2] = 61;
            bArr2[i12 + 3] = 61;
            return;
        }
        if (i11 == 2) {
            bArr2[i12] = bArr3[i14 >>> 18];
            bArr2[i12 + 1] = bArr3[(i14 >>> 12) & 63];
            bArr2[i12 + 2] = bArr3[(i14 >>> 6) & 63];
            bArr2[i12 + 3] = 61;
            return;
        }
        if (i11 != 3) {
            return;
        }
        bArr2[i12] = bArr3[i14 >>> 18];
        bArr2[i12 + 1] = bArr3[(i14 >>> 12) & 63];
        bArr2[i12 + 2] = bArr3[(i14 >>> 6) & 63];
        bArr2[i12 + 3] = bArr3[i14 & 63];
    }

    public static String b(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return CodeInputView.EMPTY_TEXT;
        }
        try {
            return c(bArr, bArr.length);
        } catch (IOException unused) {
            return null;
        }
    }

    public static String c(byte[] bArr, int i10) throws IOException {
        if (bArr == null) {
            throw new NullPointerException("Cannot serialize a null array.");
        }
        if (i10 < 0) {
            throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(i10, "Cannot have length offset: "));
        }
        if (i10 > bArr.length) {
            throw new IllegalArgumentException(String.format("Cannot have offset of %d and length of %d with array of length %d", 0, Integer.valueOf(i10), Integer.valueOf(bArr.length)));
        }
        int i11 = ((i10 / 3) * 4) + (i10 % 3 > 0 ? 4 : 0);
        byte[] bArr2 = new byte[i11];
        int i12 = i10 - 2;
        int i13 = 0;
        int i14 = 0;
        while (i13 < i12) {
            byte[] bArr3 = bArr;
            a(bArr3, i13, 3, bArr2, i14, 0);
            i13 += 3;
            i14 += 4;
            bArr = bArr3;
        }
        byte[] bArr4 = bArr;
        if (i13 < i10) {
            a(bArr4, i13, i10 - i13, bArr2, i14, 0);
            i14 += 4;
        }
        if (i14 <= i11 - 1) {
            byte[] bArr5 = new byte[i14];
            System.arraycopy(bArr2, 0, bArr5, 0, i14);
            bArr2 = bArr5;
        }
        try {
            return new String(bArr2, "US-ASCII");
        } catch (UnsupportedEncodingException unused) {
            return new String(bArr2);
        }
    }
}
