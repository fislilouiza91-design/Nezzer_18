package com.taobao.message.kit.lifecycle;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class SdkLifeCycleDispatcher {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private List<SdkLifeCycleListener> lifeCycleListeners = new ArrayList();

    public void addSdkLifeCycleListener(SdkLifeCycleListener sdkLifeCycleListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-574956522")) {
            iSurgeon.surgeon$dispatch("-574956522", new Object[]{this, sdkLifeCycleListener});
        } else if (sdkLifeCycleListener != null) {
            this.lifeCycleListeners.add(sdkLifeCycleListener);
        }
    }

    public void dispatchLifeCycle(SdkLifeCycle sdkLifeCycle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1630292779")) {
            iSurgeon.surgeon$dispatch("-1630292779", new Object[]{this, sdkLifeCycle});
        } else {
            if (sdkLifeCycle == null) {
                return;
            }
            Iterator<SdkLifeCycleListener> it = this.lifeCycleListeners.iterator();
            while (it.hasNext()) {
                it.next().onSdkLifeCycleEvent(sdkLifeCycle);
            }
        }
    }

    public void removeSdkLifeCycleListener(SdkLifeCycleListener sdkLifeCycleListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "587682293")) {
            iSurgeon.surgeon$dispatch("587682293", new Object[]{this, sdkLifeCycleListener});
        } else if (sdkLifeCycleListener != null) {
            this.lifeCycleListeners.remove(sdkLifeCycleListener);
        }
    }
}
