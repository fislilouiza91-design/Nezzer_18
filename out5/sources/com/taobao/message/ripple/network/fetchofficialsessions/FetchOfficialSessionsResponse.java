package com.taobao.message.ripple.network.fetchofficialsessions;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.network.BaseOutDo;
import com.taobao.message.msgboxtree.remote.mtop.querySessionList.SessionListData;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class FetchOfficialSessionsResponse extends BaseOutDo {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private SessionListData data;

    public void setData(SessionListData sessionListData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "373590583")) {
            iSurgeon.surgeon$dispatch("373590583", new Object[]{this, sessionListData});
        } else {
            this.data = sessionListData;
        }
    }

    /* JADX INFO: renamed from: getData, reason: merged with bridge method [inline-methods] */
    public SessionListData m9getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "694302791") ? (SessionListData) iSurgeon.surgeon$dispatch("694302791", new Object[]{this}) : this.data;
    }
}
