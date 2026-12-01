package com.google.android.gms.internal.measurement;

import com.taobao.ju.track.csv.CsvReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
final class zznz {
    public static final /* synthetic */ int zza = 0;
    private static final zznw zzb;

    static {
        if (zznu.zzx() && zznu.zzy()) {
            int i12 = zzjm.zza;
        }
        zzb = new zznx();
    }

    public static /* bridge */ /* synthetic */ int zza(byte[] bArr, int i12, int i13) {
        int i14 = i13 - i12;
        byte b12 = bArr[i12 - 1];
        if (i14 == 0) {
            if (b12 > -12) {
                return -1;
            }
            return b12;
        }
        if (i14 == 1) {
            byte b13 = bArr[i12];
            if (b12 > -12 || b13 > -65) {
                return -1;
            }
            return (b13 << 8) ^ b12;
        }
        if (i14 != 2) {
            throw new AssertionError();
        }
        byte b14 = bArr[i12];
        byte b15 = bArr[i12 + 1];
        if (b12 > -12 || b14 > -65 || b15 > -65) {
            return -1;
        }
        return (b15 << 16) ^ ((b14 << 8) ^ b12);
    }

    public static int zzb(CharSequence charSequence, byte[] bArr, int i12, int i13) {
        int i14;
        int i15;
        int i16;
        char cCharAt;
        int length = charSequence.length();
        int i17 = 0;
        while (true) {
            i14 = i12 + i13;
            if (i17 >= length || (i16 = i17 + i12) >= i14 || (cCharAt = charSequence.charAt(i17)) >= 128) {
                break;
            }
            bArr[i16] = (byte) cCharAt;
            i17++;
        }
        if (i17 == length) {
            return i12 + length;
        }
        int i18 = i12 + i17;
        while (i17 < length) {
            char cCharAt2 = charSequence.charAt(i17);
            if (cCharAt2 < 128 && i18 < i14) {
                bArr[i18] = (byte) cCharAt2;
                i18++;
            } else if (cCharAt2 < 2048 && i18 <= i14 - 2) {
                int i19 = i18 + 1;
                bArr[i18] = (byte) ((cCharAt2 >>> 6) | 960);
                i18 += 2;
                bArr[i19] = (byte) ((cCharAt2 & '?') | 128);
            } else {
                if ((cCharAt2 >= 55296 && cCharAt2 <= 57343) || i18 > i14 - 3) {
                    if (i18 > i14 - 4) {
                        if (cCharAt2 >= 55296 && cCharAt2 <= 57343 && ((i15 = i17 + 1) == charSequence.length() || !Character.isSurrogatePair(cCharAt2, charSequence.charAt(i15)))) {
                            throw new zzny(i17, length);
                        }
                        throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + i18);
                    }
                    int i22 = i17 + 1;
                    if (i22 != charSequence.length()) {
                        char cCharAt3 = charSequence.charAt(i22);
                        if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                            int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                            bArr[i18] = (byte) ((codePoint >>> 18) | 240);
                            bArr[i18 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                            int i23 = i18 + 3;
                            bArr[i18 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                            i18 += 4;
                            bArr[i23] = (byte) ((codePoint & 63) | 128);
                            i17 = i22;
                        } else {
                            i17 = i22;
                        }
                    }
                    throw new zzny(i17 - 1, length);
                }
                bArr[i18] = (byte) ((cCharAt2 >>> CsvReader.Letters.FORM_FEED) | 480);
                int i24 = i18 + 2;
                bArr[i18 + 1] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                i18 += 3;
                bArr[i24] = (byte) ((cCharAt2 & '?') | 128);
            }
            i17++;
        }
        return i18;
    }

    public static int zzc(CharSequence charSequence) {
        int length = charSequence.length();
        int i12 = 0;
        int i13 = 0;
        while (i13 < length && charSequence.charAt(i13) < 128) {
            i13++;
        }
        int i14 = length;
        while (i13 < length) {
            char cCharAt = charSequence.charAt(i13);
            if (cCharAt >= 2048) {
                int length2 = charSequence.length();
                while (i13 < length2) {
                    char cCharAt2 = charSequence.charAt(i13);
                    if (cCharAt2 < 2048) {
                        i12 += (127 - cCharAt2) >>> 31;
                    } else {
                        i12 += 2;
                        if (cCharAt2 >= 55296 && cCharAt2 <= 57343) {
                            if (Character.codePointAt(charSequence, i13) < 65536) {
                                throw new zzny(i13, length2);
                            }
                            i13++;
                        }
                    }
                    i13++;
                }
                i14 += i12;
                break;
            }
            i14 += (127 - cCharAt) >>> 31;
            i13++;
        }
        if (i14 >= length) {
            return i14;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) i14) + 4294967296L));
    }

    public static boolean zzd(byte[] bArr) {
        return zzb.zzb(bArr, 0, bArr.length);
    }

    public static boolean zze(byte[] bArr, int i12, int i13) {
        return zzb.zzb(bArr, i12, i13);
    }
}
