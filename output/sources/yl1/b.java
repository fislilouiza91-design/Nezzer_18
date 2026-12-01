package yl1;

import am1.d;
import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f74585a = {"SHA-256", "SHA-384", "SHA-512"};

    public static String a(String str) {
        byte[] bytes;
        byte[] bArrDigest;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty("SHA-256")) {
            return "";
        }
        String[] strArr = f74585a;
        for (int i12 = 0; i12 < 3; i12++) {
            if (strArr[i12].equals("SHA-256")) {
                try {
                    bytes = str.getBytes("UTF-8");
                } catch (UnsupportedEncodingException unused) {
                    bytes = new byte[0];
                }
                if (bytes == null || TextUtils.isEmpty("SHA-256")) {
                    bArrDigest = new byte[0];
                } else {
                    for (int i13 = 0; i13 < 3; i13++) {
                        if (strArr[i13].equals("SHA-256")) {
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
