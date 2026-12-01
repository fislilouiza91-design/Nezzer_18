package com.taobao.message.msgboxtree.remote.mtop.querymessagelist;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MessageData implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String body;
    private String header;

    public String getBody() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1370267224") ? (String) iSurgeon.surgeon$dispatch("-1370267224", new Object[]{this}) : this.body;
    }

    public String getHeader() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1535277997") ? (String) iSurgeon.surgeon$dispatch("-1535277997", new Object[]{this}) : this.header;
    }

    public void setBody(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "178632246")) {
            iSurgeon.surgeon$dispatch("178632246", new Object[]{this, str});
        } else {
            this.body = str;
        }
    }

    public void setHeader(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1744069653")) {
            iSurgeon.surgeon$dispatch("-1744069653", new Object[]{this, str});
        } else {
            this.header = str;
        }
    }
}
