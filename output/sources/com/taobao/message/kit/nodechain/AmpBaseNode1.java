package com.taobao.message.kit.nodechain;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public abstract class AmpBaseNode1<Param1> extends AmpBaseNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public interface Node1Listener extends AmpBaseNode.NodeListener {
        void onComplete(Object obj, AmpBaseNode1 ampBaseNode1);

        void onNext(Object obj, AmpBaseNode1 ampBaseNode1);
    }

    public void onComplete(Param1 param1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2056749811")) {
            iSurgeon.surgeon$dispatch("-2056749811", new Object[]{this, param1});
            return;
        }
        AmpBaseNode.NodeListener nodeListener = this.nodeListener;
        if (nodeListener == null || !(nodeListener instanceof Node1Listener)) {
            return;
        }
        ((Node1Listener) nodeListener).onComplete(param1, this);
    }

    public void onNext(Param1 param1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "140701203")) {
            iSurgeon.surgeon$dispatch("140701203", new Object[]{this, param1});
            return;
        }
        AmpBaseNode.NodeListener nodeListener = this.nodeListener;
        if (nodeListener == null || !(nodeListener instanceof Node1Listener)) {
            return;
        }
        ((Node1Listener) nodeListener).onNext(param1, this);
    }

    public abstract void run(Param1 param1, AmpBaseNode1 ampBaseNode1);
}
