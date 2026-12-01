package com.taobao.message.kit.nodechain;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class AmpBaseNodeChain1<Param1> extends AmpBaseNodeChain {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public void onComplete(Param1 param1, AmpBaseNode1<Param1> ampBaseNode1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "20328257")) {
            iSurgeon.surgeon$dispatch("20328257", new Object[]{this, param1, ampBaseNode1});
            return;
        }
        AmpBaseNode ampBaseNode = this.mTailNode;
        if (ampBaseNode != null) {
            ((AmpBaseNode1) ampBaseNode).run(param1, (AmpBaseNode1) ampBaseNode);
        }
    }

    public void onNext(Param1 param1, AmpBaseNode1<Param1> ampBaseNode1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-565848325")) {
            iSurgeon.surgeon$dispatch("-565848325", new Object[]{this, param1, ampBaseNode1});
            return;
        }
        AmpBaseNode1 ampBaseNode2 = (AmpBaseNode1) getNextNode(ampBaseNode1);
        if (ampBaseNode2 == null) {
            onComplete(param1, ampBaseNode1);
        } else {
            ampBaseNode2.run(param1, ampBaseNode2);
        }
    }

    public void start(Param1 param1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-191398618")) {
            iSurgeon.surgeon$dispatch("-191398618", new Object[]{this, param1});
            return;
        }
        List<AmpBaseNode> list = this.mNodeChain;
        if (list == null || list.isEmpty()) {
            return;
        }
        AmpBaseNode1 ampBaseNode1 = (AmpBaseNode1) this.mNodeChain.get(0);
        ampBaseNode1.run(param1, ampBaseNode1);
    }
}
