package com.taobao.message.kit.nodechain;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public abstract class AmpBaseNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private int mIndex = 0;
    private String mNodeChainKey;
    protected NodeListener nodeListener;

    public interface NodeListener {
    }

    public int getIndex() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1316962651") ? ((Integer) iSurgeon.surgeon$dispatch("-1316962651", new Object[]{this})).intValue() : this.mIndex;
    }

    public String getNodeChainKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-498801126") ? (String) iSurgeon.surgeon$dispatch("-498801126", new Object[]{this}) : this.mNodeChainKey;
    }

    public NodeListener getNodeListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1079810586") ? (NodeListener) iSurgeon.surgeon$dispatch("1079810586", new Object[]{this}) : this.nodeListener;
    }

    public void setIndex(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-622114043")) {
            iSurgeon.surgeon$dispatch("-622114043", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.mIndex = i12;
        }
    }

    public void setNodeChainKey(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2114915332")) {
            iSurgeon.surgeon$dispatch("2114915332", new Object[]{this, str});
        } else {
            this.mNodeChainKey = str;
        }
    }

    public void setNodeListener(NodeListener nodeListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-133666730")) {
            iSurgeon.surgeon$dispatch("-133666730", new Object[]{this, nodeListener});
        } else {
            this.nodeListener = nodeListener;
        }
    }
}
