package org.android.agoo.common;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class EncryptUtil {
    private static final String ALGORITHM_AES = "AES/CBC/PKCS5Padding";

    /* JADX INFO: renamed from: iv, reason: collision with root package name */
    private static byte[] f65000iv = {82, 22, 50, 44, -16, 124, -40, -114, -87, -40, 37, 23, -56, 23, -33, 75};
    private static ThreadLocal<Cipher> cipherThreadLocal = new ThreadLocal<>();
    private static final AlgorithmParameterSpec algorithmParameterSpec = new IvParameterSpec(f65000iv);

    public static final byte[] aesDecrypt(byte[] bArr, SecretKeySpec secretKeySpec, byte[] bArr2) throws IllegalArgumentException {
        try {
            return initCipher(secretKeySpec, bArr2, 2).doFinal(bArr);
        } catch (BadPaddingException e12) {
            throw new IllegalArgumentException("AES decrypt error:" + e12.getMessage(), e12);
        } catch (IllegalBlockSizeException e13) {
            throw new IllegalArgumentException("AES decrypt error:" + e13.getMessage(), e13);
        }
    }

    private static final Cipher getCipher() {
        Cipher cipher = cipherThreadLocal.get();
        if (cipher != null) {
            return cipher;
        }
        try {
            Cipher cipher2 = Cipher.getInstance(ALGORITHM_AES);
            cipherThreadLocal.set(cipher2);
            return cipher2;
        } catch (NoSuchAlgorithmException e12) {
            throw new RuntimeException("get Chipher error:" + e12.getMessage(), e12);
        } catch (NoSuchPaddingException e13) {
            throw new RuntimeException("get Chipher error:" + e13.getMessage(), e13);
        }
    }

    public static byte[] hexStringToByteArray(String str) {
        int length = str.length();
        byte[] bArr = new byte[length / 2];
        for (int i12 = 0; i12 < length; i12 += 2) {
            bArr[i12 / 2] = (byte) (Character.digit(str.charAt(i12 + 1), 16) + (Character.digit(str.charAt(i12), 16) << 4));
        }
        return bArr;
    }

    public static byte[] hmacSha1(byte[] bArr, byte[] bArr2) {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "HmacSHA1");
        try {
            Mac mac = Mac.getInstance("HmacSHA1");
            mac.init(secretKeySpec);
            return mac.doFinal(bArr2);
        } catch (Throwable th2) {
            throw new RuntimeException("HmacSHA1 Throwable", th2);
        }
    }

    private static final Cipher initCipher(SecretKeySpec secretKeySpec, byte[] bArr, int i12) {
        Cipher cipher = getCipher();
        try {
            cipher.init(i12, secretKeySpec, new IvParameterSpec(bArr));
            return cipher;
        } catch (IllegalArgumentException e12) {
            throw new RuntimeException("init Chipher error:" + e12.getMessage(), e12);
        } catch (InvalidAlgorithmParameterException e13) {
            throw new RuntimeException("init Chipher error:" + e13.getMessage(), e13);
        } catch (InvalidKeyException e14) {
            throw new RuntimeException("init Chipher error:" + e14.getMessage(), e14);
        }
    }

    public static final byte[] md5(byte[] bArr) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bArr);
            return messageDigest.digest();
        } catch (Throwable th2) {
            throw new RuntimeException("md5 value Throwable", th2);
        }
    }
}
