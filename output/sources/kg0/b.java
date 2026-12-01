package kg0;

import android.util.Base64;
import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import com.taobao.orange.OConstant;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.android.spdy.spduLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class b {
    public static String a(String str, String str2) {
        try {
            byte[] bArrC = c(str);
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArrC, "AES");
            IvParameterSpec ivParameterSpec = new IvParameterSpec(bArrC);
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, secretKeySpec, ivParameterSpec);
            return new String(cipher.doFinal(Base64.decode(str2.getBytes(Charset.forName("UTF-8")), 0)), Charset.forName("UTF-8"));
        } catch (Throwable th2) {
            spduLog.Tloge("tnetsdk.SecurityHelper", null, "decrypt fail", "e", th2);
            return null;
        }
    }

    public static String b(String str, String str2) {
        try {
            byte[] bArrC = c(str);
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArrC, "AES");
            IvParameterSpec ivParameterSpec = new IvParameterSpec(bArrC);
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(1, secretKeySpec, ivParameterSpec);
            return Base64.encodeToString(cipher.doFinal(str2.getBytes(Charset.forName("UTF-8"))), 0);
        } catch (Throwable th2) {
            spduLog.Tloge("tnetsdk.SecurityHelper", null, "encrypt fail", "e", th2);
            return null;
        }
    }

    public static byte[] c(String str) {
        String string = null;
        if (str != null) {
            try {
                byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(str.getBytes(OConstant.UTF_8));
                if (bArrDigest != null && bArrDigest.length > 0) {
                    StringBuilder sb2 = new StringBuilder("");
                    for (byte b12 : bArrDigest) {
                        if (Integer.toHexString(b12 & Draft_75.END_OF_FRAME).length() < 2) {
                            sb2.append('0');
                        }
                        sb2.append((int) b12);
                    }
                    string = sb2.toString();
                }
            } catch (Exception unused) {
            }
        }
        return string.substring(0, 16).getBytes();
    }
}
