package com.alibaba.aliexpress.android.search.util.ahe;

import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import p4.c;
import qb.a;
import rb.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEAeSearchDispatchEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_EVENT_AESEARCHDISPATCH = -821941596715202724L;

    @Override // com.ahe.android.hybridengine.AHEAbsEventHandler, com.ahe.android.hybridengine.a1
    public void handleEvent(c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1601517298")) {
            iSurgeon.surgeon$dispatch("-1601517298", new Object[]{this, cVar, objArr, aHERuntimeContext});
            return;
        }
        if (objArr == null || objArr.length == 0 || !(objArr[0] instanceof JSONObject) || !(aHERuntimeContext.a0() instanceof a)) {
            return;
        }
        JSONObject jSONObject = (JSONObject) objArr[0];
        String string = jSONObject.getString("eventName");
        JSONObject jSONObject2 = jSONObject.getJSONObject("eventParams");
        boolean booleanValue = jSONObject.getBooleanValue("workThread");
        if (string != null) {
            ((a) aHERuntimeContext.a0()).a(new b(string, jSONObject2, booleanValue, aHERuntimeContext));
        }
    }

    @Override // com.ahe.android.hybridengine.AHEAbsEventHandler, com.ahe.android.hybridengine.a1
    public void prepareBindEventWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "310188724")) {
            iSurgeon.surgeon$dispatch("310188724", new Object[]{this, objArr, aHERuntimeContext});
        } else {
            super.prepareBindEventWithArgs(objArr, aHERuntimeContext);
        }
    }
}
