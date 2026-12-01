package com.ahe.android.hybridengine.eventchain;

import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.abilitykit.AKFullTracingRuntimeContext;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j extends AKFullTracingRuntimeContext {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void a(AHERootView aHERootView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "610073531")) {
            iSurgeon.surgeon$dispatch("610073531", new Object[]{this, aHERootView});
        } else {
            new WeakReference(aHERootView);
        }
    }

    public final void b(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "709036694")) {
            iSurgeon.surgeon$dispatch("709036694", new Object[]{this, aHEWidgetNode});
        } else {
            new WeakReference(aHEWidgetNode);
        }
    }
}
