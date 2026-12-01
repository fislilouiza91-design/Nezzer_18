package yl1;

import am1.d;
import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {
    public static final String[] a = {"SHA-256", "SHA-384", "SHA-512"};

    public static String a(String str) {
        byte[] bytes;
        byte[] bArrDigest;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty("SHA-256")) {
            return "";
        }
        String[] strArr = a;
        for (int i = 0; i < 3; i++) {
            if (strArr[i].equals("SHA-256")) {
                try {
                    bytes = str.getBytes("UTF-8");
                } catch (UnsupportedEncodingException unused) {
                    bytes = new byte[0];
                }
                if (bytes == null || TextUtils.isEmpty("SHA-256")) {
                    bArrDigest = new byte[0];
                } else {
                    for (int i2 = 0; i2 < 3; i2++) {
                        if (strArr[i2].equals("SHA-256")) {
                            try {
                                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                                messageDigest.update(bytes);
                                bArrDigest = messageDigest.digest();
                            } catch (NoSuchAlgorithmException unused2) {
                                bArrDigest = new byte[0];
                            }
                        }
                    }
                    bArrDigest = new byte[0];
                }
                return d.b(bArrDigest);
            }
        }
        return "";
    }
}
