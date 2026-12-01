package com.ta.audid.utils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ByteUtils {
    private static final String HEX = "0123456789ABCDEF";

    private static void appendHex(StringBuffer stringBuffer, byte b12) {
        stringBuffer.append(HEX.charAt((b12 >> 4) & 15));
        stringBuffer.append(HEX.charAt(b12 & 15));
    }

    public static long getLongByByte4(byte[] bArr) {
        return ((((long) bArr[0]) & 255) << 24) | ((((long) bArr[1]) & 255) << 16) | ((((long) bArr[2]) & 255) << 8) | (255 & ((long) bArr[3]));
    }

    public static String toHex(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer(bArr.length * 2);
        for (byte b12 : bArr) {
            appendHex(stringBuffer, b12);
        }
        return stringBuffer.toString();
    }
}
