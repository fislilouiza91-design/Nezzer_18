package com.taobao.message.msgboxtree.remote.mtop.queryaffectednodelist;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.msgboxtree.remote.QueryNodeListData;
import mtopsdk.mtop.domain.BaseOutDo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MtopMessageboxInboxViewServiceQueryAffectedNodeListResponse extends BaseOutDo {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private QueryNodeListData data;

    public void setData(QueryNodeListData queryNodeListData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "246716831")) {
            iSurgeon.surgeon$dispatch("246716831", new Object[]{this, queryNodeListData});
        } else {
            this.data = queryNodeListData;
        }
    }

    @Override // mtopsdk.mtop.domain.BaseOutDo
    public QueryNodeListData getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1560802753") ? (QueryNodeListData) iSurgeon.surgeon$dispatch("-1560802753", new Object[]{this}) : this.data;
    }
}
