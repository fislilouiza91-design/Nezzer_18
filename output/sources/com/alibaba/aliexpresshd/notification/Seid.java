package com.alibaba.aliexpresshd.notification;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class Seid implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String bizCode;
    private String bizId;
    private String bizType;
    private String rent;
    private String sourceId;
    private String timestamp;
    private TraceMap traceMap;
    private String uuid;

    public String getBizCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-391778603") ? (String) iSurgeon.surgeon$dispatch("-391778603", new Object[]{this}) : this.bizCode;
    }

    public String getBizId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-217239997") ? (String) iSurgeon.surgeon$dispatch("-217239997", new Object[]{this}) : this.bizId;
    }

    public String getBizType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-655022174") ? (String) iSurgeon.surgeon$dispatch("-655022174", new Object[]{this}) : this.bizType;
    }

    public String getRent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "975621978") ? (String) iSurgeon.surgeon$dispatch("975621978", new Object[]{this}) : this.rent;
    }

    public String getSourceId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-629563593") ? (String) iSurgeon.surgeon$dispatch("-629563593", new Object[]{this}) : this.sourceId;
    }

    public String getTimestamp() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1112559413") ? (String) iSurgeon.surgeon$dispatch("-1112559413", new Object[]{this}) : this.timestamp;
    }

    public TraceMap getTraceMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2009215614") ? (TraceMap) iSurgeon.surgeon$dispatch("-2009215614", new Object[]{this}) : this.traceMap;
    }

    public String getUuid() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1729696476") ? (String) iSurgeon.surgeon$dispatch("1729696476", new Object[]{this}) : this.uuid;
    }

    public void setBizCode(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-876488383")) {
            iSurgeon.surgeon$dispatch("-876488383", new Object[]{this, str});
        } else {
            this.bizCode = str;
        }
    }

    public void setBizId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "51894931")) {
            iSurgeon.surgeon$dispatch("51894931", new Object[]{this, str});
        } else {
            this.bizId = str;
        }
    }

    public void setBizType(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-447104492")) {
            iSurgeon.surgeon$dispatch("-447104492", new Object[]{this, str});
        } else {
            this.bizType = str;
        }
    }

    public void setRent(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-113246524")) {
            iSurgeon.surgeon$dispatch("-113246524", new Object[]{this, str});
        } else {
            this.rent = str;
        }
    }

    public void setSourceId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2076037255")) {
            iSurgeon.surgeon$dispatch("2076037255", new Object[]{this, str});
        } else {
            this.sourceId = str;
        }
    }

    public void setTimestamp(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2094808309")) {
            iSurgeon.surgeon$dispatch("-2094808309", new Object[]{this, str});
        } else {
            this.timestamp = str;
        }
    }

    public void setTraceMap(TraceMap traceMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-593634512")) {
            iSurgeon.surgeon$dispatch("-593634512", new Object[]{this, traceMap});
        } else {
            this.traceMap = traceMap;
        }
    }

    public void setUuid(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1788226434")) {
            iSurgeon.surgeon$dispatch("1788226434", new Object[]{this, str});
        } else {
            this.uuid = str;
        }
    }
}
