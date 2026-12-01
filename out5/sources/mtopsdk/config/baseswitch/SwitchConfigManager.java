package mtopsdk.config.baseswitch;

import anet.channel.session.h;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.parser.Feature;
import com.braintreepayments.api.c3;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.common.util.d;
import tx1.b;
import tx1.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class SwitchConfigManager {
    public static SwitchConfigManager a;

    /* JADX INFO: renamed from: mtopsdk.config.baseswitch.SwitchConfigManager$1, reason: invalid class name */
    public class AnonymousClass1 extends TypeReference<Map<String, String>> {
    }

    /* JADX INFO: renamed from: mtopsdk.config.baseswitch.SwitchConfigManager$2, reason: invalid class name */
    public class AnonymousClass2 extends TypeReference<Map<String, String>> {
    }

    public static void a() {
        if (TBSdkLog.h(TBSdkLog.LogEnable.DebugEnable)) {
            TBSdkLog.b("mtopsdk.SwitchConfigManager", null, "[updateAllowPageUrlCutApiConfig] called");
        }
        if (c3.e(d.b().r)) {
            try {
                List array = JSON.parseArray(d.b().r, String.class);
                if (array != null) {
                    c.q.d = new HashSet(array);
                }
            } catch (Throwable th) {
                TBSdkLog.e("mtopsdk.SwitchConfigManager", null, "[updateAllowPageUrlCutApiConfig]parse and update allowPageUrlCutApiList error.", th);
            }
            if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.g("mtopsdk.SwitchConfigManager", null, "[updateAllowPageUrlCutApiConfig]parse and update allowPageUrlCutApiList succeed");
            }
        }
    }

    public static void b() {
        if (TBSdkLog.h(TBSdkLog.LogEnable.DebugEnable)) {
            TBSdkLog.b("mtopsdk.SwitchConfigManager", null, "[updateAllowRefererCutApiConfig] called");
        }
        if (c3.e(d.b().s)) {
            try {
                List array = JSON.parseArray(d.b().s, String.class);
                if (array != null) {
                    c.q.e = new HashSet(array);
                }
            } catch (Throwable th) {
                TBSdkLog.e("mtopsdk.SwitchConfigManager", null, "[updateAllowRefererCutApiConfig]parse and update allowRefererCutApiList error.", th);
            }
            if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.g("mtopsdk.SwitchConfigManager", null, "[updateAllowRefererCutApiConfig]parse and update allowRefererCutApiList succeed");
            }
        }
    }

    public static void c() {
        if (TBSdkLog.h(TBSdkLog.LogEnable.DebugEnable)) {
            TBSdkLog.b("mtopsdk.SwitchConfigManager", null, "[updateDegradeApiCacheList]updateDegradeApiCacheList called");
        }
        if (c3.e(d.b().m)) {
            try {
                List array = JSON.parseArray(d.b().m, String.class);
                if (array != null) {
                    c.q.a = new HashSet(array);
                }
            } catch (Throwable th) {
                TBSdkLog.e("mtopsdk.SwitchConfigManager", null, "[updateDegradeApiCacheList]parse and update degradeApiCacheList error.", th);
            }
            if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.g("mtopsdk.SwitchConfigManager", null, "[updateDegradeApiCacheList]parse and update degradeApiCacheList succeed");
            }
        }
        if (TBSdkLog.h(TBSdkLog.LogEnable.DebugEnable)) {
            TBSdkLog.b("mtopsdk.SwitchConfigManager", null, "[updateRemoveCacheBlockList]updateRemoveCacheBlockList called");
        }
        if (c3.e(d.b().n)) {
            try {
                List array2 = JSON.parseArray(d.b().n, String.class);
                if (array2 != null) {
                    for (int i = 0; i < array2.size(); i++) {
                        String str = (String) array2.get(i);
                        boolean zB = b.b(str);
                        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                            TBSdkLog.g("mtopsdk.SwitchConfigManager", null, "[updateRemoveCacheBlockList]removeCacheBlock result=" + zB + ",blockName=" + str);
                        }
                    }
                }
            } catch (Throwable th2) {
                TBSdkLog.e("mtopsdk.SwitchConfigManager", null, "[updateRemoveCacheBlockList]parse and update removeCacheBlockList error.", th2);
            }
        }
    }

    public static void d() {
        if (TBSdkLog.h(TBSdkLog.LogEnable.DebugEnable)) {
            TBSdkLog.b("mtopsdk.SwitchConfigManager", null, "[updateDegradeBizErrorMappingApiList]updateDegradeBizErrorMappingApiList called");
        }
        if (c3.e(d.b().o)) {
            try {
                List array = JSON.parseArray(d.b().o, String.class);
                if (array != null) {
                    c.q.b = new HashSet(array);
                }
            } catch (Throwable th) {
                TBSdkLog.e("mtopsdk.SwitchConfigManager", null, "[updateDegradeBizErrorMappingApiList]parse and update degradeBizErrorMappingApiList error.", th);
            }
            if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.g("mtopsdk.SwitchConfigManager", null, "[updateDegradeBizErrorMappingApiList]parse and update degradeBizErrorMappingApiList succeed");
            }
        }
        if (TBSdkLog.h(TBSdkLog.LogEnable.DebugEnable)) {
            TBSdkLog.b("mtopsdk.SwitchConfigManager", null, "[updateErrorMappingMsgMap]updateErrorMappingMsgMap called");
        }
        if (c3.e(d.b().w)) {
            try {
                Map map = (Map) JSON.parseObject(d.b().w, new AnonymousClass2(), new Feature[0]);
                if (map != null) {
                    for (Map.Entry entry : map.entrySet()) {
                        if (c3.e((String) entry.getKey()) && c3.e((String) entry.getValue())) {
                            c.v.put(entry.getKey(), entry.getValue());
                        }
                    }
                }
            } catch (Throwable th2) {
                TBSdkLog.e("mtopsdk.SwitchConfigManager", null, "[updateErrorMappingMsgMap]update ErrorMappingMsgMap error.", th2);
            }
            if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.g("mtopsdk.SwitchConfigManager", null, "[updateErrorMappingMsgMap]parse and update ErrorMappingMsgMap succeed.remoteErrorMappingMsgMap=");
            }
        }
    }

    public static void e() {
        if (TBSdkLog.h(TBSdkLog.LogEnable.DebugEnable)) {
            TBSdkLog.b("mtopsdk.SwitchConfigManager", null, "updateIndividualApiLockIntervalMap called");
        }
        c cVar = c.q;
        ConcurrentHashMap concurrentHashMap = c.u;
        if (!concurrentHashMap.isEmpty()) {
            concurrentHashMap.clear();
        }
        if (c3.c(d.b().l)) {
            return;
        }
        try {
            Map map = (Map) JSON.parseObject(d.b().l, new AnonymousClass1(), new Feature[0]);
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    if (c3.e((String) entry.getKey())) {
                        concurrentHashMap.put(((String) entry.getKey()).toLowerCase(Locale.US), entry.getValue());
                    }
                }
            }
        } catch (Throwable th) {
            h.e(th, new StringBuilder("[updateIndividualApiLockIntervalMap] deSerialize intervalStr error.---"), "mtopsdk.SwitchConfigManager", (String) null);
        }
        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.g("mtopsdk.SwitchConfigManager", null, "[updateIndividualApiLockIntervalMap]parse and update individual ApiLock Interval Map succeed");
        }
    }

    public static void f() {
        if (TBSdkLog.h(TBSdkLog.LogEnable.DebugEnable)) {
            TBSdkLog.b("mtopsdk.SwitchConfigManager", null, "[updateSwitchToPostApiConfig] called");
        }
        if (c3.e(d.b().q)) {
            try {
                List array = JSON.parseArray(d.b().q, String.class);
                if (array != null) {
                    c.q.c = new HashSet(array);
                }
            } catch (Throwable th) {
                TBSdkLog.e("mtopsdk.SwitchConfigManager", null, "[updateSwitchToPostApiConfig]parse and update allowSwitchPostApiList error.", th);
            }
            if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.g("mtopsdk.SwitchConfigManager", null, "[updateSwitchToPostApiConfig]parse and update allowSwitchPostApiList succeed");
            }
        }
    }
}
