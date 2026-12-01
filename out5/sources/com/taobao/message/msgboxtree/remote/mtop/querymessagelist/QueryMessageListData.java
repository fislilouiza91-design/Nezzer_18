package com.taobao.message.msgboxtree.remote.mtop.querymessagelist;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class QueryMessageListData implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private List<MessageData> result;

    public List<MessageData> getResult() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1084365318") ? (List) iSurgeon.surgeon$dispatch("1084365318", new Object[]{this}) : this.result;
    }

    public void setResult(List<MessageData> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-131623546")) {
            iSurgeon.surgeon$dispatch("-131623546", new Object[]{this, list});
        } else {
            this.result = list;
        }
    }
}
