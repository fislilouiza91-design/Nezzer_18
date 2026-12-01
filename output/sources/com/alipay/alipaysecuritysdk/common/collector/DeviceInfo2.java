package com.alipay.alipaysecuritysdk.common.collector;

import android.content.Context;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import java.io.ByteArrayInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateFactory;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class DeviceInfo2 {
    public static byte[] getApkKeyHashBytes(Context context, String str) throws NoSuchAlgorithmException, CertificateEncodingException {
        byte[] encoded = CertificateFactory.getInstance("X509").generateCertificate(new ByteArrayInputStream(context.getPackageManager().getPackageInfo(str, 64).signatures[0].toByteArray())).getEncoded();
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
        messageDigest.update(encoded);
        return messageDigest.digest();
    }

    public static byte[] getHeader(Context context, int i12) {
        try {
            byte[] apkKeyHashBytes = getApkKeyHashBytes(context, context.getPackageName());
            byte[] bytes = context.getPackageName().getBytes();
            int length = apkKeyHashBytes.length;
            int length2 = bytes.length;
            int i13 = length + 12;
            int i14 = i13 + length2;
            byte[] bArr = new byte[i14 + 4];
            System.arraycopy(toBytes(1), 0, bArr, 0, 4);
            System.arraycopy(toBytes(length), 0, bArr, 4, 4);
            System.arraycopy(apkKeyHashBytes, 0, bArr, 8, length);
            System.arraycopy(toBytes(length2), 0, bArr, length + 8, 4);
            System.arraycopy(bytes, 0, bArr, i13, length2);
            System.arraycopy(toBytes(i12), 0, bArr, i14, 4);
            return bArr;
        } catch (Exception unused) {
            return null;
        }
    }

    public static byte[] toBytes(int i12) {
        byte[] bArr = new byte[4];
        write(i12, bArr, 0);
        return bArr;
    }

    public static void write(int i12, byte[] bArr, int i13) {
        bArr[i13] = (byte) (i12 & CommonSearchBar.STROKE_ALPHA_OPAQUE);
        bArr[i13 + 1] = (byte) ((i12 >> 8) & CommonSearchBar.STROKE_ALPHA_OPAQUE);
        bArr[i13 + 2] = (byte) ((i12 >> 16) & CommonSearchBar.STROKE_ALPHA_OPAQUE);
        bArr[i13 + 3] = (byte) ((i12 >> 24) & CommonSearchBar.STROKE_ALPHA_OPAQUE);
    }
}
