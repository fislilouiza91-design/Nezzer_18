package c1;

import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {
    public static String a(String str, byte[] bArr) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance(str).digest(bArr);
            StringBuilder sb2 = new StringBuilder(128);
            if (bArrDigest == null || bArrDigest.length <= 0) {
                return null;
            }
            for (byte b10 : bArrDigest) {
                String hexString = Integer.toHexString(b10 & 255);
                if (hexString.length() < 2) {
                    sb2.append(0);
                }
                sb2.append(hexString);
            }
            return sb2.toString();
        } catch (GeneralSecurityException e10) {
            throw new IllegalStateException("Security exception", e10);
        }
    }

    public static String b(String str) {
        if (str == null) {
            return null;
        }
        try {
            return a("MD5", str.getBytes("utf-8"));
        } catch (UnsupportedEncodingException e10) {
            e10.printStackTrace();
            return null;
        }
    }
}
