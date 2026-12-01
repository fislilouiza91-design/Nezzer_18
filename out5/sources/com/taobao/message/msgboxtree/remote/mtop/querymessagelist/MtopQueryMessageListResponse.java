package com.taobao.message.msgboxtree.remote.mtop.querymessagelist;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import mtopsdk.mtop.domain.BaseOutDo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MtopQueryMessageListResponse extends BaseOutDo {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String code;
    private QueryMessageListData data;

    public String getCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1727939696") ? (String) iSurgeon.surgeon$dispatch("-1727939696", new Object[]{this}) : this.code;
    }

    public void setCode(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1975687502")) {
            iSurgeon.surgeon$dispatch("1975687502", new Object[]{this, str});
        } else {
            this.code = str;
        }
    }

    public void setData(QueryMessageListData queryMessageListData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "177044811")) {
            iSurgeon.surgeon$dispatch("177044811", new Object[]{this, queryMessageListData});
        } else {
            this.data = queryMessageListData;
        }
    }

    @Override // mtopsdk.mtop.domain.BaseOutDo
    public QueryMessageListData getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1571626229") ? (QueryMessageListData) iSurgeon.surgeon$dispatch("1571626229", new Object[]{this}) : this.data;
    }
}
