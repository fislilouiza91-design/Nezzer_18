package xx1;

import com.aliexpress.android.data.Trigger;
import com.huawei.hms.support.feature.result.CommonConstant;
import com.taobao.accs.common.Constants;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f73472a;

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(64);
        f73472a = concurrentHashMap;
        concurrentHashMap.put("x-sid", Constants.KEY_SID);
        concurrentHashMap.put("x-t", "t");
        concurrentHashMap.put("x-appkey", "appKey");
        concurrentHashMap.put("x-ttid", "ttid");
        concurrentHashMap.put("x-devid", "deviceId");
        concurrentHashMap.put("x-utdid", "utdid");
        concurrentHashMap.put("x-sign", "sign");
        concurrentHashMap.put("x-nq", "nq");
        concurrentHashMap.put("x-nettype", "netType");
        concurrentHashMap.put("x-pv", Trigger.ACTION_TYPE_PV);
        concurrentHashMap.put("x-uid", CommonConstant.KEY_UID);
        concurrentHashMap.put("x-umt", "umt");
        concurrentHashMap.put("x-reqbiz-ext", "reqbiz-ext");
        concurrentHashMap.put("x-router-id", "routerId");
        concurrentHashMap.put("x-place-id", "placeId");
        concurrentHashMap.put("x-open-biz", "open-biz");
        concurrentHashMap.put("x-mini-appkey", "mini-appkey");
        concurrentHashMap.put("x-req-appkey", "req-appkey");
        concurrentHashMap.put("x-open-biz-data", "open-biz-data");
        concurrentHashMap.put("x-act", CommonConstant.KEY_ACCESS_TOKEN);
        concurrentHashMap.put("x-mini-wua", "x-mini-wua");
        concurrentHashMap.put("x-app-conf-v", "x-app-conf-v");
        concurrentHashMap.put("x-exttype", "exttype");
        concurrentHashMap.put("x-extdata", "extdata");
        concurrentHashMap.put("x-features", "x-features");
        concurrentHashMap.put("x-page-name", "x-page-name");
        concurrentHashMap.put("x-page-url", "x-page-url");
        concurrentHashMap.put("x-page-mab", "x-page-mab");
        concurrentHashMap.put("x-app-ver", "x-app-ver");
        concurrentHashMap.put("x-orange-q", "x-orange-q");
        concurrentHashMap.put(MtopJSBridge.MtopJSParam.USER_AGENT, MtopJSBridge.MtopJSParam.USER_AGENT);
        concurrentHashMap.put("x-c-traceid", "x-c-traceid");
        concurrentHashMap.put("x-falco-id", "x-falco-id");
        concurrentHashMap.put("f-refer", "f-refer");
        concurrentHashMap.put("x-netinfo", "x-netinfo");
        concurrentHashMap.put("x-s-c", "x-s-c");
        concurrentHashMap.put("x-sgext", "x-sgext");
        concurrentHashMap.put("x-accept-stream", "x-accept-stream");
    }
}
