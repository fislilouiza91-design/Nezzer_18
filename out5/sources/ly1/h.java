package ly1;

import com.taobao.orange.OConstant;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class h extends a {
    public static final ConcurrentHashMap a;

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(64);
        a = concurrentHashMap;
        concurrentHashMap.put("x-sid", "sid");
        concurrentHashMap.put("x-t", "t");
        concurrentHashMap.put("x-appkey", OConstant.KEY_APPKEY);
        concurrentHashMap.put("x-ttid", MtopJSBridge.MtopJSParam.TTID);
        concurrentHashMap.put("x-utdid", "utdid");
        concurrentHashMap.put("x-sign", "sign");
        concurrentHashMap.put("x-uid", "uid");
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
