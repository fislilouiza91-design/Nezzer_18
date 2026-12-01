package com.taobao.message.platform.mtop.pushswitch;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import mtopsdk.mtop.domain.BaseOutDo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class PushSwitchListResponse extends BaseOutDo {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private PushSwitchListResponseData data;

    public void setData(PushSwitchListResponseData pushSwitchListResponseData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2115025983")) {
            iSurgeon.surgeon$dispatch("2115025983", new Object[]{this, pushSwitchListResponseData});
        } else {
            this.data = pushSwitchListResponseData;
        }
    }

    @Override // mtopsdk.mtop.domain.BaseOutDo
    public PushSwitchListResponseData getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1950108923") ? (PushSwitchListResponseData) iSurgeon.surgeon$dispatch("-1950108923", new Object[]{this}) : this.data;
    }
}
