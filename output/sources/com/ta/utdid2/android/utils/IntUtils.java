package com.ta.utdid2.android.utils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class IntUtils {
    public static byte[] getBytes(int i12) {
        return new byte[]{(byte) ((i12 >> 24) % 256), (byte) ((i12 >> 16) % 256), (byte) ((i12 >> 8) % 256), (byte) (i12 % 256)};
    }

    public static byte[] getBytes(byte[] bArr, int i12) {
        if (bArr.length != 4) {
            return null;
        }
        bArr[3] = (byte) (i12 % 256);
        bArr[2] = (byte) ((i12 >> 8) % 256);
        bArr[1] = (byte) ((i12 >> 16) % 256);
        bArr[0] = (byte) ((i12 >> 24) % 256);
        return bArr;
    }
}
