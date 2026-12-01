package c1;

import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import com.taobao.orange.OConstant;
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
            for (byte b12 : bArrDigest) {
                String hexString = Integer.toHexString(b12 & Draft_75.END_OF_FRAME);
                if (hexString.length() < 2) {
                    sb2.append(0);
                }
                sb2.append(hexString);
            }
            return sb2.toString();
        } catch (GeneralSecurityException e12) {
            throw new IllegalStateException("Security exception", e12);
        }
    }

    public static String b(String str) {
        if (str == null) {
            return null;
        }
        try {
            return a("MD5", str.getBytes(OConstant.UTF_8));
        } catch (UnsupportedEncodingException e12) {
            e12.printStackTrace();
            return null;
        }
    }
}
