package com.taobao.message.platform.mtop.clickmessage;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import mtopsdk.mtop.domain.BaseOutDo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MtopImbaReceiverUserMessageServiceClickMessageResponse extends BaseOutDo {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private MtopImbaReceiverUserMessageServiceClickMessageResponseData data;

    public void setData(MtopImbaReceiverUserMessageServiceClickMessageResponseData mtopImbaReceiverUserMessageServiceClickMessageResponseData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2068304479")) {
            iSurgeon.surgeon$dispatch("2068304479", new Object[]{this, mtopImbaReceiverUserMessageServiceClickMessageResponseData});
        } else {
            this.data = mtopImbaReceiverUserMessageServiceClickMessageResponseData;
        }
    }

    @Override // mtopsdk.mtop.domain.BaseOutDo
    public MtopImbaReceiverUserMessageServiceClickMessageResponseData getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "504634331") ? (MtopImbaReceiverUserMessageServiceClickMessageResponseData) iSurgeon.surgeon$dispatch("504634331", new Object[]{this}) : this.data;
    }
}
