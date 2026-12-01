package ly1;

import android.taobao.windvane.extra.uc.m;
import com.taobao.orange.OConstant;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.domain.EnvModeEnum;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: ly1.a$a, reason: collision with other inner class name */
    public static /* synthetic */ class C0756a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f61549a;

        static {
            int[] iArr = new int[EnvModeEnum.values().length];
            f61549a = iArr;
            try {
                iArr[EnvModeEnum.ONLINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f61549a[EnvModeEnum.PREPARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f61549a[EnvModeEnum.TEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f61549a[EnvModeEnum.TEST_SANDBOX.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static Map a(HashMap map, Map map2) {
        ConcurrentHashMap concurrentHashMap = h.f61562a;
        if (concurrentHashMap == null) {
            TBSdkLog.d("ssr.AbstractSsrNetworkConverter", null, "[buildRequestHeaders]headerConversionMap is null,buildRequestHeaders error.");
            return map2;
        }
        HashMap map3 = new HashMap(64);
        if (map2 != null) {
            for (Map.Entry entry : map2.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                if (MtopJSBridge.MtopJSParam.USER_AGENT.equalsIgnoreCase(str)) {
                    str = MtopJSBridge.MtopJSParam.USER_AGENT;
                }
                map3.put(str, str2);
            }
        }
        for (Map.Entry entry2 : concurrentHashMap.entrySet()) {
            String str3 = (String) entry2.getKey();
            String str4 = (String) map.remove(entry2.getValue());
            if (str4 != null) {
                try {
                    map3.put(str3, URLEncoder.encode(str4, OConstant.UTF_8));
                } catch (Exception unused) {
                    TBSdkLog.d("ssr.AbstractSsrNetworkConverter", null, m.a("[buildRequestHeaders]urlEncode ", str3, "=", str4, "error"));
                }
            }
        }
        String str5 = (String) map.remove("lng");
        String str6 = (String) map.remove("lat");
        if (str5 != null && str6 != null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str5);
            sb2.append(",");
            sb2.append(str6);
            try {
                map3.put("x-location", URLEncoder.encode(sb2.toString(), OConstant.UTF_8));
            } catch (Exception unused2) {
                TBSdkLog.d("ssr.AbstractSsrNetworkConverter", null, "[buildRequestHeaders]urlEncode x-location=" + sb2.toString() + "error");
            }
        }
        return map3;
    }
}
