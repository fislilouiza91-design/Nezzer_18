package yx1;

import android.taobao.windvane.jsbridge.utils.WVUtils;
import anet.channel.session.h;
import com.braintreepayments.api.c3;
import com.huawei.hms.framework.common.ContainerUtils;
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
        StringBuilder sb2 = new StringBuilder(64);
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            try {
                String strEncode = entry.getKey() != null ? URLEncoder.encode((String) entry.getKey(), OConstant.UTF_8) : null;
                String strEncode2 = entry.getValue() != null ? URLEncoder.encode((String) entry.getValue(), OConstant.UTF_8) : null;
                sb2.append(strEncode);
                sb2.append("=");
                sb2.append((Object) strEncode2);
                if (it.hasNext()) {
                    sb2.append(ContainerUtils.FIELD_DELIMITER);
                }
            } catch (Throwable th2) {
                h.e(th2, new StringBuilder("[createParamQueryStr]getQueryStr error ---"), "mtopsdk.NetworkConverterUtils", null);
            }
        }
        return sb2.toString();
    }

    public static URL b(String str, HashMap map) {
        if (c3.c(str)) {
            TBSdkLog.d("mtopsdk.NetworkConverterUtils", null, "[initUrl]baseUrl is blank,initUrl error");
            return null;
        }
        try {
            StringBuilder sb2 = new StringBuilder(str);
            if (map != null) {
                String strA = a(map);
                if (c3.e(strA) && !str.contains(WVUtils.URL_DATA_CHAR)) {
                    sb2.append(WVUtils.URL_DATA_CHAR);
                    sb2.append(strA);
                }
            }
            return new URL(sb2.toString());
        } catch (Exception e12) {
            TBSdkLog.e("mtopsdk.NetworkConverterUtils", null, "[initUrl] build fullUrl error", e12);
            return null;
        }
    }
}
