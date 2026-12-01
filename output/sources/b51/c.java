package b51;

import android.net.Uri;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.x;
import com.huawei.hms.framework.common.ContainerUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static String a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-904259891")) {
            return (String) iSurgeon.surgeon$dispatch("-904259891", new Object[]{str});
        }
        if (x.c(str)) {
            str = "H5AppPage";
        }
        int iIndexOf = str.indexOf(WVUtils.URL_DATA_CHAR);
        return iIndexOf > 0 ? str.substring(0, iIndexOf) : str;
    }

    public static Map<String, String> b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1402193338")) {
            return (Map) iSurgeon.surgeon$dispatch("1402193338", new Object[]{str});
        }
        HashMap map = new HashMap();
        if (x.f(str)) {
            String[] strArrSplit = str.split("#");
            if (strArrSplit.length > 1) {
                map.put("H5P_anchor", strArrSplit[1]);
            }
            String str2 = strArrSplit[0];
            if (str2.indexOf(WVUtils.URL_DATA_CHAR) > 0) {
                for (String str3 : str2.substring(strArrSplit[0].indexOf(WVUtils.URL_DATA_CHAR) + 1).split(ContainerUtils.FIELD_DELIMITER)) {
                    String[] strArrSplit2 = str3.split("=");
                    if (strArrSplit2.length >= 2) {
                        map.put("H5P_" + strArrSplit2[0], x.f(strArrSplit2[1]) ? strArrSplit2[1] : "_blank_");
                    } else {
                        map.put("H5P_" + strArrSplit2[0], "_blank_");
                    }
                }
            }
        }
        return map;
    }

    public static String c(String str) {
        int iIndexOf;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "685523190")) {
            return (String) iSurgeon.surgeon$dispatch("685523190", new Object[]{str});
        }
        return (!TextUtils.isEmpty(str) && str.contains(WVUtils.URL_DATA_CHAR) && (iIndexOf = str.indexOf(WVUtils.URL_DATA_CHAR)) > 0) ? str.substring(0, iIndexOf) : str;
    }

    public static boolean d(Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1582721401")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1582721401", new Object[]{uri})).booleanValue();
        }
        if (uri != null) {
            return com.aliexpress.service.utils.c.b(uri.getQueryParameter("_forceUseSystemWebView"));
        }
        return false;
    }
}
