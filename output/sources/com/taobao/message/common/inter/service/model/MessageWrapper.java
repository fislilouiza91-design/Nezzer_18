package com.taobao.message.common.inter.service.model;

import androidx.appcompat.view.menu.a;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.type.MessageType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class MessageWrapper<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String CUSTOM_PRIX = "C_";
    public static final String MESSAGE_PRIX = "M_";
    public static final String SESSION_PRIX = "S_";
    private T data;
    private Code entityCode;
    private boolean index;
    private MessageType messageType;
    private Code nodeCode;
    private long sortKey;
    private Code wrapperCode;

    public T getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1803926521") ? (T) iSurgeon.surgeon$dispatch("-1803926521", new Object[]{this}) : this.data;
    }

    public Code getEntityCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-904708240") ? (Code) iSurgeon.surgeon$dispatch("-904708240", new Object[]{this}) : this.entityCode;
    }

    public MessageType getMessageType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "345087791") ? (MessageType) iSurgeon.surgeon$dispatch("345087791", new Object[]{this}) : this.messageType;
    }

    public Code getNodeCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1620686833") ? (Code) iSurgeon.surgeon$dispatch("1620686833", new Object[]{this}) : this.nodeCode;
    }

    public long getSortKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1045330152") ? ((Long) iSurgeon.surgeon$dispatch("1045330152", new Object[]{this})).longValue() : this.sortKey;
    }

    public Code getWrapperCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1425808704") ? (Code) iSurgeon.surgeon$dispatch("-1425808704", new Object[]{this}) : this.wrapperCode;
    }

    public boolean isIndex() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1501273063") ? ((Boolean) iSurgeon.surgeon$dispatch("1501273063", new Object[]{this})).booleanValue() : this.index;
    }

    public void setData(T t7) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "24294939")) {
            iSurgeon.surgeon$dispatch("24294939", new Object[]{this, t7});
        } else {
            this.data = t7;
        }
    }

    public void setEntityCode(Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1531367774")) {
            iSurgeon.surgeon$dispatch("-1531367774", new Object[]{this, code});
        } else {
            this.entityCode = code;
        }
    }

    public void setIndex(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1774533957")) {
            iSurgeon.surgeon$dispatch("1774533957", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.index = z12;
        }
    }

    public void setMessageType(MessageType messageType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "862635533")) {
            iSurgeon.surgeon$dispatch("862635533", new Object[]{this, messageType});
        } else {
            this.messageType = messageType;
        }
    }

    public void setNodeCode(Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1791416641")) {
            iSurgeon.surgeon$dispatch("1791416641", new Object[]{this, code});
        } else {
            this.nodeCode = code;
        }
    }

    public void setSortKey(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "568758212")) {
            iSurgeon.surgeon$dispatch("568758212", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.sortKey = j12;
        }
    }

    public void setWrapperCode(Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2087097018")) {
            iSurgeon.surgeon$dispatch("2087097018", new Object[]{this, code});
        } else {
            this.wrapperCode = code;
        }
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1145298925")) {
            return (String) iSurgeon.surgeon$dispatch("1145298925", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("MessageWrapper{wrapperCode='");
        sb2.append(this.wrapperCode);
        sb2.append("', index=");
        sb2.append(this.index);
        sb2.append(", messageType=");
        sb2.append(this.messageType);
        sb2.append(", entityCode='");
        sb2.append(this.entityCode);
        sb2.append("', data=");
        sb2.append(this.data);
        sb2.append(", sortKey=");
        return a.b(sb2, this.sortKey, '}');
    }
}
