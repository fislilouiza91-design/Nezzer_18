package com.google.android.gms.internal.auth;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class u3 {
    /* JADX WARN: Multi-variable type inference failed */
    public static boolean a(byte[] bArr, int i12, int i13) {
        int iA;
        while (i12 < i13 && bArr[i12] >= 0) {
            i12++;
        }
        if (i12 >= i13) {
            iA = 0;
            break;
        }
        while (true) {
            if (i12 >= i13) {
                iA = 0;
                break;
            }
            int i14 = i12 + 1;
            iA = bArr[i12];
            if (iA < 0) {
                if (iA >= -32) {
                    if (iA >= -16) {
                        if (i14 < i13 - 2) {
                            int i15 = i12 + 2;
                            int i16 = bArr[i14];
                            if (i16 <= -65) {
                                if ((((i16 + 112) + (iA << 28)) >> 30) == 0) {
                                    int i17 = i12 + 3;
                                    if (bArr[i15] <= -65) {
                                        i12 += 4;
                                        if (bArr[i17] > -65) {
                                        }
                                    }
                                }
                            }
                            iA = -1;
                            break;
                        }
                        iA = w3.a(bArr, i14, i13);
                        break;
                    }
                    if (i14 < i13 - 1) {
                        int i18 = i12 + 2;
                        char c12 = bArr[i14];
                        if (c12 <= -65 && ((iA != -32 || c12 >= -96) && (iA != -19 || c12 < -96))) {
                            i12 += 3;
                            if (bArr[i18] > -65) {
                            }
                        }
                        iA = -1;
                        break;
                    }
                    iA = w3.a(bArr, i14, i13);
                    break;
                }
                if (i14 >= i13) {
                    break;
                }
                if (iA >= -62) {
                    i12 += 2;
                    if (bArr[i14] > -65) {
                    }
                }
                iA = -1;
                break;
            }
            i12 = i14;
        }
        return iA == 0;
    }
}
