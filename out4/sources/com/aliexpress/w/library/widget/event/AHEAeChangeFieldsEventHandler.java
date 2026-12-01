package com.aliexpress.w.library.widget.event;

import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import p4.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AHEAeChangeFieldsEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_EVENT_AECHANGEFIELDS = 596685058997605181L;

    public void handleEvent(c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1261800250")) {
            iSurgeon.surgeon$dispatch("1261800250", new Object[]{this, cVar, objArr, aHERuntimeContext});
            return;
        }
        if (objArr == null || objArr.length < 3) {
            return;
        }
        String string = objArr[0].toString();
        JSONObject jSONObjectT = aHERuntimeContext.t();
        for (int i = 1; i < objArr.length; i += 2) {
            String[] strArrSplit = objArr[i].toString().split("\\.");
            String string2 = objArr[i + 1].toString();
            Object obj = jSONObjectT;
            for (int i2 = 0; i2 < strArrSplit.length; i2++) {
                if (obj instanceof JSONObject) {
                    JSONObject jSONObject = (JSONObject) obj;
                    if (jSONObject.get(strArrSplit[i2]) instanceof String) {
                        jSONObject.put(strArrSplit[i2], string2);
                        break;
                    }
                    obj = jSONObject.get(strArrSplit[i2]);
                }
            }
        }
        if ("true".equals(string)) {
            aHERuntimeContext.v().e().c0();
            aHERuntimeContext.v().e().Z(aHERuntimeContext.T(), jSONObjectT);
        }
    }

    public void prepareBindEventWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-72332280")) {
            iSurgeon.surgeon$dispatch("-72332280", new Object[]{this, objArr, aHERuntimeContext});
        } else {
            super.prepareBindEventWithArgs(objArr, aHERuntimeContext);
        }
    }
}
