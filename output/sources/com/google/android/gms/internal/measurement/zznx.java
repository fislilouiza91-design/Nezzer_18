package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
final class zznx extends zznw {
    @Override // com.google.android.gms.internal.measurement.zznw
    public final int zza(int i12, byte[] bArr, int i13, int i14) {
        while (i13 < i14 && bArr[i13] >= 0) {
            i13++;
        }
        if (i13 >= i14) {
            return 0;
        }
        while (i13 < i14) {
            int i15 = i13 + 1;
            byte b12 = bArr[i13];
            if (b12 >= 0) {
                i13 = i15;
            } else {
                if (b12 < -32) {
                    if (i15 >= i14) {
                        return b12;
                    }
                    if (b12 >= -62) {
                        i13 += 2;
                        if (bArr[i15] > -65) {
                        }
                    }
                    return -1;
                }
                if (b12 >= -16) {
                    if (i15 >= i14 - 2) {
                        return zznz.zza(bArr, i15, i14);
                    }
                    int i16 = i13 + 2;
                    byte b13 = bArr[i15];
                    if (b13 <= -65) {
                        if ((((b13 + 112) + (b12 << 28)) >> 30) == 0) {
                            int i17 = i13 + 3;
                            if (bArr[i16] <= -65) {
                                i13 += 4;
                                if (bArr[i17] > -65) {
                                }
                            }
                        }
                    }
                    return -1;
                }
                if (i15 >= i14 - 1) {
                    return zznz.zza(bArr, i15, i14);
                }
                int i18 = i13 + 2;
                byte b14 = bArr[i15];
                if (b14 > -65 || (b12 == -32 && b14 < -96)) {
                    return -1;
                }
                if (b12 == -19 && b14 >= -96) {
                    return -1;
                }
                i13 += 3;
                if (bArr[i18] > -65) {
                    return -1;
                }
            }
        }
        return 0;
    }
}
