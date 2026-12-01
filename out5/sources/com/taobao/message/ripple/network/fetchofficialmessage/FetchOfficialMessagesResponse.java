package com.taobao.message.ripple.network.fetchofficialmessage;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import mtopsdk.mtop.domain.BaseOutDo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class FetchOfficialMessagesResponse extends BaseOutDo {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String code;
    private QueryOfficialMessageListData data;

    public String getCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-870829261") ? (String) iSurgeon.surgeon$dispatch("-870829261", new Object[]{this}) : this.code;
    }

    public void setCode(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1518660085")) {
            iSurgeon.surgeon$dispatch("-1518660085", new Object[]{this, str});
        } else {
            this.code = str;
        }
    }

    public void setData(QueryOfficialMessageListData queryOfficialMessageListData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1354639769")) {
            iSurgeon.surgeon$dispatch("1354639769", new Object[]{this, queryOfficialMessageListData});
        } else {
            this.data = queryOfficialMessageListData;
        }
    }

    @Override // mtopsdk.mtop.domain.BaseOutDo
    public QueryOfficialMessageListData getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1179498531") ? (QueryOfficialMessageListData) iSurgeon.surgeon$dispatch("-1179498531", new Object[]{this}) : this.data;
    }
}
