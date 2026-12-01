package com.taobao.message.ripple.datasource.dataobject;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ChangedRecoder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private Map<String, Object> changedMap;
    private long changedTime;
    private Long dbId;
    private Code entryCode;

    public Map<String, Object> getChangedMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-198426789") ? (Map) iSurgeon.surgeon$dispatch("-198426789", new Object[]{this}) : this.changedMap;
    }

    public long getChangedTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-253150193") ? ((Long) iSurgeon.surgeon$dispatch("-253150193", new Object[]{this})).longValue() : this.changedTime;
    }

    public Long getDbId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1090732000") ? (Long) iSurgeon.surgeon$dispatch("1090732000", new Object[]{this}) : this.dbId;
    }

    public Code getEntryCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1476675928") ? (Code) iSurgeon.surgeon$dispatch("-1476675928", new Object[]{this}) : this.entryCode;
    }

    public void setChangedMap(Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2079934933")) {
            iSurgeon.surgeon$dispatch("-2079934933", new Object[]{this, map});
        } else {
            this.changedMap = map;
        }
    }

    public void setChangedTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1662343037")) {
            iSurgeon.surgeon$dispatch("1662343037", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.changedTime = j12;
        }
    }

    public void setDbId(Long l12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-413421496")) {
            iSurgeon.surgeon$dispatch("-413421496", new Object[]{this, l12});
        } else {
            this.dbId = l12;
        }
    }

    public void setEntryCode(Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "189171922")) {
            iSurgeon.surgeon$dispatch("189171922", new Object[]{this, code});
        } else {
            this.entryCode = code;
        }
    }
}
