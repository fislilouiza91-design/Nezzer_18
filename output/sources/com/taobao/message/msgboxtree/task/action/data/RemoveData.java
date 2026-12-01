package com.taobao.message.msgboxtree.task.action.data;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class RemoveData {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private List<Code> removeNodeCodeList;

    public RemoveData() {
    }

    public List<Code> getRemoveNodeCodeList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "240445489") ? (List) iSurgeon.surgeon$dispatch("240445489", new Object[]{this}) : this.removeNodeCodeList;
    }

    public void setRemoveNodeCodeList(List<Code> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1402372421")) {
            iSurgeon.surgeon$dispatch("-1402372421", new Object[]{this, list});
        } else {
            this.removeNodeCodeList = list;
        }
    }

    public RemoveData(List<Code> list) {
        this.removeNodeCodeList = list;
    }
}
