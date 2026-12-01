package com.taobao.message.ripple.network.officialfollow;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import mtopsdk.mtop.domain.BaseOutDo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class OfficialFollowResponse extends BaseOutDo {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String code;
    private OfficialFollowResult data;

    public String getCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1517691374") ? (String) iSurgeon.surgeon$dispatch("-1517691374", new Object[]{this}) : this.code;
    }

    public void setCode(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-96549108")) {
            iSurgeon.surgeon$dispatch("-96549108", new Object[]{this, str});
        } else {
            this.code = str;
        }
    }

    public void setData(OfficialFollowResult officialFollowResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "595562165")) {
            iSurgeon.surgeon$dispatch("595562165", new Object[]{this, officialFollowResult});
        } else {
            this.data = officialFollowResult;
        }
    }

    @Override // mtopsdk.mtop.domain.BaseOutDo
    public OfficialFollowResult getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1580187355") ? (OfficialFollowResult) iSurgeon.surgeon$dispatch("1580187355", new Object[]{this}) : this.data;
    }
}
