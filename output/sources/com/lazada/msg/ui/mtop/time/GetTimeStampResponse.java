package com.lazada.msg.ui.mtop.time;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import mtopsdk.mtop.domain.BaseOutDo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class GetTimeStampResponse extends BaseOutDo {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private GetTimeStampData data;

    @Override // mtopsdk.mtop.domain.BaseOutDo
    public Object getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-646319157") ? iSurgeon.surgeon$dispatch("-646319157", new Object[]{this}) : this.data;
    }

    public void setData(GetTimeStampData getTimeStampData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2091759392")) {
            iSurgeon.surgeon$dispatch("2091759392", new Object[]{this, getTimeStampData});
        } else {
            this.data = getTimeStampData;
        }
    }
}
