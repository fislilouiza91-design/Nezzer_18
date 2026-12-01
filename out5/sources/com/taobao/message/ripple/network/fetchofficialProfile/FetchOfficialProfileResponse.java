package com.taobao.message.ripple.network.fetchofficialProfile;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import mtopsdk.mtop.domain.BaseOutDo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class FetchOfficialProfileResponse extends BaseOutDo {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String code;
    private JSONObject data;

    public String getCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1645461294") ? (String) iSurgeon.surgeon$dispatch("-1645461294", new Object[]{this}) : this.code;
    }

    public void setCode(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "237550668")) {
            iSurgeon.surgeon$dispatch("237550668", new Object[]{this, str});
        } else {
            this.code = str;
        }
    }

    public void setData(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "757201771")) {
            iSurgeon.surgeon$dispatch("757201771", new Object[]{this, jSONObject});
        } else {
            this.data = jSONObject;
        }
    }

    @Override // mtopsdk.mtop.domain.BaseOutDo
    public JSONObject getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1515916847") ? (JSONObject) iSurgeon.surgeon$dispatch("-1515916847", new Object[]{this}) : this.data;
    }
}
