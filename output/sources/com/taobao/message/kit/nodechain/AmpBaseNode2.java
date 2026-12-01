package com.taobao.message.kit.nodechain;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public abstract class AmpBaseNode2<Param1, Param2> extends AmpBaseNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public interface Node2Listener extends AmpBaseNode.NodeListener {
        void onComplete(Object obj, Object obj2, AmpBaseNode2 ampBaseNode2);

        void onNext(Object obj, Object obj2, AmpBaseNode2 ampBaseNode2);
    }

    public void onComplete(Param1 param1, Param2 param2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "31899144")) {
            iSurgeon.surgeon$dispatch("31899144", new Object[]{this, param1, param2});
            return;
        }
        AmpBaseNode.NodeListener nodeListener = this.nodeListener;
        if (nodeListener == null || !(nodeListener instanceof Node2Listener)) {
            return;
        }
        ((Node2Listener) nodeListener).onComplete(param1, param2, this);
    }

    public void onNext(Param1 param1, Param2 param2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1921564402")) {
            iSurgeon.surgeon$dispatch("-1921564402", new Object[]{this, param1, param2});
            return;
        }
        AmpBaseNode.NodeListener nodeListener = this.nodeListener;
        if (nodeListener == null || !(nodeListener instanceof Node2Listener)) {
            return;
        }
        ((Node2Listener) nodeListener).onNext(param1, param2, this);
    }

    public abstract void run(Param1 param1, Param2 param2, AmpBaseNode2 ampBaseNode2);
}
