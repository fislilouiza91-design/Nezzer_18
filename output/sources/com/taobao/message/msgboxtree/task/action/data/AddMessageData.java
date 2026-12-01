package com.taobao.message.msgboxtree.task.action.data;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.ripple.datasource.dataobject.Message;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class AddMessageData {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private List<Message> messages;
    private int type;

    public List<Message> getMessages() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "566149354") ? (List) iSurgeon.surgeon$dispatch("566149354", new Object[]{this}) : this.messages;
    }

    public int getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2069025534") ? ((Integer) iSurgeon.surgeon$dispatch("-2069025534", new Object[]{this})).intValue() : this.type;
    }

    public void setMessages(List<Message> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-118784478")) {
            iSurgeon.surgeon$dispatch("-118784478", new Object[]{this, list});
        } else {
            this.messages = list;
        }
    }

    public void setType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "196167904")) {
            iSurgeon.surgeon$dispatch("196167904", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.type = i12;
        }
    }
}
