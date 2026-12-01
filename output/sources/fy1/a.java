package fy1;

import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import com.braintreepayments.api.c3;
import com.taobao.message.kit.monitor.TraceMonitor;
import com.taobao.orange.OConstant;
import java.security.MessageDigest;
import java.util.Arrays;
import mtopsdk.common.util.TBSdkLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a {
    public static int a(float[] fArr, int[] iArr, byte[] bArr) {
        Arrays.fill(bArr, (byte) 0);
        int i12 = Integer.MAX_VALUE;
        for (int i13 = 0; i13 < 6; i13++) {
            int iCeil = (int) Math.ceil(fArr[i13]);
            iArr[i13] = iCeil;
            if (i12 > iCeil) {
                Arrays.fill(bArr, (byte) 0);
                i12 = iCeil;
            }
            if (i12 == iCeil) {
                bArr[i13] = (byte) (bArr[i13] + 1);
            }
        }
        return i12;
    }

    public static String b(String str) {
        if (c3.c(str)) {
            return str;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes(OConstant.UTF_8));
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb2 = new StringBuilder();
            for (byte b12 : bArrDigest) {
                StringBuilder sb3 = new StringBuilder(Integer.toHexString(b12 & Draft_75.END_OF_FRAME));
                while (sb3.length() < 2) {
                    sb3.insert(0, "0");
                }
                sb2.append((CharSequence) sb3);
            }
            return sb2.toString();
        } catch (Exception e12) {
            TBSdkLog.e("mtopsdk.SecurityUtils", null, "[getMd5] compute md5 value failed for source str=" + str, e12);
            return null;
        }
    }

    public static void c(char c12) {
        String hexString = Integer.toHexString(c12);
        throw new IllegalArgumentException("Illegal character: " + c12 + " (0x" + (TraceMonitor.UNKNOW_ERROR_CODE.substring(0, 4 - hexString.length()) + hexString) + ')');
    }

    public static boolean d(char c12) {
        return c12 >= '0' && c12 <= '9';
    }

    public static boolean e(char c12) {
        return c12 >= 128 && c12 <= 255;
    }

    public static boolean f(char c12) {
        if (c12 == '\r' || c12 == '*' || c12 == '>' || c12 == ' ') {
            return true;
        }
        if (c12 < '0' || c12 > '9') {
            return c12 >= 'A' && c12 <= 'Z';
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
    public static int g(CharSequence charSequence, int i12, int i13) {
        float[] fArr;
        float f12;
        int[] iArr;
        byte[] bArr;
        int i14;
        int i15;
        int i16;
        int i17;
        byte b12;
        byte b13;
        byte b14;
        byte b15;
        int i18;
        if (i12 >= charSequence.length()) {
            return i13;
        }
        char c12 = 0;
        float f13 = 2.0f;
        char c13 = 5;
        float f14 = 1.0f;
        if (i13 == 0) {
            fArr = new float[]{0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.25f};
        } else {
            fArr = new float[6];
            fArr[0] = 1.0f;
            fArr[1] = 2.0f;
            fArr[2] = 2.0f;
            fArr[3] = 2.0f;
            fArr[4] = 2.0f;
            fArr[5] = 2.25f;
            fArr[i13] = 0.0f;
        }
        int i19 = 0;
        while (true) {
            int i22 = i12 + i19;
            if (i22 == charSequence.length()) {
                byte[] bArr2 = new byte[6];
                int[] iArr2 = new int[6];
                int iA = a(fArr, iArr2, bArr2);
                int i23 = 0;
                for (int i24 = 0; i24 < 6; i24++) {
                    i23 += bArr2[i24];
                }
                if (iArr2[c12] == iA) {
                    return 0;
                }
                if (i23 == 1 && bArr2[c13] > 0) {
                    return 5;
                }
                if (i23 == 1 && bArr2[4] > 0) {
                    break;
                }
                if (i23 != 1 || bArr2[2] <= 0) {
                    return (i23 != 1 || bArr2[3] <= 0) ? 1 : 3;
                }
                return 2;
            }
            char cCharAt = charSequence.charAt(i22);
            i19++;
            if (d(cCharAt)) {
                fArr[c12] = fArr[c12] + 0.5f;
            } else if (e(cCharAt)) {
                float fCeil = (float) Math.ceil(fArr[c12]);
                fArr[c12] = fCeil;
                fArr[c12] = fCeil + f13;
            } else {
                float fCeil2 = (float) Math.ceil(fArr[c12]);
                fArr[c12] = fCeil2;
                fArr[c12] = fCeil2 + f14;
            }
            if (cCharAt == ' ' || (cCharAt >= '0' && cCharAt <= '9')) {
                f12 = 1.0f;
            } else {
                f12 = 1.0f;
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
                fArr[5] = fArr[5] + f12;
                if (i19 >= 4) {
                    iArr = new int[6];
                    bArr = new byte[6];
                    a(fArr, iArr, bArr);
                    i15 = 0;
                    for (i14 = 0; i14 < 6; i14++) {
                        i15 += bArr[i14];
                    }
                    i16 = iArr[0];
                    i17 = iArr[5];
                    if (i16 >= i17 && i16 < iArr[1] && i16 < iArr[2] && i16 < iArr[3] && i16 < iArr[4]) {
                        return 0;
                    }
                    if (i17 >= i16) {
                        return 5;
                    }
                    b12 = bArr[1];
                    b13 = bArr[2];
                    b14 = bArr[3];
                    b15 = bArr[4];
                    if (b12 + b13 + b14 + b15 == 0) {
                        return 5;
                    }
                    if (i15 != 1 && b15 > 0) {
                        break;
                    }
                    if (i15 != 1 && b13 > 0) {
                        return 2;
                    }
                    if (i15 == 1 || b14 <= 0) {
                        int i25 = iArr[1];
                        i18 = i25 + 1;
                        if (i18 < i16 && i18 < i17 && i18 < iArr[4] && i18 < iArr[2]) {
                            int i26 = iArr[3];
                            if (i25 >= i26) {
                                if (i25 == i26) {
                                    for (int i27 = i12 + i19 + 1; i27 < charSequence.length(); i27++) {
                                        char cCharAt2 = charSequence.charAt(i27);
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
                c12 = 0;
                f13 = 2.0f;
                c13 = 5;
                f14 = 1.0f;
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
            fArr[5] = fArr[5] + f12;
            if (i19 >= 4) {
                iArr = new int[6];
                bArr = new byte[6];
                a(fArr, iArr, bArr);
                i15 = 0;
                while (i14 < 6) {
                    i15 += bArr[i14];
                }
                i16 = iArr[0];
                i17 = iArr[5];
                if (i16 >= i17) {
                }
                if (i17 >= i16) {
                    return 5;
                }
                b12 = bArr[1];
                b13 = bArr[2];
                b14 = bArr[3];
                b15 = bArr[4];
                if (b12 + b13 + b14 + b15 == 0) {
                    return 5;
                }
                if (i15 != 1) {
                }
                if (i15 != 1) {
                }
                if (i15 == 1) {
                }
                int i28 = iArr[1];
                i18 = i28 + 1;
                if (i18 < i16) {
                    continue;
                }
            }
            c12 = 0;
            f13 = 2.0f;
            c13 = 5;
            f14 = 1.0f;
        }
        return 4;
    }
}
