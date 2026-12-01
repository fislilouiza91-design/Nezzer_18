package yx1;

import anet.channel.session.h;
import com.braintreepayments.api.c3;
import com.taobao.orange.OConstant;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import mtopsdk.common.util.TBSdkLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a {
    public static String a(HashMap map) {
        if (map == null) {
            return null;
        }
        c3.c(OConstant.UTF_8);
        StringBuilder sb = new StringBuilder(64);
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            try {
                String strEncode = entry.getKey() != null ? URLEncoder.encode((String) entry.getKey(), OConstant.UTF_8) : null;
                String strEncode2 = entry.getValue() != null ? URLEncoder.encode((String) entry.getValue(), OConstant.UTF_8) : null;
                sb.append(strEncode);
                sb.append("=");
                sb.append((Object) strEncode2);
                if (it.hasNext()) {
                    sb.append("&");
                }
            } catch (Throwable th) {
                h.e(th, new StringBuilder("[createParamQueryStr]getQueryStr error ---"), "mtopsdk.NetworkConverterUtils", (String) null);
            }
        }
        return sb.toString();
    }

    public static URL b(String str, HashMap map) {
        if (c3.c(str)) {
            TBSdkLog.d("mtopsdk.NetworkConverterUtils", null, "[initUrl]baseUrl is blank,initUrl error");
            return null;
        }
        try {
            StringBuilder sb = new StringBuilder(str);
            if (map != null) {
                String strA = a(map);
                if (c3.e(strA) && !str.contains("?")) {
                    sb.append("?");
                    sb.append(strA);
                }
            }
            return new URL(sb.toString());
        } catch (Exception e) {
            TBSdkLog.e("mtopsdk.NetworkConverterUtils", null, "[initUrl] build fullUrl error", e);
            return null;
        }
    }
}
