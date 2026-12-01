package d4;

import android.text.TextUtils;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.braintreepayments.api.c3;
import java.security.MessageDigest;
import mtopsdk.common.util.TBSdkLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    public static String a(String str) {
        if (c3.c(str)) {
            return str;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes("utf-8"));
            byte[] bArrDigest = messageDigest.digest();
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b10 : bArrDigest) {
                String hexString = Integer.toHexString(b10 & 255);
                while (hexString.length() < 2) {
                    hexString = SplashScreen.track.spmD + hexString;
                }
                stringBuffer.append(hexString);
            }
            return stringBuffer.toString();
        } catch (Exception e10) {
            TBSdkLog.e("mtopsdk.AVFSApiCache", (String) null, "[getMd5] compute md5 value failed for source str=" + str, e10);
            return null;
        }
    }

    public static String b(String str) {
        return TextUtils.isEmpty(str) ? "mtop_apicache_" : android.taobao.windvane.embed.a.c("mtop_apicache_", str);
    }
}
