package com.taobao.message.platform.mtop.clearnodenonreadnum;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import mtopsdk.mtop.domain.BaseOutDo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MtopMessageboxInboxViewServiceClearNodeNonReadNumberResponse extends BaseOutDo {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private MtopMessageboxInboxViewServiceClearNodeNonReadNumberResponseData data;

    public void setData(MtopMessageboxInboxViewServiceClearNodeNonReadNumberResponseData mtopMessageboxInboxViewServiceClearNodeNonReadNumberResponseData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-92641519")) {
            iSurgeon.surgeon$dispatch("-92641519", new Object[]{this, mtopMessageboxInboxViewServiceClearNodeNonReadNumberResponseData});
        } else {
            this.data = mtopMessageboxInboxViewServiceClearNodeNonReadNumberResponseData;
        }
    }

    @Override // mtopsdk.mtop.domain.BaseOutDo
    public MtopMessageboxInboxViewServiceClearNodeNonReadNumberResponseData getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1871096651") ? (MtopMessageboxInboxViewServiceClearNodeNonReadNumberResponseData) iSurgeon.surgeon$dispatch("1871096651", new Object[]{this}) : this.data;
    }
}
