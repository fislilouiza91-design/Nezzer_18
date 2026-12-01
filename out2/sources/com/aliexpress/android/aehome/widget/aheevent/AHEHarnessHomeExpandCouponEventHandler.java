package com.aliexpress.android.aehome.widget.aheevent;

import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERenderOptions;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.g;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import o6.d;
import p4.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEHarnessHomeExpandCouponEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_EVENT_HOMEEXPANDCOUPON = -8378537961011337331L;
    public static final String AHE_NEED_REFRESH = "aheNeedRefresh";
    public static final String FIELD_EXPANDED = "expanded";
    public static final String FIELD_FIELDS = "fields";
    private static final String TAG = "AHEHomeExpandCoupon";

    private JSONObject ensureFields(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-635775927")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-635775927", new Object[]{this, jSONObject});
        }
        Object obj = jSONObject.get(FIELD_FIELDS);
        if (obj instanceof JSONObject) {
            return (JSONObject) obj;
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put(FIELD_FIELDS, jSONObject2);
        return jSONObject2;
    }

    private boolean isRuntimeReady(AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1830538073")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1830538073", new Object[]{this, aHERuntimeContext})).booleanValue();
        }
        return (aHERuntimeContext == null || aHERuntimeContext.q() == null || aHERuntimeContext.t() == null || !hasRenderableEngine(aHERuntimeContext) || aHERuntimeContext.T() == null) ? false : true;
    }

    private void logError(Exception exc) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1489638220")) {
            iSurgeon.surgeon$dispatch("1489638220", new Object[]{this, exc});
        }
    }

    private void logSafeReturn(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "14503253")) {
            iSurgeon.surgeon$dispatch("14503253", new Object[]{this, str});
        }
    }

    public void handleEvent(c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-369076054")) {
            iSurgeon.surgeon$dispatch("-369076054", new Object[]{this, cVar, objArr, aHERuntimeContext});
            return;
        }
        if (objArr == null || objArr.length == 0 || !(objArr[0] instanceof Boolean)) {
            logSafeReturn("invalid args");
            return;
        }
        if (!isRuntimeReady(aHERuntimeContext)) {
            logSafeReturn("invalid runtime context");
            return;
        }
        try {
            String str = ((Boolean) objArr[0]).booleanValue() ? "true" : "false";
            JSONObject jSONObjectT = aHERuntimeContext.t();
            ensureFields(jSONObjectT).put(FIELD_EXPANDED, str);
            jSONObjectT.put(FIELD_EXPANDED, str);
            jSONObjectT.put("aheNeedRefresh", "true");
            renderCurrentRoot(aHERuntimeContext, jSONObjectT);
        } catch (Exception e) {
            logError(e);
        }
    }

    public boolean hasRenderableEngine(AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1562128464")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1562128464", new Object[]{this, aHERuntimeContext})).booleanValue();
        }
        g gVarV = aHERuntimeContext.v();
        return (gVarV == null || gVarV.e() == null) ? false : true;
    }

    public void prepareBindEventWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-64633704")) {
            iSurgeon.surgeon$dispatch("-64633704", new Object[]{this, objArr, aHERuntimeContext});
        } else {
            super.prepareBindEventWithArgs(objArr, aHERuntimeContext);
        }
    }

    public void renderCurrentRoot(AHERuntimeContext aHERuntimeContext, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "486052349")) {
            iSurgeon.surgeon$dispatch("486052349", new Object[]{this, aHERuntimeContext, jSONObject});
            return;
        }
        g gVarV = aHERuntimeContext.v();
        gVarV.e().a0(aHERuntimeContext.T(), new JSONObject(jSONObject.getInnerMap()), new AHERenderOptions.a().k(d.f()).c(d.e()).j(aHERuntimeContext.a0()).a());
    }
}
