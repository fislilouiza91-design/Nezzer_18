package l30;

import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.track.module.OnePopModule;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import com.aliexpress.android.globalhouyi.trigger.Event;
import com.aliexpress.android.globalhouyi.trigger.k;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.HashMap;
import java.util.Map;
import t30.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(BaseConfigItem baseConfigItem, Event event, OnePopModule onePopModule, String str, Map<String, String> map) {
        boolean z = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "700634358")) {
            iSurgeon.surgeon$dispatch("700634358", new Object[]{baseConfigItem, event, onePopModule, str, map});
            return;
        }
        if (map == null) {
            map = new HashMap<>();
        }
        try {
            map.put("uuid", baseConfigItem.uuid);
            map.put("indexId", baseConfigItem.indexID);
            map.put("pageName", event.curPage);
            String strSubstring = event.curPageUrl;
            if (!TextUtils.isEmpty(strSubstring) && strSubstring.length() > 1024) {
                strSubstring = strSubstring.substring(0, 1024);
            }
            String str2 = "none_value";
            if (TextUtils.isEmpty(strSubstring)) {
                strSubstring = "none_value";
            }
            map.put("pageUrl", strSubstring);
            map.put("triggerEvent", Event.b.b(event.source));
            map.put("sceneId", TextUtils.isEmpty(baseConfigItem.sceneId) ? "none_value" : baseConfigItem.sceneId);
            map.put("bizId", TextUtils.isEmpty(baseConfigItem.bizId) ? "none_value" : baseConfigItem.bizId);
            map.put("orangeVersion", TextUtils.isEmpty(baseConfigItem.configVersion) ? "none_value" : baseConfigItem.configVersion);
            map.put("embed", String.valueOf(baseConfigItem.embed));
            map.put("popTimeStamp", String.valueOf(PopLayer.m().g(false)));
            map.put("popTraceId", str);
            map.put("mainProcess", String.valueOf(event.triggerMainProcess));
            if (!TextUtils.isEmpty(baseConfigItem.abGroupID)) {
                str2 = baseConfigItem.abGroupID;
            }
            map.put("abGroupID", str2);
            map.put("cacheEnable", "none,none,none");
            map.put("hitCache", "none,none");
            if (x20.a.f().c() == null || !x20.a.f().c().isFileHelperFixEnable()) {
                z = false;
            }
            map.put("useFileHelperFix", String.valueOf(z));
        } catch (Throwable th) {
            f.h("AppMonitorAdapter addBaseDimensions error.", th);
        }
    }

    public static String b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-188120815")) {
            return (String) iSurgeon.surgeon$dispatch("-188120815", new Object[]{str});
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return str;
    }

    public static void c(n30.b bVar) {
        Map map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-335114191")) {
            iSurgeon.surgeon$dispatch("-335114191", new Object[]{bVar});
            return;
        }
        if (bVar.M) {
            return;
        }
        bVar.M = true;
        if (TextUtils.isEmpty(bVar.b)) {
            f.g("Monitor", "pageLifeCycle", bVar.a, "MonitorTrackCommon.trackJumpLose.indexIdIsEmpty.");
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-930956457")) {
            map = (Map) iSurgeon2.surgeon$dispatch("-930956457", new Object[]{bVar});
        } else {
            HashMap map2 = new HashMap();
            try {
                map2.put("startTimeStamp", b(String.valueOf(bVar.I)));
                map2.put("jumpTimes", b(String.valueOf(bVar.m)));
                map2.put("firstJumpPage", b(bVar.o));
                map2.put("firstJumpPageUrl", b(bVar.n));
                map2.put("secondJumpPage", b(bVar.q));
                map2.put("secondJumpPageUrl", b(bVar.p));
                map2.put("thirdJumpPage", b(bVar.s));
                map2.put("thirdJumpPageUrl", b(bVar.r));
                map2.put("fourthJumpPage", b(bVar.u));
                map2.put("fourthJumpPageUrl", b(bVar.t));
                map2.put("fifthJumpPage", b(bVar.w));
                map2.put("fifthJumpPageUrl", b(bVar.v));
                map2.put("sixthJumpPage", b(bVar.y));
                map2.put("sixthJumpPageUrl", b(bVar.x));
                map2.put("seventhJumpPage", b(bVar.A));
                map2.put("seventhJumpPageUrl", b(bVar.z));
                map2.put("firstStayDuration", b(String.valueOf(bVar.B)));
                map2.put("secondStayDuration", b(String.valueOf(bVar.C)));
                map2.put("thirdStayDuration", b(String.valueOf(bVar.D)));
                map2.put("fourthStayDuration", b(String.valueOf(bVar.E)));
                map2.put("fifthStayDuration", b(String.valueOf(bVar.F)));
                map2.put("sixthStayDuration", b(String.valueOf(bVar.G)));
                map2.putAll(f(bVar));
            } catch (Throwable th) {
                f.h("MonitorTrackCommon.transJumpLoseDimension.error.", th);
            }
            map = map2;
        }
        map.put("popTimeStamp", PopLayer.m().g(false) + InitSecurityBridge.BLANK_STRING);
        a.a().c("JumpLose", map, new HashMap());
        f.f("MonitorTrackCommon.trackJumpLose.arg=%s", map);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x011e A[Catch: all -> 0x011b, TryCatch #0 {all -> 0x011b, blocks: (B:23:0x0072, B:26:0x010b, B:28:0x0111, B:32:0x0122, B:36:0x0229, B:35:0x0225, B:31:0x011e), top: B:41:0x0072 }] */
    public static void d(k kVar) {
        String strB;
        Map<String, String> map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1271579048")) {
            iSurgeon.surgeon$dispatch("1271579048", new Object[]{kVar});
            return;
        }
        if (kVar == null || kVar.i() == null || kVar.i().a) {
            return;
        }
        OnePopModule onePopModuleI = kVar.i();
        onePopModuleI.a = true;
        BaseConfigItem baseConfigItemW = kVar.w();
        Event eventY = kVar.y();
        if (TextUtils.isEmpty(baseConfigItemW.indexID)) {
            f.g("Monitor", "pageLifeCycle", baseConfigItemW.uuid, "MonitorTrackCommon.trackOnePop.indexIdIsEmpty.");
            return;
        }
        if (onePopModuleI.B == null) {
            onePopModuleI.B = OnePopModule.OnePopLoseReasonCode.other;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-41213118")) {
            map = (Map) iSurgeon2.surgeon$dispatch("-41213118", new Object[]{onePopModuleI});
        } else {
            HashMap map2 = new HashMap();
            try {
                JSONObject jSONObject = onePopModuleI.M;
                map2.put("startTimeStamp", b(String.valueOf(onePopModuleI.G)));
                map2.put("configCheckSuccess", b(onePopModuleI.c));
                map2.put("LMCheckSuccess", b(onePopModuleI.d));
                map2.put("crowdCheckSuccess", b(onePopModuleI.e));
                map2.put("mtopCheckSuccess", b(onePopModuleI.f));
                map2.put("viewCreated", b(onePopModuleI.g));
                map2.put("displayed", b(onePopModuleI.h));
                map2.put("continuousDisplayIndex", b(String.valueOf(onePopModuleI.i)));
                map2.put("crowdCheckSuccessReason", b(onePopModuleI.j));
                map2.put("mtopCheckSuccessReason", b(onePopModuleI.k));
                map2.put("mtopCheckTraceId", b(null));
                long j = onePopModuleI.F;
                String jSONString = InitSecurityBridge.BLANK_STRING;
                if (j > 0) {
                    long j2 = onePopModuleI.G;
                    if (j < j2) {
                        strB = b(String.valueOf(j2 - j));
                    } else {
                        strB = b(InitSecurityBridge.BLANK_STRING);
                    }
                } else {
                    strB = b(InitSecurityBridge.BLANK_STRING);
                }
                map2.put("pageSwitchToStartCostTime", strB);
                map2.put("LMEnqueueWaitTime", b(onePopModuleI.l));
                map2.put("LMEnqueueWaitEachTime", b(onePopModuleI.m));
                map2.put("viewLoadDelayTime", b(onePopModuleI.n));
                map2.put("crowdCheckTime", b(onePopModuleI.o));
                map2.put("preCheckTime", b(onePopModuleI.p));
                map2.put("prepareLoadTime", b(null));
                map2.put("loadTime", b(null));
                map2.put("invisibleTime", b(onePopModuleI.q));
                map2.put("retainTime", b(onePopModuleI.r));
                map2.put("viewPrepareCostTime", b(onePopModuleI.s));
                map2.put("viewRequestCostTime", b(onePopModuleI.t));
                map2.put("viewLoadMaterialCostTime", b(onePopModuleI.u));
                map2.put("viewMtopCostTime", b(onePopModuleI.v));
                map2.put("increaseTimes", b(onePopModuleI.w));
                map2.put("jumpTimes", b(String.valueOf(onePopModuleI.a())));
                map2.put("jumpUrl", b(onePopModuleI.b()));
                map2.put("finished", b(onePopModuleI.z));
                map2.put("loseReasonCode", b(onePopModuleI.B.name()));
                map2.put("loseSubErrorCode", b(onePopModuleI.C));
                map2.put("contentId", b(onePopModuleI.A));
                if (!jSONObject.isEmpty()) {
                    jSONString = jSONObject.toJSONString();
                }
                map2.put("extras", b(jSONString));
                map = map2;
            } catch (Throwable th) {
                f.h("MonitorTrackCommon.transOnePopDimension.error.", th);
                map = map2;
            }
        }
        a(baseConfigItemW, eventY, onePopModuleI, kVar.k(), map);
        a.a().c("OnePop", map, new HashMap());
        e.a().c("OnePop", eventY.curPage, baseConfigItemW, map);
        f.f("MonitorTrackCommon.trackOnePop.arg=%s", map);
    }

    public static void e(k kVar) {
        Map map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1555858260")) {
            iSurgeon.surgeon$dispatch("1555858260", new Object[]{kVar});
            return;
        }
        if (kVar == null || kVar.i() == null || kVar.i().b) {
            return;
        }
        OnePopModule onePopModuleI = kVar.i();
        if (onePopModuleI.B == null) {
            return;
        }
        BaseConfigItem baseConfigItemW = kVar.w();
        Event eventY = kVar.y();
        if (TextUtils.isEmpty(baseConfigItemW.indexID)) {
            f.g("Monitor", "pageLifeCycle", baseConfigItemW.uuid, "MonitorTrackCommon.trackPopError.indexIdIsEmpty.");
            return;
        }
        onePopModuleI.b = true;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-352719442")) {
            map = (Map) iSurgeon2.surgeon$dispatch("-352719442", new Object[]{onePopModuleI});
        } else {
            HashMap map2 = new HashMap();
            try {
                map2.put("startTimeStamp", b(String.valueOf(onePopModuleI.G)));
                map2.put(INoCaptchaComponent.errorCode, b(onePopModuleI.B.name()));
                map2.put("subErrorCode", b(onePopModuleI.C));
                String str = onePopModuleI.D;
                if (str != null && str.length() > 10240) {
                    onePopModuleI.D = onePopModuleI.D.substring(0, 10240);
                }
                map2.put("errorMessage", b(onePopModuleI.D));
                String str2 = onePopModuleI.E;
                if (str2 != null && str2.length() > 10240) {
                    str2 = null;
                }
                map2.put("errorInfo", b(str2));
                map = map2;
            } catch (Throwable th) {
                f.h("MonitorTrackCommon.transPopErrorDimension.error.", th);
                map = map2;
            }
        }
        a(baseConfigItemW, eventY, onePopModuleI, kVar.k(), map);
        a.a().c("PopError", map, new HashMap());
        f.f("MonitorTrackCommon.trackPopError.arg=%s", map);
    }

    public static Map f(n30.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2084766526")) {
            return (Map) iSurgeon.surgeon$dispatch("-2084766526", new Object[]{bVar});
        }
        HashMap map = new HashMap();
        try {
            map.put("uuid", b(bVar.a));
            map.put("indexId", b(bVar.b));
            map.put("pageName", b(bVar.c));
            map.put("pageUrl", b(bVar.d));
            map.put("triggerEvent", b(bVar.e));
            map.put("bizId", b(bVar.g));
            map.put("sceneId", b(bVar.f));
            map.put("embed", b(bVar.i));
            map.put("orangeVersion", b(bVar.h));
            map.put("popTraceId", b(bVar.j));
            map.put("mainProcess", b(bVar.k));
            map.put("abGroupID", b(bVar.l));
            return map;
        } catch (Throwable th) {
            f.h("MonitorTrackCommon.transBaseDimension.error.", th);
            return map;
        }
    }
}
