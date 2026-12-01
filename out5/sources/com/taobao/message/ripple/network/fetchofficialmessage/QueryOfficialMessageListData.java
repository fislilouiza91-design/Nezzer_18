package com.taobao.message.ripple.network.fetchofficialmessage;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.ripple.protocol.body.ProtocolMessageBody;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class QueryOfficialMessageListData implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private List<ProtocolMessageBody> result;

    public List<ProtocolMessageBody> getResult() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1042861904") ? (List) iSurgeon.surgeon$dispatch("1042861904", new Object[]{this}) : this.result;
    }

    public void setResult(List<ProtocolMessageBody> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1418229380")) {
            iSurgeon.surgeon$dispatch("-1418229380", new Object[]{this, list});
        } else {
            this.result = list;
        }
    }
}
