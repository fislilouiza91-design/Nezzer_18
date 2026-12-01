package com.aliexpress.android.tracking.ui.ahe.event;

import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.ui.h2;
import com.aliexpress.android.tracking.ui.render.TrackingRenderContext;
import p4.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEAEStartNextPageEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_EVENT_AEStartNextPage = 4842982780519880352L;
    private final a listener;

    public interface a {
    }

    public AHEAEStartNextPageEventHandler(a aVar) {
        this.listener = aVar;
    }

    public void handleEvent(c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "962069545")) {
            iSurgeon.surgeon$dispatch("962069545", new Object[]{this, cVar, objArr, aHERuntimeContext});
            return;
        }
        a aVar = this.listener;
        if (aVar != null) {
            TrackingRenderContext.b((TrackingRenderContext) ((h2) aVar).b);
        }
    }

    public void prepareBindEventWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-554822023")) {
            iSurgeon.surgeon$dispatch("-554822023", new Object[]{this, objArr, aHERuntimeContext});
        } else {
            super.prepareBindEventWithArgs(objArr, aHERuntimeContext);
        }
    }
}
