package ly1;

import com.huawei.hms.support.feature.result.CommonConstant;
import com.taobao.accs.common.Constants;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class h extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f61562a;

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(64);
        f61562a = concurrentHashMap;
        concurrentHashMap.put("x-sid", Constants.KEY_SID);
        concurrentHashMap.put("x-t", "t");
        concurrentHashMap.put("x-appkey", "appKey");
        concurrentHashMap.put("x-ttid", "ttid");
        concurrentHashMap.put("x-utdid", "utdid");
        concurrentHashMap.put("x-sign", "sign");
        concurrentHashMap.put("x-uid", CommonConstant.KEY_UID);
        concurrentHashMap.put("x-umt", "umt");
        concurrentHashMap.put("x-mini-wua", "x-mini-wua");
        concurrentHashMap.put("x-app-ver", "x-app-ver");
        concurrentHashMap.put(MtopJSBridge.MtopJSParam.USER_AGENT, MtopJSBridge.MtopJSParam.USER_AGENT);
        concurrentHashMap.put("x-falco-id", "x-falco-id");
        concurrentHashMap.put("x-sgext", "x-sgext");
        concurrentHashMap.put("x-ssr-pv", "ssr-pv");
        concurrentHashMap.put("x-service-unit", "x-service-unit");
        concurrentHashMap.put("x-service-domain", "x-service-domain");
        concurrentHashMap.put("x-service-ips", "x-service-ips");
        concurrentHashMap.put("x-service-token", "x-service-token");
        concurrentHashMap.put("x-device-level", "x-device-level");
    }
}
