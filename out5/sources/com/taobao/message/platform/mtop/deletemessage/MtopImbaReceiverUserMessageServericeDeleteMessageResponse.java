package com.taobao.message.platform.mtop.deletemessage;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import mtopsdk.mtop.domain.BaseOutDo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MtopImbaReceiverUserMessageServericeDeleteMessageResponse extends BaseOutDo {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private MtopImbaReceiverUserMessageServericeDeleteMessageResponseData data;

    public void setData(MtopImbaReceiverUserMessageServericeDeleteMessageResponseData mtopImbaReceiverUserMessageServericeDeleteMessageResponseData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "279927841")) {
            iSurgeon.surgeon$dispatch("279927841", new Object[]{this, mtopImbaReceiverUserMessageServericeDeleteMessageResponseData});
        } else {
            this.data = mtopImbaReceiverUserMessageServericeDeleteMessageResponseData;
        }
    }

    @Override // mtopsdk.mtop.domain.BaseOutDo
    public MtopImbaReceiverUserMessageServericeDeleteMessageResponseData getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1393993289") ? (MtopImbaReceiverUserMessageServericeDeleteMessageResponseData) iSurgeon.surgeon$dispatch("-1393993289", new Object[]{this}) : this.data;
    }
}
