package com.aliexpress.android.tracking.ui.ahe.event;

import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.modules.topBar.ui.g;
import com.aliexpress.android.tracking.ui.render.TrackingRenderContext;
import p4.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEAETKPackageSelect extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_EVENT_AETKPackageSelect = -626333684156141438L;
    private final a listener;

    public interface a {
    }

    public AHEAETKPackageSelect(a aVar) {
        this.listener = aVar;
    }

    public void handleEvent(c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "95242322")) {
            iSurgeon.surgeon$dispatch("95242322", new Object[]{this, cVar, objArr, aHERuntimeContext});
            return;
        }
        a aVar = this.listener;
        if (aVar == null || objArr == null || objArr.length <= 1) {
            return;
        }
        Object obj = objArr[1];
        if (obj instanceof String) {
            TrackingRenderContext.a((TrackingRenderContext) ((g) aVar).b, (String) obj);
        }
    }

    public void prepareBindEventWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-588419600")) {
            iSurgeon.surgeon$dispatch("-588419600", new Object[]{this, objArr, aHERuntimeContext});
        } else {
            super.prepareBindEventWithArgs(objArr, aHERuntimeContext);
        }
    }
}
