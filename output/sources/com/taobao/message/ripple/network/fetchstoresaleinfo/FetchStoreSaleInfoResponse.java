package com.taobao.message.ripple.network.fetchstoresaleinfo;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import mtopsdk.mtop.domain.BaseOutDo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class FetchStoreSaleInfoResponse extends BaseOutDo {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private JSONObject data;

    public void setData(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "824725931")) {
            iSurgeon.surgeon$dispatch("824725931", new Object[]{this, jSONObject});
        } else {
            this.data = jSONObject;
        }
    }

    @Override // mtopsdk.mtop.domain.BaseOutDo
    public JSONObject getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-128265327") ? (JSONObject) iSurgeon.surgeon$dispatch("-128265327", new Object[]{this}) : this.data;
    }
}
