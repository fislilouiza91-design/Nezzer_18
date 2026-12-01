package com.aliexpress.component.ahe.event;

import bc0.k;
import com.ahe.android.annotation.EventHandler;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@EventHandler(id = AHEExposureEventHandler.DX_EVENT_EXPOSURE)
public class AHEExposureEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_EVENT_EXPOSURE = 2355536058331757187L;

    public static void aheHandleEvent(p4.c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        Object[] objArr2;
        boolean z = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1712378917")) {
            iSurgeon.surgeon$dispatch("1712378917", new Object[]{cVar, objArr, aHERuntimeContext});
            return;
        }
        if (aHERuntimeContext.t() == null || aHERuntimeContext.t().get(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS) == null || !(aHERuntimeContext.t().get(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS) instanceof JSONObject)) {
            return;
        }
        kb0.i iVarC = (!(aHERuntimeContext.a0() instanceof a) || ((a) aHERuntimeContext.a0()).c() == null) ? null : ((a) aHERuntimeContext.a0()).c();
        if (iVarC == null || objArr == null || objArr.length == 0) {
            return;
        }
        String str = (aHERuntimeContext.K() == null || !(aHERuntimeContext.K().getTag(2131362113) instanceof String)) ? InitSecurityBridge.BLANK_STRING : (String) aHERuntimeContext.K().getTag(2131362113);
        Boolean bool = Boolean.TRUE;
        boolean zEquals = bool.equals(aHERuntimeContext.t().getJSONObject(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS).get("isFromCache"));
        if (!bool.equals(objArr[0]) && !"true".equals(objArr[0])) {
            z = false;
        }
        Map<String, String> mapD = ((a) aHERuntimeContext.a0()).d();
        int iB = h.b(aHERuntimeContext);
        Map<String, String> exposureParamsCache = getExposureParamsCache(aHERuntimeContext, str, objArr, mapD, zEquals);
        if (exposureParamsCache == null) {
            objArr2 = objArr;
            exposureParamsCache = h.a(aHERuntimeContext.K(), str, objArr2, mapD, zEquals, 1);
        } else {
            objArr2 = objArr;
        }
        iVarC.b(iB, str, exposureParamsCache, z);
        if (z && y51.c.b().a() != null && av0.b.a()) {
            qb0.a.a.c(str, h.a(aHERuntimeContext.K(), str, objArr2, mapD, zEquals, 1));
        }
    }

    private static Map<String, String> getExposureParamsCache(AHERuntimeContext aHERuntimeContext, String str, Object[] objArr, Map<String, String> map, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1387242453")) {
            return (Map) iSurgeon.surgeon$dispatch("-1387242453", new Object[]{aHERuntimeContext, str, objArr, map, Boolean.valueOf(z)});
        }
        try {
            if (k.a.a() && aHERuntimeContext != null && aHERuntimeContext.t() != null && "homepage".equals(aHERuntimeContext.m())) {
                if (!(aHERuntimeContext.t().get("homeExposureParamsCache") instanceof JSONObject)) {
                    aHERuntimeContext.t().put("homeExposureParamsCache", new JSONObject());
                }
                JSONObject jSONObject = (JSONObject) aHERuntimeContext.t().get("homeExposureParamsCache");
                if (jSONObject == null) {
                    return null;
                }
                String str2 = str + z;
                Object obj = jSONObject.get(str2);
                if (obj instanceof Map) {
                    return (Map) obj;
                }
                Map<String, String> mapA = h.a(aHERuntimeContext.K(), str, objArr, map, z, 1);
                jSONObject.put(str2, mapA);
                return mapA;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public void handleEvent(p4.c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1722270433")) {
            iSurgeon.surgeon$dispatch("-1722270433", new Object[]{this, cVar, objArr, aHERuntimeContext});
        } else {
            aheHandleEvent(cVar, objArr, aHERuntimeContext);
        }
    }
}
