package com.huawei.hms.utils;

import com.huawei.hms.support.log.HMSLog;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class SHA256 {
    public static byte[] digest(byte[] bArr) {
        try {
            return MessageDigest.getInstance("SHA-256").digest(bArr);
        } catch (NoSuchAlgorithmException e12) {
            HMSLog.e("SHA256", "NoSuchAlgorithmException" + e12.getMessage());
            return new byte[0];
        }
    }

    public static byte[] digest(File file) throws Throwable {
        InputStream inputStream = null;
        BufferedInputStream bufferedInputStream = null;
        try {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file));
                try {
                    byte[] bArr = new byte[4096];
                    int i12 = 0;
                    while (true) {
                        int i13 = bufferedInputStream2.read(bArr);
                        if (i13 == -1) {
                            break;
                        }
                        messageDigest.update(bArr, 0, i13);
                        i12 += i13;
                    }
                    if (i12 > 0) {
                        byte[] bArrDigest = messageDigest.digest();
                        IOUtils.closeQuietly((InputStream) bufferedInputStream2);
                        return bArrDigest;
                    }
                    IOUtils.closeQuietly((InputStream) bufferedInputStream2);
                    inputStream = i12;
                } catch (IOException | NoSuchAlgorithmException unused) {
                    bufferedInputStream = bufferedInputStream2;
                    HMSLog.e("SHA256", "An exception occurred while computing file 'SHA-256'.");
                    IOUtils.closeQuietly((InputStream) bufferedInputStream);
                    inputStream = bufferedInputStream;
                } catch (Throwable th2) {
                    th = th2;
                    inputStream = bufferedInputStream2;
                    IOUtils.closeQuietly(inputStream);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException | NoSuchAlgorithmException unused2) {
        }
        return new byte[0];
    }
}
