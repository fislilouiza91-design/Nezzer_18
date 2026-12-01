package com.alibaba.aliexpress.gundam.ocean;

import androidx.room.RoomDatabase;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Random;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Random f7786a = new Random();

    public static String a() {
        byte[] bArr;
        ISurgeon iSurgeon = $surgeonFlag;
        int i10 = 0;
        if (InstrumentAPI.support(iSurgeon, "259449228")) {
            return (String) iSurgeon.surgeon$dispatch("259449228", new Object[0]);
        }
        long jLongValue = Long.valueOf(String.valueOf(System.currentTimeMillis()).substring(3)).longValue();
        int iNextInt = f7786a.nextInt(RoomDatabase.MAX_BIND_PARAMETER_CNT) + 1;
        long jLongValue2 = Long.valueOf(new StringBuilder(jLongValue + CodeInputView.EMPTY_TEXT + iNextInt + (((int) ((jLongValue % ((long) iNextInt)) % 9)) + 1)).reverse().toString()).longValue();
        char[] cArr = com.aliexpress.service.utils.b.a;
        if (jLongValue2 == 0) {
            return new String(new char[]{cArr[0]});
        }
        if (jLongValue2 == 0) {
            bArr = new byte[]{0};
        } else {
            byte[] bArr2 = new byte[8];
            int i11 = -1;
            for (int i12 = 0; i12 < 8; i12++) {
                byte b10 = (byte) (jLongValue2 >>> (56 - (i12 * 8)));
                bArr2[i12] = b10;
                if (i11 == -1 && b10 != 0) {
                    i11 = i12;
                }
            }
            int i13 = 8 - i11;
            byte[] bArr3 = new byte[i13];
            System.arraycopy(bArr2, i11, bArr3, 0, i13);
            bArr = bArr3;
        }
        char[] cArr2 = new char[((bArr.length * 8) + 5) / 6];
        int i14 = 0;
        while (i10 < bArr.length) {
            byte b11 = bArr[i10];
            cArr2[i14] = cArr[(b11 & 252) >>> 2];
            int i15 = i10 + 1;
            if (bArr.length > i15) {
                byte b12 = bArr[i15];
                cArr2[i14 + 1] = cArr[((b11 & 3) << 4) | ((b12 & 240) >>> 4)];
                int i16 = i10 + 2;
                if (bArr.length > i16) {
                    byte b13 = bArr[i16];
                    cArr2[i14 + 2] = cArr[((b12 & 15) << 2) | ((b13 & 192) >>> 6)];
                    cArr2[i14 + 3] = cArr[b13 & 63];
                } else {
                    cArr2[i14 + 2] = cArr[(b12 & 15) << 2];
                }
            } else {
                cArr2[i14 + 1] = cArr[(b11 & 3) << 4];
            }
            i10 += 3;
            i14 += 4;
        }
        return new String(cArr2);
    }
}
