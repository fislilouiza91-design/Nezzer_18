package fy1;

import com.braintreepayments.api.c3;
import com.taobao.orange.OConstant;
import java.security.MessageDigest;
import java.util.Arrays;
import mtopsdk.common.util.TBSdkLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a {
    public static int a(float[] fArr, int[] iArr, byte[] bArr) {
        Arrays.fill(bArr, (byte) 0);
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < 6; i2++) {
            int iCeil = (int) Math.ceil(fArr[i2]);
            iArr[i2] = iCeil;
            if (i > iCeil) {
                Arrays.fill(bArr, (byte) 0);
                i = iCeil;
            }
            if (i == iCeil) {
                bArr[i2] = (byte) (bArr[i2] + 1);
            }
        }
        return i;
    }

    public static String b(String str) {
        if (c3.c(str)) {
            return str;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes(OConstant.UTF_8));
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                StringBuilder sb2 = new StringBuilder(Integer.toHexString(b & 255));
                while (sb2.length() < 2) {
                    sb2.insert(0, "0");
                }
                sb.append((CharSequence) sb2);
            }
            return sb.toString();
        } catch (Exception e) {
            TBSdkLog.e("mtopsdk.SecurityUtils", null, "[getMd5] compute md5 value failed for source str=" + str, e);
            return null;
        }
    }

    public static void c(char c) {
        String hexString = Integer.toHexString(c);
        throw new IllegalArgumentException("Illegal character: " + c + " (0x" + ("0000".substring(0, 4 - hexString.length()) + hexString) + ')');
    }

    public static boolean d(char c) {
        return c >= '0' && c <= '9';
    }

    public static boolean e(char c) {
        return c >= 128 && c <= 255;
    }

    public static boolean f(char c) {
        if (c == '\r' || c == '*' || c == '>' || c == ' ') {
            return true;
        }
        if (c < '0' || c > '9') {
            return c >= 'A' && c <= 'Z';
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0196  */
    /* JADX WARN: Code duplicated, block: B:105:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:144:0x01ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:0x01ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:151:0x01f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x0117  */
    /* JADX WARN: Code duplicated, block: B:72:0x0123  */
    /* JADX WARN: Code duplicated, block: B:73:0x012a  */
    /* JADX WARN: Code duplicated, block: B:75:0x0130  */
    /* JADX WARN: Code duplicated, block: B:76:0x0139  */
    /* JADX WARN: Code duplicated, block: B:81:0x014f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0155  */
    /* JADX WARN: Code duplicated, block: B:84:0x015d  */
    /* JADX WARN: Code duplicated, block: B:87:0x016c  */
    /* JADX WARN: Code duplicated, block: B:89:0x0177 A[LOOP:1: B:88:0x0175->B:89:0x0177, LOOP_END] */
    public static int g(CharSequence charSequence, int i, int i2) {
        float[] fArr;
        float f;
        int[] iArr;
        byte[] bArr;
        int i3;
        int i4;
        int i5;
        int i6;
        byte b;
        byte b2;
        byte b3;
        byte b4;
        int i7;
        if (i >= charSequence.length()) {
            return i2;
        }
        char c = 0;
        float f2 = 2.0f;
        char c2 = 5;
        float f3 = 1.0f;
        if (i2 == 0) {
            fArr = new float[]{0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.25f};
        } else {
            fArr = new float[6];
            fArr[0] = 1.0f;
            fArr[1] = 2.0f;
            fArr[2] = 2.0f;
            fArr[3] = 2.0f;
            fArr[4] = 2.0f;
            fArr[5] = 2.25f;
            fArr[i2] = 0.0f;
        }
        int i8 = 0;
        while (true) {
            int i9 = i + i8;
            if (i9 == charSequence.length()) {
                byte[] bArr2 = new byte[6];
                int[] iArr2 = new int[6];
                int iA = a(fArr, iArr2, bArr2);
                int i10 = 0;
                for (int i11 = 0; i11 < 6; i11++) {
                    i10 += bArr2[i11];
                }
                if (iArr2[c] == iA) {
                    return 0;
                }
                if (i10 == 1 && bArr2[c2] > 0) {
                    return 5;
                }
                if (i10 == 1 && bArr2[4] > 0) {
                    break;
                }
                if (i10 != 1 || bArr2[2] <= 0) {
                    return (i10 != 1 || bArr2[3] <= 0) ? 1 : 3;
                }
                return 2;
            }
            char cCharAt = charSequence.charAt(i9);
            i8++;
            if (d(cCharAt)) {
                fArr[c] = fArr[c] + 0.5f;
            } else if (e(cCharAt)) {
                float fCeil = (float) Math.ceil(fArr[c]);
                fArr[c] = fCeil;
                fArr[c] = fCeil + f2;
            } else {
                float fCeil2 = (float) Math.ceil(fArr[c]);
                fArr[c] = fCeil2;
                fArr[c] = fCeil2 + f3;
            }
            if (cCharAt == ' ' || (cCharAt >= '0' && cCharAt <= '9')) {
                f = 1.0f;
            } else {
                f = 1.0f;
                if (cCharAt < 'A' || cCharAt > 'Z') {
                    if (e(cCharAt)) {
                        fArr[1] = fArr[1] + 2.6666667f;
                    } else {
                        fArr[1] = fArr[1] + 1.3333334f;
                    }
                }
                if (cCharAt != ' ' || ((cCharAt >= '0' && cCharAt <= '9') || (cCharAt >= 'a' && cCharAt <= 'z'))) {
                    fArr[2] = fArr[2] + 0.6666667f;
                } else if (e(cCharAt)) {
                    fArr[2] = fArr[2] + 2.6666667f;
                } else {
                    fArr[2] = fArr[2] + 1.3333334f;
                }
                if (f(cCharAt)) {
                    fArr[3] = fArr[3] + 0.6666667f;
                } else if (e(cCharAt)) {
                    fArr[3] = fArr[3] + 4.3333335f;
                } else {
                    fArr[3] = fArr[3] + 3.3333333f;
                }
                if (cCharAt < ' ' && cCharAt <= '^') {
                    fArr[4] = fArr[4] + 0.75f;
                } else if (e(cCharAt)) {
                    fArr[4] = fArr[4] + 4.25f;
                } else {
                    fArr[4] = fArr[4] + 3.25f;
                }
                fArr[5] = fArr[5] + f;
                if (i8 >= 4) {
                    iArr = new int[6];
                    bArr = new byte[6];
                    a(fArr, iArr, bArr);
                    i4 = 0;
                    for (i3 = 0; i3 < 6; i3++) {
                        i4 += bArr[i3];
                    }
                    i5 = iArr[0];
                    i6 = iArr[5];
                    if (i5 >= i6 && i5 < iArr[1] && i5 < iArr[2] && i5 < iArr[3] && i5 < iArr[4]) {
                        return 0;
                    }
                    if (i6 >= i5) {
                        return 5;
                    }
                    b = bArr[1];
                    b2 = bArr[2];
                    b3 = bArr[3];
                    b4 = bArr[4];
                    if (b + b2 + b3 + b4 == 0) {
                        return 5;
                    }
                    if (i4 != 1 && b4 > 0) {
                        break;
                    }
                    if (i4 != 1 && b2 > 0) {
                        return 2;
                    }
                    if (i4 == 1 || b3 <= 0) {
                        int i12 = iArr[1];
                        i7 = i12 + 1;
                        if (i7 < i5 && i7 < i6 && i7 < iArr[4] && i7 < iArr[2]) {
                            int i13 = iArr[3];
                            if (i12 >= i13) {
                                if (i12 == i13) {
                                    for (int i14 = i + i8 + 1; i14 < charSequence.length(); i14++) {
                                        char cCharAt2 = charSequence.charAt(i14);
                                        if (cCharAt2 == '\r' || cCharAt2 == '*' || cCharAt2 == '>') {
                                            return 3;
                                        }
                                        if (!f(cCharAt2)) {
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                c = 0;
                f2 = 2.0f;
                c2 = 5;
                f3 = 1.0f;
            }
            fArr[1] = fArr[1] + 0.6666667f;
            if (cCharAt != ' ') {
                fArr[2] = fArr[2] + 0.6666667f;
            } else {
                fArr[2] = fArr[2] + 0.6666667f;
            }
            if (f(cCharAt)) {
                fArr[3] = fArr[3] + 0.6666667f;
            } else if (e(cCharAt)) {
                fArr[3] = fArr[3] + 4.3333335f;
            } else {
                fArr[3] = fArr[3] + 3.3333333f;
            }
            if (cCharAt < ' ') {
                if (e(cCharAt)) {
                    fArr[4] = fArr[4] + 4.25f;
                } else {
                    fArr[4] = fArr[4] + 3.25f;
                }
            } else if (e(cCharAt)) {
                fArr[4] = fArr[4] + 4.25f;
            } else {
                fArr[4] = fArr[4] + 3.25f;
            }
            fArr[5] = fArr[5] + f;
            if (i8 >= 4) {
                iArr = new int[6];
                bArr = new byte[6];
                a(fArr, iArr, bArr);
                i4 = 0;
                while (i3 < 6) {
                    i4 += bArr[i3];
                }
                i5 = iArr[0];
                i6 = iArr[5];
                if (i5 >= i6) {
                }
                if (i6 >= i5) {
                    return 5;
                }
                b = bArr[1];
                b2 = bArr[2];
                b3 = bArr[3];
                b4 = bArr[4];
                if (b + b2 + b3 + b4 == 0) {
                    return 5;
                }
                if (i4 != 1) {
                }
                if (i4 != 1) {
                }
                if (i4 == 1) {
                }
                int i15 = iArr[1];
                i7 = i15 + 1;
                if (i7 < i5) {
                    continue;
                }
            }
            c = 0;
            f2 = 2.0f;
            c2 = 5;
            f3 = 1.0f;
        }
        return 4;
    }
}
