package com.aliexpress.android.aeaicart.ui.dialog;

import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHECartOverLimitReaddEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_EVENT_AECARTOVERLIMITREADDEVENT = -6561947410742720962L;
    private final h0 listener;

    public AHECartOverLimitReaddEventHandler(h0 h0Var) {
        this.listener = h0Var;
    }

    public void handleEvent(p4.c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-429539781")) {
            iSurgeon.surgeon$dispatch("-429539781", new Object[]{this, cVar, objArr, aHERuntimeContext});
            return;
        }
        h0 h0Var = this.listener;
        if (h0Var != null) {
            h0Var.f(objArr);
        }
    }

    public void prepareBindEventWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1304439719")) {
            iSurgeon.surgeon$dispatch("1304439719", new Object[]{this, objArr, aHERuntimeContext});
        } else {
            super.prepareBindEventWithArgs(objArr, aHERuntimeContext);
        }
    }

    public AHECartOverLimitReaddEventHandler() {
        this.listener = null;
    }
}
