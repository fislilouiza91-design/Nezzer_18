package com.taobao.message.kit.nodechain;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public abstract class AmpBaseNode3<Param1, Param2, Param3> extends AmpBaseNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public interface Node3Listener extends AmpBaseNode.NodeListener {
        void onComplete(Object obj, Object obj2, Object obj3, AmpBaseNode3 ampBaseNode3);

        void onNext(Object obj, Object obj2, Object obj3, AmpBaseNode3 ampBaseNode3);
    }

    public void onComplete(Param1 param1, Param2 param2, Param3 param3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-462775165")) {
            iSurgeon.surgeon$dispatch("-462775165", new Object[]{this, param1, param2, param3});
            return;
        }
        AmpBaseNode.NodeListener nodeListener = this.nodeListener;
        if (nodeListener == null || !(nodeListener instanceof Node3Listener)) {
            return;
        }
        ((Node3Listener) nodeListener).onComplete(param1, param2, param3, this);
    }

    public void onNext(Param1 param1, Param2 param2, Param3 param3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-548548215")) {
            iSurgeon.surgeon$dispatch("-548548215", new Object[]{this, param1, param2, param3});
            return;
        }
        AmpBaseNode.NodeListener nodeListener = this.nodeListener;
        if (nodeListener == null || !(nodeListener instanceof Node3Listener)) {
            return;
        }
        ((Node3Listener) nodeListener).onNext(param1, param2, param3, this);
    }

    public abstract void run(Param1 param1, Param2 param2, Param3 param3, AmpBaseNode3 ampBaseNode3);
}
