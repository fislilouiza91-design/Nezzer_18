package com.taobao.android.tlog.protocol.utils;

import java.security.MessageDigest;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class MD5Utils {
    public static String encrypt(byte[] bArr) {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bArr);
            byte[] bArrDigest = messageDigest.digest();
            char[] cArr2 = new char[bArrDigest.length * 2];
            int i12 = 0;
            for (byte b12 : bArrDigest) {
                int i13 = i12 + 1;
                cArr2[i12] = cArr[(b12 >>> 4) & 15];
                i12 += 2;
                cArr2[i13] = cArr[b12 & 15];
            }
            return new String(cArr2);
        } catch (Exception e12) {
            e12.printStackTrace();
            return null;
        }
    }
}
