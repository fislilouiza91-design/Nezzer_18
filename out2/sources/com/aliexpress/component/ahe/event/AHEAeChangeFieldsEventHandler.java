package com.aliexpress.component.ahe.event;

import com.ahe.android.annotation.EventHandler;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@EventHandler(id = AHEAeChangeFieldsEventHandler.DX_EVENT_AECHANGEFIELDS)
public class AHEAeChangeFieldsEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_EVENT_AECHANGEFIELDS = 3731934777827465329L;

    public void handleEvent(p4.c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-481727975")) {
            iSurgeon.surgeon$dispatch("-481727975", new Object[]{this, cVar, objArr, aHERuntimeContext});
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
        if (InstrumentAPI.support(iSurgeon, "-618314103")) {
            iSurgeon.surgeon$dispatch("-618314103", new Object[]{this, objArr, aHERuntimeContext});
        } else {
            super.prepareBindEventWithArgs(objArr, aHERuntimeContext);
        }
    }
}
