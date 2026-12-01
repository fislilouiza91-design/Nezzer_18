package com.taobao.message.profile.datasource.dataobject;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ChangedRecoder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private Map<String, Object> changedMap;
    private long changedTime;
    private String entryId;

    public Map<String, Object> getChangedMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1315363978") ? (Map) iSurgeon.surgeon$dispatch("-1315363978", new Object[]{this}) : this.changedMap;
    }

    public long getChangedTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1863006188") ? ((Long) iSurgeon.surgeon$dispatch("-1863006188", new Object[]{this})).longValue() : this.changedTime;
    }

    public String getEntryId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-365155828") ? (String) iSurgeon.surgeon$dispatch("-365155828", new Object[]{this}) : this.entryId;
    }

    public void setChangedMap(Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1949717872")) {
            iSurgeon.surgeon$dispatch("1949717872", new Object[]{this, map});
        } else {
            this.changedMap = map;
        }
    }

    public void setChangedTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-998552552")) {
            iSurgeon.surgeon$dispatch("-998552552", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.changedTime = j12;
        }
    }

    public void setEntryId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-51182358")) {
            iSurgeon.surgeon$dispatch("-51182358", new Object[]{this, str});
        } else {
            this.entryId = str;
        }
    }
}
