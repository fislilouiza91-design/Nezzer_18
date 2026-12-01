package com.taobao.message.msgboxtree.task.action.data;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ReadSessionData {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private long cursorTime;
    private String publicAccountId;
    private String publicAccountType;
    private Code sessionCode;

    public long getCursorTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1246955682") ? ((Long) iSurgeon.surgeon$dispatch("1246955682", new Object[]{this})).longValue() : this.cursorTime;
    }

    public String getPublicAccountId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-886639002") ? (String) iSurgeon.surgeon$dispatch("-886639002", new Object[]{this}) : this.publicAccountId;
    }

    public String getPublicAccountType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "297628421") ? (String) iSurgeon.surgeon$dispatch("297628421", new Object[]{this}) : this.publicAccountType;
    }

    public Code getSessionCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "829233665") ? (Code) iSurgeon.surgeon$dispatch("829233665", new Object[]{this}) : this.sessionCode;
    }

    public void setCursorTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-939201566")) {
            iSurgeon.surgeon$dispatch("-939201566", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.cursorTime = j12;
        }
    }

    public void setPublicAccountId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1434191920")) {
            iSurgeon.surgeon$dispatch("-1434191920", new Object[]{this, str});
        } else {
            this.publicAccountId = str;
        }
    }

    public void setPublicAccountType(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1647541265")) {
            iSurgeon.surgeon$dispatch("1647541265", new Object[]{this, str});
        } else {
            this.publicAccountType = str;
        }
    }

    public void setSessionCode(Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1021033575")) {
            iSurgeon.surgeon$dispatch("-1021033575", new Object[]{this, code});
        } else {
            this.sessionCode = code;
        }
    }
}
