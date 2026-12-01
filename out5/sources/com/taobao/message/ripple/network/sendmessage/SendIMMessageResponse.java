package com.taobao.message.ripple.network.sendmessage;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.network.BaseOutDo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SendIMMessageResponse extends BaseOutDo {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private SendIMMessageResponseData data;

    public void setData(SendIMMessageResponseData sendIMMessageResponseData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1517709459")) {
            iSurgeon.surgeon$dispatch("-1517709459", new Object[]{this, sendIMMessageResponseData});
        } else {
            this.data = sendIMMessageResponseData;
        }
    }

    /* JADX INFO: renamed from: getData, reason: merged with bridge method [inline-methods] */
    public SendIMMessageResponseData m11getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1160614769") ? (SendIMMessageResponseData) iSurgeon.surgeon$dispatch("-1160614769", new Object[]{this}) : this.data;
    }
}
