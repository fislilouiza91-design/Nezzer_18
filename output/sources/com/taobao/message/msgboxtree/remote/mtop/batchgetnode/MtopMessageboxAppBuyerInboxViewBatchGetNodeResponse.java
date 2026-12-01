package com.taobao.message.msgboxtree.remote.mtop.batchgetnode;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.msgboxtree.remote.QueryNodeListData;
import mtopsdk.mtop.domain.BaseOutDo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MtopMessageboxAppBuyerInboxViewBatchGetNodeResponse extends BaseOutDo {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private QueryNodeListData data;

    public void setData(QueryNodeListData queryNodeListData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-861281958")) {
            iSurgeon.surgeon$dispatch("-861281958", new Object[]{this, queryNodeListData});
        } else {
            this.data = queryNodeListData;
        }
    }

    @Override // mtopsdk.mtop.domain.BaseOutDo
    public QueryNodeListData getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-72523996") ? (QueryNodeListData) iSurgeon.surgeon$dispatch("-72523996", new Object[]{this}) : this.data;
    }
}
