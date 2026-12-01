package com.aliexpress.module.imsdk.agoo.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class AgooPushMessage implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = -1494004888716427845L;
    private AgooPushMessageBody body;
    private String messageId;
    private String taskId;

    public AgooPushMessageBody getBody() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1669766207") ? (AgooPushMessageBody) iSurgeon.surgeon$dispatch("1669766207", new Object[]{this}) : this.body;
    }

    public String getMessageId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-334262238") ? (String) iSurgeon.surgeon$dispatch("-334262238", new Object[]{this}) : this.messageId;
    }

    public String getTaskId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1570974614") ? (String) iSurgeon.surgeon$dispatch("1570974614", new Object[]{this}) : this.taskId;
    }

    public void setBody(AgooPushMessageBody agooPushMessageBody) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1076500299")) {
            iSurgeon.surgeon$dispatch("1076500299", new Object[]{this, agooPushMessageBody});
        } else {
            this.body = agooPushMessageBody;
        }
    }

    public void setMessageId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "557567636")) {
            iSurgeon.surgeon$dispatch("557567636", new Object[]{this, str});
        } else {
            this.messageId = str;
        }
    }

    public void setTaskId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "60480776")) {
            iSurgeon.surgeon$dispatch("60480776", new Object[]{this, str});
        } else {
            this.taskId = str;
        }
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "683260738")) {
            return (String) iSurgeon.surgeon$dispatch("683260738", new Object[]{this});
        }
        return "AgooPushMessage{messageId='" + this.messageId + "', taskId='" + this.taskId + "', body=" + this.body + '}';
    }
}
