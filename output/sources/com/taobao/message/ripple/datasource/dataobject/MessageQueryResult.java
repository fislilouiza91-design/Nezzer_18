package com.taobao.message.ripple.datasource.dataobject;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import d20.c;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MessageQueryResult {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private List<Message> messages;
    private long segmentStartTime = -1;
    private long segmentEndTime = -1;

    public List<Message> getMessages() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-261477915") ? (List) iSurgeon.surgeon$dispatch("-261477915", new Object[]{this}) : this.messages;
    }

    public long getSegmentEndTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-891756947") ? ((Long) iSurgeon.surgeon$dispatch("-891756947", new Object[]{this})).longValue() : this.segmentEndTime;
    }

    public long getSegmentStartTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "994216454") ? ((Long) iSurgeon.surgeon$dispatch("994216454", new Object[]{this})).longValue() : this.segmentStartTime;
    }

    public boolean hasMessage() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-965321795")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-965321795", new Object[]{this})).booleanValue();
        }
        List<Message> list = this.messages;
        return (list == null || list.isEmpty()) ? false : true;
    }

    public void setMessages(List<Message> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-5426041")) {
            iSurgeon.surgeon$dispatch("-5426041", new Object[]{this, list});
        } else {
            this.messages = list;
        }
    }

    public void setSegmentEndTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "661580151")) {
            iSurgeon.surgeon$dispatch("661580151", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.segmentEndTime = j12;
        }
    }

    public void setSegmentStartTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1486725634")) {
            iSurgeon.surgeon$dispatch("-1486725634", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.segmentStartTime = j12;
        }
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "890530470")) {
            return (String) iSurgeon.surgeon$dispatch("890530470", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("MessageQueryResult{segmentStartTime=");
        sb2.append(this.segmentStartTime);
        sb2.append(", segmentEndTime=");
        sb2.append(this.segmentEndTime);
        sb2.append(", messages=");
        return c.a(sb2, this.messages, '}');
    }
}
