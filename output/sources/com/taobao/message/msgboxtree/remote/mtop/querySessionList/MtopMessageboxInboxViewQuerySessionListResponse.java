package com.taobao.message.msgboxtree.remote.mtop.querySessionList;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import mtopsdk.mtop.domain.BaseOutDo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MtopMessageboxInboxViewQuerySessionListResponse extends BaseOutDo {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private SessionListData data;

    public void setData(SessionListData sessionListData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "371779704")) {
            iSurgeon.surgeon$dispatch("371779704", new Object[]{this, sessionListData});
        } else {
            this.data = sessionListData;
        }
    }

    @Override // mtopsdk.mtop.domain.BaseOutDo
    public SessionListData getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-968323610") ? (SessionListData) iSurgeon.surgeon$dispatch("-968323610", new Object[]{this}) : this.data;
    }
}
