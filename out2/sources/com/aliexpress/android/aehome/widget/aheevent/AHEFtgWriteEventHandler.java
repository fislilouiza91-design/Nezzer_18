package com.aliexpress.android.aehome.widget.aheevent;

import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import p4.c;
import x40.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEFtgWriteEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_EVENT_FTGWRITE = 2645392457396982868L;
    private static final String TAG = "AHEFtgWriteEventHandler";

    public void handleEvent(c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1531490847")) {
            iSurgeon.surgeon$dispatch("-1531490847", new Object[]{this, cVar, objArr, aHERuntimeContext});
            return;
        }
        try {
            if (objArr.length > 2 && (objArr[0] instanceof String) && (objArr[1] instanceof String) && (objArr[2] instanceof String)) {
                JSONObject jSONObjectT = aHERuntimeContext.t();
                String string = objArr[0].toString();
                String string2 = objArr[1].toString();
                String string3 = objArr[2].toString();
                String str = string2 + "_showTime_" + string;
                String str2 = string2 + "_showCount_" + string;
                f fVar = f.d;
                long jE = fVar.e(str, 0L);
                int iD = fVar.d(str2, 0);
                if (System.currentTimeMillis() - jE >= ((long) Integer.parseInt(string3)) * 3600000) {
                    fVar.m(str, System.currentTimeMillis());
                    fVar.l(str2, 1);
                } else {
                    fVar.l(str2, iD + 1);
                }
                aHERuntimeContext.v().e().c0();
                aHERuntimeContext.v().e().Z(aHERuntimeContext.T(), jSONObjectT);
            }
        } catch (Exception e) {
            l.d(TAG, e, new Object[0]);
        }
    }

    public void prepareBindEventWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1270009793")) {
            iSurgeon.surgeon$dispatch("1270009793", new Object[]{this, objArr, aHERuntimeContext});
        } else {
            super.prepareBindEventWithArgs(objArr, aHERuntimeContext);
        }
    }
}
