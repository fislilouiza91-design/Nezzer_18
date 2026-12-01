package com.taobao.message.msgboxtree.remote.mtop.querynodelist;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.msgboxtree.remote.QueryNodeListData;
import mtopsdk.mtop.domain.BaseOutDo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MtopMessageboxInboxViewServiceQueryNodeListResponse extends BaseOutDo {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String code;
    private QueryNodeListData data;

    public String getCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-671022502") ? (String) iSurgeon.surgeon$dispatch("-671022502", new Object[]{this}) : this.code;
    }

    public void setCode(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "380382148")) {
            iSurgeon.surgeon$dispatch("380382148", new Object[]{this, str});
        } else {
            this.code = str;
        }
    }

    public void setData(QueryNodeListData queryNodeListData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "937137815")) {
            iSurgeon.surgeon$dispatch("937137815", new Object[]{this, queryNodeListData});
        } else {
            this.data = queryNodeListData;
        }
    }

    @Override // mtopsdk.mtop.domain.BaseOutDo
    public QueryNodeListData getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2063699527") ? (QueryNodeListData) iSurgeon.surgeon$dispatch("2063699527", new Object[]{this}) : this.data;
    }
}
