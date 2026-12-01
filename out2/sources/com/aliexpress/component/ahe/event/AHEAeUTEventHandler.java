package com.aliexpress.component.ahe.event;

import com.ahe.android.annotation.EventHandler;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@EventHandler(id = AHEAeUTEventHandler.DX_EVENT_AEUT)
public class AHEAeUTEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_EVENT_AEUT = 32695093923L;

    public static void aheHandleEvent(p4.c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "35131105")) {
            iSurgeon.surgeon$dispatch("35131105", new Object[]{cVar, objArr, aHERuntimeContext});
        } else {
            wb0.a.a(aHERuntimeContext, objArr[0].toString(), objArr[1].toString(), objArr[2].toString(), objArr.length > 3 ? objArr[3] : null);
        }
    }

    public void handleEvent(p4.c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1087546397")) {
            iSurgeon.surgeon$dispatch("-1087546397", new Object[]{this, cVar, objArr, aHERuntimeContext});
        } else {
            aheHandleEvent(cVar, objArr, aHERuntimeContext);
        }
    }

    public void prepareBindEventWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1679156991")) {
            iSurgeon.surgeon$dispatch("1679156991", new Object[]{this, objArr, aHERuntimeContext});
        } else {
            super.prepareBindEventWithArgs(objArr, aHERuntimeContext);
        }
    }
}
