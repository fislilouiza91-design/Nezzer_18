package com.ahe.android.hybridengine.expression.eventhandler;

import com.ahe.android.annotation.EventHandler;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import p4.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@EventHandler(id = AHEInjectDataEventHandler.AHE_EVENT_INJECT_DATA_EVENTHANDLER)
public class AHEInjectDataEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_EVENT_INJECT_DATA_EVENTHANDLER = 1704263156739117569L;

    public static void aheHandleEvent(c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        Object obj;
        JSONObject jSONObjectT;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "915330113")) {
            iSurgeon.surgeon$dispatch("915330113", new Object[]{cVar, objArr, aHERuntimeContext});
            return;
        }
        if (objArr == null || objArr.length == 0 || (obj = objArr[0]) == null || aHERuntimeContext == null || !(obj instanceof JSONObject) || (jSONObjectT = aHERuntimeContext.t()) == null) {
            return;
        }
        synchronized (jSONObjectT) {
            try {
                for (String str : ((JSONObject) obj).keySet()) {
                    jSONObjectT.put(str, ((JSONObject) obj).get(str));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.ahe.android.hybridengine.AHEAbsEventHandler, com.ahe.android.hybridengine.a1
    public void handleEvent(c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "382440067")) {
            iSurgeon.surgeon$dispatch("382440067", new Object[]{this, cVar, objArr, aHERuntimeContext});
        } else {
            aheHandleEvent(cVar, objArr, aHERuntimeContext);
        }
    }
}
