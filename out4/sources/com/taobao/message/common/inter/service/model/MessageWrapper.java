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

    public void setData(T t) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "24294939")) {
            iSurgeon.surgeon$dispatch("24294939", new Object[]{this, t});
        } else {
            this.data = t;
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

    public void setIndex(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1774533957")) {
            iSurgeon.surgeon$dispatch("1774533957", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.index = z;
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

    public void setSortKey(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "568758212")) {
            iSurgeon.surgeon$dispatch("568758212", new Object[]{this, Long.valueOf(j)});
        } else {
            this.sortKey = j;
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
        StringBuilder sb = new StringBuilder("MessageWrapper{wrapperCode='");
        sb.append(this.wrapperCode);
        sb.append("', index=");
        sb.append(this.index);
        sb.append(", messageType=");
        sb.append(this.messageType);
        sb.append(", entityCode='");
        sb.append(this.entityCode);
        sb.append("', data=");
        sb.append(this.data);
        sb.append(", sortKey=");
        return a.b(sb, this.sortKey, '}');
    }
}
