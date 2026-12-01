package com.taobao.message.kit.nodechain;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class AmpBaseNodeChain3<Param1, Param2, Param3> extends AmpBaseNodeChain {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public void onComplete(Param1 param1, Param2 param2, Param3 param3, AmpBaseNode3 ampBaseNode3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1205312585")) {
            iSurgeon.surgeon$dispatch("1205312585", new Object[]{this, param1, param2, param3, ampBaseNode3});
            return;
        }
        AmpBaseNode ampBaseNode = this.mTailNode;
        if (ampBaseNode != null) {
            ((AmpBaseNode3) ampBaseNode).run(param1, param2, param3, (AmpBaseNode3) ampBaseNode);
        }
    }

    public void onNext(Param1 param1, Param2 param2, Param3 param3, AmpBaseNode3 ampBaseNode3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1713029117")) {
            iSurgeon.surgeon$dispatch("-1713029117", new Object[]{this, param1, param2, param3, ampBaseNode3});
            return;
        }
        AmpBaseNode3 ampBaseNode4 = (AmpBaseNode3) getNextNode(ampBaseNode3);
        if (ampBaseNode4 == null) {
            onComplete(param1, param2, param3, ampBaseNode3);
        } else {
            ampBaseNode4.run(param1, param2, param3, ampBaseNode4);
        }
    }

    public void start(Param1 param1, Param2 param2, Param3 param3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1120177440")) {
            iSurgeon.surgeon$dispatch("-1120177440", new Object[]{this, param1, param2, param3});
            return;
        }
        List<AmpBaseNode> list = this.mNodeChain;
        if (list == null || list.isEmpty()) {
            return;
        }
        AmpBaseNode3 ampBaseNode3 = (AmpBaseNode3) this.mNodeChain.get(0);
        ampBaseNode3.run(param1, param2, param3, ampBaseNode3);
    }
}
