package com.ta.utdid2.android.utils;

import com.ta.audid.utils.RC4;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AESUtils {
    private static final String IV = "IUQSvE6r1TfFPdPEjfklLw==";

    private static void appendHex(StringBuffer stringBuffer, byte b12) {
        stringBuffer.append("0123456789ABCDEF".charAt((b12 >> 4) & 15));
        stringBuffer.append("0123456789ABCDEF".charAt(b12 & 15));
    }

    public static String decrypt(String str) {
        try {
            return new String(decrypt(getRawKey(), toByte(str)));
        } catch (Exception unused) {
            return null;
        }
    }

    public static String encrypt(String str) {
        byte[] bArrEncrypt;
        try {
            bArrEncrypt = encrypt(getRawKey(), str.getBytes());
        } catch (Exception unused) {
            bArrEncrypt = null;
        }
        if (bArrEncrypt != null) {
            return toHex(bArrEncrypt);
        }
        return null;
    }

    private static byte[] getIvBytes() {
        try {
            byte[] bArrDecode = Base64.decode(IV.getBytes("UTF-8"), 2);
            if (bArrDecode != null) {
                return RC4.rc4(bArrDecode);
            }
        } catch (Exception unused) {
        }
        return new byte[16];
    }

    private static byte[] getRawKey() throws Exception {
        return RC4.rc4(new byte[]{33, 83, -50, -89, -84, -114, 80, 99, 10, 63, 22, -65, -11, 30, 101, -118});
    }

    private static byte[] toByte(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i12 = 0; i12 < length; i12++) {
            int i13 = i12 * 2;
            bArr[i12] = Integer.valueOf(str.substring(i13, i13 + 2), 16).byteValue();
        }
        return bArr;
    }

    private static String toHex(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer(bArr.length * 2);
        for (byte b12 : bArr) {
            appendHex(stringBuffer, b12);
        }
        return stringBuffer.toString();
    }

    private static byte[] encrypt(byte[] bArr, byte[] bArr2) throws Exception {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(1, secretKeySpec, new IvParameterSpec(getIvBytes()));
        return cipher.doFinal(bArr2);
    }

    private static byte[] decrypt(byte[] bArr, byte[] bArr2) throws Exception {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(2, secretKeySpec, new IvParameterSpec(getIvBytes()));
        return cipher.doFinal(bArr2);
    }
}
