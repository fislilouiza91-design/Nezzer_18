package com.aliexpress.android.aehome.widget.aheevent;

import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERenderOptions;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.g;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import o6.d;
import p4.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHERefreshAndEditLocalDataEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_EVENT_UPDATEANDREFRESHHOMEDATA = -8734936092962928512L;
    public static final String AHE_NEED_REFRESH = "aheNeedRefresh";

    public void handleEvent(c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1577773034")) {
            iSurgeon.surgeon$dispatch("1577773034", new Object[]{this, cVar, objArr, aHERuntimeContext});
            return;
        }
        if (objArr == null || objArr.length == 0 || aHERuntimeContext.t() == null || !(objArr[0] instanceof JSONObject)) {
            return;
        }
        if (!(aHERuntimeContext.t().get(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS) instanceof JSONObject)) {
            aHERuntimeContext.t().put(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS, new JSONObject());
        }
        JSONObject jSONObject = (JSONObject) aHERuntimeContext.t().get(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS);
        if (jSONObject == null) {
            return;
        }
        for (String str : ((JSONObject) objArr[0]).keySet()) {
            jSONObject.put(str, ((JSONObject) objArr[0]).get(str));
        }
        g gVarV = aHERuntimeContext.v();
        if (gVarV == null) {
            return;
        }
        AHEngine aHEngineE = gVarV.e();
        AHERootView aHERootViewT = aHERuntimeContext.T();
        if (aHERootViewT == null) {
            return;
        }
        aHERuntimeContext.t().put("aheNeedRefresh", "true");
        aHEngineE.a0(aHERootViewT, new JSONObject(aHERuntimeContext.t().getInnerMap()), new AHERenderOptions.a().k(d.f()).c(d.e()).j(aHERuntimeContext.a0()).a());
    }

    public void prepareBindEventWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1596931416")) {
            iSurgeon.surgeon$dispatch("1596931416", new Object[]{this, objArr, aHERuntimeContext});
        } else {
            super.prepareBindEventWithArgs(objArr, aHERuntimeContext);
        }
    }
}
