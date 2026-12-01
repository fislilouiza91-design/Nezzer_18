package com.taobao.android.ultron.datamodel.cache.db;

import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class Utils {
    private static final long INITIALCRC = -1;
    private static final long POLY64REV = -7661587058870466123L;
    private static long[] sCrcTable = new long[256];

    static {
        for (int i12 = 0; i12 < 256; i12++) {
            long j12 = i12;
            for (int i13 = 0; i13 < 8; i13++) {
                j12 = (j12 >> 1) ^ ((((int) j12) & 1) != 0 ? POLY64REV : 0L);
            }
            sCrcTable[i12] = j12;
        }
    }

    public static void assertTrue(boolean z12) {
        if (!z12) {
            throw new AssertionError();
        }
    }

    public static long crc64Long(String str) {
        if (str == null || str.length() == 0) {
            return 0L;
        }
        return crc64Long(getBytes(str));
    }

    public static byte[] getBytes(String str) {
        byte[] bArr = new byte[str.length() * 2];
        int i12 = 0;
        for (char c12 : str.toCharArray()) {
            int i13 = i12 + 1;
            bArr[i12] = (byte) (c12 & 255);
            i12 += 2;
            bArr[i13] = (byte) (c12 >> '\b');
        }
        return bArr;
    }

    public static long crc64Long(byte[] bArr) {
        long j12 = -1;
        for (byte b12 : bArr) {
            j12 = (j12 >> 8) ^ sCrcTable[(((int) j12) ^ b12) & CommonSearchBar.STROKE_ALPHA_OPAQUE];
        }
        return j12;
    }
}
