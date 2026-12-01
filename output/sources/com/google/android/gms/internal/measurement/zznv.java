package com.google.android.gms.internal.measurement;

import com.taobao.accs.data.Message;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
final class zznv {
    public static /* bridge */ /* synthetic */ void zza(byte b12, byte b13, byte b14, byte b15, char[] cArr, int i12) throws zzll {
        if (!zze(b13)) {
            if ((((b13 + 112) + (b12 << 28)) >> 30) == 0 && !zze(b14) && !zze(b15)) {
                int i13 = ((b12 & 7) << 18) | ((b13 & 63) << 12) | ((b14 & 63) << 6) | (b15 & 63);
                cArr[i12] = (char) ((i13 >>> 10) + 55232);
                cArr[i12 + 1] = (char) ((i13 & Message.EXT_HEADER_VALUE_MAX_LEN) + 56320);
                return;
            }
        }
        throw zzll.zzc();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0014 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:11:0x0016  */
    /* JADX WARN: Code duplicated, block: B:12:0x0018 A[PHI: r2
      0x0018: PHI (r2v3 byte) = (r2v2 byte), (r2v9 byte) binds: [B:9:0x0012, B:11:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:14:0x001e  */
    public static /* bridge */ /* synthetic */ void zzb(byte b12, byte b13, byte b14, char[] cArr, int i12) throws zzll {
        if (!zze(b13)) {
            if (b12 != -32) {
                if (b12 != -19) {
                    if (!zze(b14)) {
                        cArr[i12] = (char) (((b12 & 15) << 12) | ((b13 & 63) << 6) | (b14 & 63));
                        return;
                    }
                } else if (b13 < -96) {
                    b12 = -19;
                    if (!zze(b14)) {
                        cArr[i12] = (char) (((b12 & 15) << 12) | ((b13 & 63) << 6) | (b14 & 63));
                        return;
                    }
                }
            } else if (b13 >= -96) {
                b12 = -32;
                if (b12 != -19) {
                    if (!zze(b14)) {
                        cArr[i12] = (char) (((b12 & 15) << 12) | ((b13 & 63) << 6) | (b14 & 63));
                        return;
                    }
                } else if (b13 < -96) {
                    b12 = -19;
                    if (!zze(b14)) {
                        cArr[i12] = (char) (((b12 & 15) << 12) | ((b13 & 63) << 6) | (b14 & 63));
                        return;
                    }
                }
            }
        }
        throw zzll.zzc();
    }

    public static /* bridge */ /* synthetic */ void zzc(byte b12, byte b13, char[] cArr, int i12) throws zzll {
        if (b12 < -62 || zze(b13)) {
            throw zzll.zzc();
        }
        cArr[i12] = (char) (((b12 & 31) << 6) | (b13 & 63));
    }

    public static /* bridge */ /* synthetic */ boolean zzd(byte b12) {
        return b12 >= 0;
    }

    private static boolean zze(byte b12) {
        return b12 > -65;
    }
}
