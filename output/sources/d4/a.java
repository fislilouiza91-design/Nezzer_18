package d4;

import android.text.TextUtils;
import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import com.braintreepayments.api.c3;
import com.taobao.orange.OConstant;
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
            messageDigest.update(str.getBytes(OConstant.UTF_8));
            byte[] bArrDigest = messageDigest.digest();
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b12 : bArrDigest) {
                String hexString = Integer.toHexString(b12 & Draft_75.END_OF_FRAME);
                while (hexString.length() < 2) {
                    hexString = "0" + hexString;
                }
                stringBuffer.append(hexString);
            }
            return stringBuffer.toString();
        } catch (Exception e12) {
            TBSdkLog.e("mtopsdk.AVFSApiCache", null, "[getMd5] compute md5 value failed for source str=" + str, e12);
            return null;
        }
    }

    public static String b(String str) {
        return TextUtils.isEmpty(str) ? "mtop_apicache_" : android.taobao.windvane.embed.a.c("mtop_apicache_", str);
    }
}
