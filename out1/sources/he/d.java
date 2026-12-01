package he;

import anet.channel.util.ALog;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import u3.q;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {
    public static String a(String str, Object... objArr) {
        String str2;
        if (objArr == null || objArr.length == 0) {
            return str;
        }
        try {
            StringBuilder sb2 = new StringBuilder();
            if (str == null || str.isEmpty() || !str.contains("%")) {
                sb2.append(str);
                for (Object obj : objArr) {
                    sb2.append(" ");
                    sb2.append(obj);
                }
            } else {
                try {
                    str2 = String.format(str, objArr);
                } catch (Throwable unused) {
                    str2 = str;
                }
                sb2.append(str2);
            }
            return sb2.toString();
        } catch (Throwable unused2) {
            return str;
        }
    }

    public static String b(byte[] bArr, byte[] bArr2) {
        byte[] bArrDoFinal;
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "HmacSHA256");
            try {
                Mac mac = Mac.getInstance("HmacSHA256");
                mac.init(secretKeySpec);
                bArrDoFinal = mac.doFinal(bArr2);
            } catch (InvalidKeyException | NoSuchAlgorithmException unused) {
                bArrDoFinal = null;
            }
            return q.a(bArrDoFinal);
        } catch (Throwable th2) {
            ALog.e("awcn.HMacUtil", "hmacSha1Hex", null, "result", CodeInputView.EMPTY_TEXT, th2);
            return CodeInputView.EMPTY_TEXT;
        }
    }
}
