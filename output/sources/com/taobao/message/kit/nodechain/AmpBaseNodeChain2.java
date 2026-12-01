package com.taobao.message.kit.nodechain;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class AmpBaseNodeChain2<Param1, Param2> extends AmpBaseNodeChain {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public void onComplete(Param1 param1, Param2 param2, AmpBaseNode2 ampBaseNode2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1119499397")) {
            iSurgeon.surgeon$dispatch("1119499397", new Object[]{this, param1, param2, ampBaseNode2});
            return;
        }
        AmpBaseNode ampBaseNode = this.mTailNode;
        if (ampBaseNode != null) {
            ((AmpBaseNode2) ampBaseNode).run(param1, param2, (AmpBaseNode2) ampBaseNode);
        }
    }

    public void onNext(Param1 param1, Param2 param2, AmpBaseNode2 ampBaseNode2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "925182527")) {
            iSurgeon.surgeon$dispatch("925182527", new Object[]{this, param1, param2, ampBaseNode2});
            return;
        }
        AmpBaseNode2 ampBaseNode3 = (AmpBaseNode2) getNextNode(ampBaseNode2);
        if (ampBaseNode3 == null) {
            onComplete(param1, param2, ampBaseNode2);
        } else {
            ampBaseNode3.run(param1, param2, ampBaseNode3);
        }
    }

    public void start(Param1 param1, Param2 param2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "10147267")) {
            iSurgeon.surgeon$dispatch("10147267", new Object[]{this, param1, param2});
            return;
        }
        List<AmpBaseNode> list = this.mNodeChain;
        if (list == null || list.isEmpty()) {
            return;
        }
        AmpBaseNode2 ampBaseNode2 = (AmpBaseNode2) this.mNodeChain.get(0);
        ampBaseNode2.run(param1, param2, ampBaseNode2);
    }
}
