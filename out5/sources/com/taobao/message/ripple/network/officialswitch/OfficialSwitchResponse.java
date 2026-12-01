package com.taobao.message.ripple.network.officialswitch;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.ripple.network.fetchofficialmessage.QueryOfficialMessageListData;
import mtopsdk.mtop.domain.BaseOutDo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class OfficialSwitchResponse extends BaseOutDo {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String code;
    private QueryOfficialMessageListData data;

    public String getCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1809696654") ? (String) iSurgeon.surgeon$dispatch("-1809696654", new Object[]{this}) : this.code;
    }

    public void setCode(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-558778196")) {
            iSurgeon.surgeon$dispatch("-558778196", new Object[]{this, str});
        } else {
            this.code = str;
        }
    }

    public void setData(QueryOfficialMessageListData queryOfficialMessageListData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1364721832")) {
            iSurgeon.surgeon$dispatch("-1364721832", new Object[]{this, queryOfficialMessageListData});
        } else {
            this.data = queryOfficialMessageListData;
        }
    }

    @Override // mtopsdk.mtop.domain.BaseOutDo
    public QueryOfficialMessageListData getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1919368766") ? (QueryOfficialMessageListData) iSurgeon.surgeon$dispatch("1919368766", new Object[]{this}) : this.data;
    }
}
