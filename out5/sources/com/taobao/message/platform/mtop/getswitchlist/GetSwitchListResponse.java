package com.taobao.message.platform.mtop.getswitchlist;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import mtopsdk.mtop.domain.BaseOutDo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class GetSwitchListResponse extends BaseOutDo {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private GetSwitchListResponseData data;

    public void setData(GetSwitchListResponseData getSwitchListResponseData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1793452385")) {
            iSurgeon.surgeon$dispatch("1793452385", new Object[]{this, getSwitchListResponseData});
        } else {
            this.data = getSwitchListResponseData;
        }
    }

    @Override // mtopsdk.mtop.domain.BaseOutDo
    public GetSwitchListResponseData getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1811390971") ? (GetSwitchListResponseData) iSurgeon.surgeon$dispatch("1811390971", new Object[]{this}) : this.data;
    }
}
