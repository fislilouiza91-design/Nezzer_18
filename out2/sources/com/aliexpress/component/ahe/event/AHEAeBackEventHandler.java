package com.aliexpress.component.ahe.event;

import android.app.Activity;
import com.ahe.android.annotation.EventHandler;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@EventHandler(id = AHEAeBackEventHandler.DX_EVENT_AEBACK)
public class AHEAeBackEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_EVENT_AEBACK = 8836414365047165L;

    public static void back(AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1372892940")) {
            iSurgeon.surgeon$dispatch("-1372892940", new Object[]{aHERuntimeContext});
        } else {
            if (aHERuntimeContext == null || aHERuntimeContext.q() == null || !(aHERuntimeContext.q() instanceof Activity)) {
                return;
            }
            ((Activity) aHERuntimeContext.q()).finish();
        }
    }

    public void handleEvent(p4.c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1698195461")) {
            iSurgeon.surgeon$dispatch("-1698195461", new Object[]{this, cVar, objArr, aHERuntimeContext});
        } else {
            back(aHERuntimeContext);
        }
    }

    public void prepareBindEventWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1821239783")) {
            iSurgeon.surgeon$dispatch("1821239783", new Object[]{this, objArr, aHERuntimeContext});
        } else {
            super.prepareBindEventWithArgs(objArr, aHERuntimeContext);
        }
    }
}
