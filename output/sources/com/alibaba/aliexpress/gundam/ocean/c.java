package com.alibaba.aliexpress.gundam.ocean;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Random;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Random f9891a = new Random();

    public static String a() {
        byte[] bArr;
        ISurgeon iSurgeon = $surgeonFlag;
        int i12 = 0;
        if (InstrumentAPI.support(iSurgeon, "259449228")) {
            return (String) iSurgeon.surgeon$dispatch("259449228", new Object[0]);
        }
        long jLongValue = Long.valueOf(String.valueOf(System.currentTimeMillis()).substring(3)).longValue();
        int iNextInt = f9891a.nextInt(999) + 1;
        long jLongValue2 = Long.valueOf(new StringBuilder(jLongValue + "" + iNextInt + (((int) ((jLongValue % ((long) iNextInt)) % 9)) + 1)).reverse().toString()).longValue();
        char[] cArr = com.aliexpress.service.utils.b.f39284a;
        if (jLongValue2 == 0) {
            return new String(new char[]{cArr[0]});
        }
        if (jLongValue2 == 0) {
            bArr = new byte[]{0};
        } else {
            byte[] bArr2 = new byte[8];
            int i13 = -1;
            for (int i14 = 0; i14 < 8; i14++) {
                byte b12 = (byte) (jLongValue2 >>> (56 - (i14 * 8)));
                bArr2[i14] = b12;
                if (i13 == -1 && b12 != 0) {
                    i13 = i14;
                }
            }
            int i15 = 8 - i13;
            byte[] bArr3 = new byte[i15];
            System.arraycopy(bArr2, i13, bArr3, 0, i15);
            bArr = bArr3;
        }
        char[] cArr2 = new char[((bArr.length * 8) + 5) / 6];
        int i16 = 0;
        while (i12 < bArr.length) {
            byte b13 = bArr[i12];
            cArr2[i16] = cArr[(b13 & 252) >>> 2];
            int i17 = i12 + 1;
            if (bArr.length > i17) {
                byte b14 = bArr[i17];
                cArr2[i16 + 1] = cArr[((b13 & 3) << 4) | ((b14 & 240) >>> 4)];
                int i18 = i12 + 2;
                if (bArr.length > i18) {
                    byte b15 = bArr[i18];
                    cArr2[i16 + 2] = cArr[((b14 & 15) << 2) | ((b15 & 192) >>> 6)];
                    cArr2[i16 + 3] = cArr[b15 & 63];
                } else {
                    cArr2[i16 + 2] = cArr[(b14 & 15) << 2];
                }
            } else {
                cArr2[i16 + 1] = cArr[(b13 & 3) << 4];
            }
            i12 += 3;
            i16 += 4;
        }
        return new String(cArr2);
    }
}
