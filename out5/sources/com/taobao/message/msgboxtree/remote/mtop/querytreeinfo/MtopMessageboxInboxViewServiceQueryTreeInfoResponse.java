package com.taobao.message.msgboxtree.remote.mtop.querytreeinfo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.msgboxtree.remote.QueryTreeInfoData;
import mtopsdk.mtop.domain.BaseOutDo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MtopMessageboxInboxViewServiceQueryTreeInfoResponse extends BaseOutDo {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private QueryTreeInfoData data;

    public void setData(QueryTreeInfoData queryTreeInfoData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1445647043")) {
            iSurgeon.surgeon$dispatch("1445647043", new Object[]{this, queryTreeInfoData});
        } else {
            this.data = queryTreeInfoData;
        }
    }

    @Override // mtopsdk.mtop.domain.BaseOutDo
    public QueryTreeInfoData getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1703517757") ? (QueryTreeInfoData) iSurgeon.surgeon$dispatch("-1703517757", new Object[]{this}) : this.data;
    }
}
