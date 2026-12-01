package com.ta.audid.utils;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class MD5Utils {
    private static final String HMAC_MD5_PK = "QrMgt8GGYI6T52ZY5AnhtxkLzb8egpFn";
    private static final char[] hexChar = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static String getHmacMd5Hex(String str) {
        return getHmacMd5Hex(getHmacMd5Key(), str);
    }

    private static String getHmacMd5Key() {
        byte[] bytes = HMAC_MD5_PK.getBytes();
        for (byte b12 = 0; b12 < 32; b12 = (byte) (b12 + 1)) {
            try {
                bytes[b12] = (byte) (bytes[b12] + b12);
            } catch (Exception unused) {
                return null;
            }
        }
        return toHexString(bytes);
    }

    private static byte[] getHmacSHA256(byte[] bArr, byte[] bArr2) throws NoSuchAlgorithmException {
        byte[] bArr3 = new byte[64];
        byte[] bArr4 = new byte[64];
        for (int i12 = 0; i12 < 64; i12++) {
            bArr3[i12] = 54;
            bArr4[i12] = 92;
        }
        byte[] bArr5 = new byte[64];
        if (bArr.length > 64) {
            bArr = md5(bArr);
        }
        for (int i13 = 0; i13 < bArr.length; i13++) {
            bArr5[i13] = bArr[i13];
        }
        if (bArr.length < 64) {
            for (int length = bArr.length; length < 64; length++) {
                bArr5[length] = 0;
            }
        }
        byte[] bArr6 = new byte[64];
        for (int i14 = 0; i14 < 64; i14++) {
            bArr6[i14] = (byte) (bArr5[i14] ^ bArr3[i14]);
        }
        byte[] bArr7 = new byte[bArr2.length + 64];
        for (int i15 = 0; i15 < 64; i15++) {
            bArr7[i15] = bArr6[i15];
        }
        for (int i16 = 0; i16 < bArr2.length; i16++) {
            bArr7[i16 + 64] = bArr2[i16];
        }
        byte[] bArrMd5 = md5(bArr7);
        byte[] bArr8 = new byte[64];
        for (int i17 = 0; i17 < 64; i17++) {
            bArr8[i17] = (byte) (bArr5[i17] ^ bArr4[i17]);
        }
        byte[] bArr9 = new byte[bArrMd5.length + 64];
        for (int i18 = 0; i18 < 64; i18++) {
            bArr9[i18] = bArr8[i18];
        }
        for (int i19 = 0; i19 < bArrMd5.length; i19++) {
            bArr9[i19 + 64] = bArrMd5[i19];
        }
        return md5(bArr9);
    }

    private static byte[] md5(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bArr);
            return messageDigest.digest();
        } catch (Exception e12) {
            UtdidLogger.e("", e12, new Object[0]);
            return null;
        }
    }

    private static String toHexString(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder(bArr.length * 2);
        for (int i12 = 0; i12 < bArr.length; i12++) {
            char[] cArr = hexChar;
            sb2.append(cArr[(bArr[i12] & 240) >>> 4]);
            sb2.append(cArr[bArr[i12] & 15]);
        }
        return sb2.toString();
    }

    private static String getHmacMd5Hex(String str, String str2) {
        try {
            byte[] hmacSHA256 = getHmacSHA256(str.getBytes(), str2.getBytes());
            return hmacSHA256 != null ? toHexString(hmacSHA256) : "0000000000000000";
        } catch (Exception e12) {
            UtdidLogger.d("", e12);
            return "0000000000000000";
        }
    }
}
