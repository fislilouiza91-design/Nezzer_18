package com.taobao.message.kit.nodechain;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class AmpBaseNodeChain {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    protected List<AmpBaseNode> mNodeChain;
    protected AmpBaseNode mTailNode;

    public void addNode(AmpBaseNode ampBaseNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2068878922")) {
            iSurgeon.surgeon$dispatch("2068878922", new Object[]{this, ampBaseNode});
        } else if (ampBaseNode != null) {
            if (this.mNodeChain == null) {
                this.mNodeChain = new ArrayList();
            }
            ampBaseNode.setIndex(this.mNodeChain.size());
            this.mNodeChain.add(ampBaseNode);
        }
    }

    public void addTailNode(AmpBaseNode ampBaseNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1162804826")) {
            iSurgeon.surgeon$dispatch("1162804826", new Object[]{this, ampBaseNode});
        } else if (ampBaseNode != null) {
            this.mTailNode = ampBaseNode;
        }
    }

    public AmpBaseNode getNextNode(AmpBaseNode ampBaseNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "999822160")) {
            return (AmpBaseNode) iSurgeon.surgeon$dispatch("999822160", new Object[]{this, ampBaseNode});
        }
        if (ampBaseNode == null || this.mNodeChain == null || ampBaseNode.getIndex() >= this.mNodeChain.size()) {
            return null;
        }
        return this.mNodeChain.get(ampBaseNode.getIndex() + 1);
    }
}
