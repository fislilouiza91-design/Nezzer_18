package com.taobao.alivfssdk.utils;

import android.util.Base64;
import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import m0.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class EncryptUtils {
    private static String CIPHER_ALGORITHM = "AES/CFB8/NoPadding";
    private static String KEY_ALGORITHM = "AES";
    private static String PASSWORD_HASH_ALGORITHM = "SHA-256";

    private static Cipher buildCipher(String str, int i12) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, UnsupportedEncodingException {
        Cipher cipher = Cipher.getInstance(CIPHER_ALGORITHM);
        Key keyBuildKey = buildKey(str);
        int blockSize = cipher.getBlockSize();
        byte[] bArr = new byte[blockSize];
        for (int i13 = 0; i13 < blockSize; i13++) {
            bArr[i13] = 0;
        }
        try {
            cipher.init(i12, keyBuildKey, new IvParameterSpec(bArr));
            return cipher;
        } catch (InvalidAlgorithmParameterException e12) {
            e12.printStackTrace();
            return null;
        }
    }

    private static Key buildKey(String str) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        MessageDigest messageDigest = MessageDigest.getInstance(PASSWORD_HASH_ALGORITHM);
        messageDigest.update(str.getBytes("UTF-8"));
        return new SecretKeySpec(messageDigest.digest(), KEY_ALGORITHM);
    }

    private static byte[] createChecksum(File file) throws Exception {
        int i12;
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                byte[] bArr = new byte[1024];
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                do {
                    i12 = fileInputStream2.read(bArr);
                    if (i12 > 0) {
                        messageDigest.update(bArr, 0, i12);
                    }
                } while (i12 != -1);
                byte[] bArrDigest = messageDigest.digest();
                fileInputStream2.close();
                return bArrDigest;
            } catch (Throwable th2) {
                th = th2;
                fileInputStream = fileInputStream2;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static String getBase64(String str) {
        return new String(Base64.encode(str.getBytes(), 11));
    }

    public static String getFromBase64(String str) {
        return new String(Base64.decode(str.getBytes(), 11));
    }

    public static String md5(File file) {
        if (file != null && file.exists()) {
            try {
                String string = "";
                for (byte b12 : createChecksum(file)) {
                    StringBuilder sbA = b.a(string);
                    sbA.append(Integer.toString((b12 & Draft_75.END_OF_FRAME) + 256, 16).substring(1));
                    string = sbA.toString();
                }
                return string;
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
        return null;
    }

    public static InputStream newCipherInputStream(String str, InputStream inputStream) throws Exception {
        return new CipherInputStream(inputStream, buildCipher(str, 2));
    }

    public static OutputStream newCipherOutputStream(String str, OutputStream outputStream) throws Exception {
        return new CipherOutputStream(outputStream, buildCipher(str, 1));
    }

    public static String md5(String str) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(str.getBytes("UTF-8"));
            StringBuilder sb2 = new StringBuilder(bArrDigest.length * 2);
            for (byte b12 : bArrDigest) {
                int i12 = b12 & Draft_75.END_OF_FRAME;
                if (i12 < 16) {
                    sb2.append('0');
                }
                sb2.append(Integer.toHexString(i12));
            }
            return sb2.toString();
        } catch (UnsupportedEncodingException e12) {
            throw new RuntimeException("Huh, UTF-8 should be supported?", e12);
        } catch (NoSuchAlgorithmException e13) {
            throw new RuntimeException("Huh, MD5 should be supported?", e13);
        }
    }

    public static String md5(byte[] bArr) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(bArr);
            StringBuilder sb2 = new StringBuilder(bArrDigest.length * 2);
            for (byte b12 : bArrDigest) {
                int i12 = b12 & Draft_75.END_OF_FRAME;
                if (i12 < 16) {
                    sb2.append('0');
                }
                sb2.append(Integer.toHexString(i12));
            }
            return sb2.toString();
        } catch (NoSuchAlgorithmException e12) {
            throw new RuntimeException("Huh, MD5 should be supported?", e12);
        }
    }
}
