package com.taobao.message.msgboxtree.remote.mtop.initnode;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.msgboxtree.remote.InitNodeData;
import mtopsdk.mtop.domain.BaseOutDo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MtopMessageboxInboxViewInitNodeResponse extends BaseOutDo {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private InitNodeData data;

    public void setData(InitNodeData initNodeData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-694493618")) {
            iSurgeon.surgeon$dispatch("-694493618", new Object[]{this, initNodeData});
        } else {
            this.data = initNodeData;
        }
    }

    @Override // mtopsdk.mtop.domain.BaseOutDo
    public InitNodeData getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-128154306") ? (InitNodeData) iSurgeon.surgeon$dispatch("-128154306", new Object[]{this}) : this.data;
    }
}
