package com.taobao.message.kit.monitor;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class IMMonitorInfo implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String bussiness;
    private String chainId;
    private long dbStartTime;
    private long dbTime;
    private ConcurrentHashMap<String, String> dimensionMap = new ConcurrentHashMap<>(4);
    private String errorCode;
    private String errorMsg;
    private Map<String, String> extMap;
    private long mtopStartTime;
    private long mtopTime;
    private long startTime;

    public String getBussiness() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2063301777") ? (String) iSurgeon.surgeon$dispatch("2063301777", new Object[]{this}) : this.bussiness;
    }

    public String getChainId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-668718880") ? (String) iSurgeon.surgeon$dispatch("-668718880", new Object[]{this}) : this.chainId;
    }

    public long getDbStartTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-205064097") ? ((Long) iSurgeon.surgeon$dispatch("-205064097", new Object[]{this})).longValue() : this.dbStartTime;
    }

    public long getDbTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1563342665") ? ((Long) iSurgeon.surgeon$dispatch("-1563342665", new Object[]{this})).longValue() : this.dbTime;
    }

    public ConcurrentHashMap<String, String> getDimensionMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "440132718") ? (ConcurrentHashMap) iSurgeon.surgeon$dispatch("440132718", new Object[]{this}) : this.dimensionMap;
    }

    public String getErrorCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1997665159") ? (String) iSurgeon.surgeon$dispatch("-1997665159", new Object[]{this}) : this.errorCode;
    }

    public String getErrorMsg() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-39371413") ? (String) iSurgeon.surgeon$dispatch("-39371413", new Object[]{this}) : this.errorMsg;
    }

    public Map<String, String> getExtMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1680493736") ? (Map) iSurgeon.surgeon$dispatch("1680493736", new Object[]{this}) : this.extMap;
    }

    public long getMtopStartTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1421986583") ? ((Long) iSurgeon.surgeon$dispatch("-1421986583", new Object[]{this})).longValue() : this.mtopStartTime;
    }

    public long getMtopTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-143335955") ? ((Long) iSurgeon.surgeon$dispatch("-143335955", new Object[]{this})).longValue() : this.mtopTime;
    }

    public long getStartTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1865336191") ? ((Long) iSurgeon.surgeon$dispatch("-1865336191", new Object[]{this})).longValue() : this.startTime;
    }

    public void setBussiness(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1867608069")) {
            iSurgeon.surgeon$dispatch("1867608069", new Object[]{this, str});
        } else {
            this.bussiness = str;
        }
    }

    public void setChainId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-871702378")) {
            iSurgeon.surgeon$dispatch("-871702378", new Object[]{this, str});
        } else {
            this.chainId = str;
        }
    }

    public void setDbStartTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1141955283")) {
            iSurgeon.surgeon$dispatch("-1141955283", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.dbStartTime = j12;
        }
    }

    public void setDbTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-444820371")) {
            iSurgeon.surgeon$dispatch("-444820371", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.dbTime = j12;
        }
    }

    public void setErrorCode(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "531684637")) {
            iSurgeon.surgeon$dispatch("531684637", new Object[]{this, str});
        } else {
            this.errorCode = str;
        }
    }

    public void setErrorMsg(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1102841645")) {
            iSurgeon.surgeon$dispatch("-1102841645", new Object[]{this, str});
        } else {
            this.errorMsg = str;
        }
    }

    public void setExtMap(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-928139138")) {
            iSurgeon.surgeon$dispatch("-928139138", new Object[]{this, map});
        } else {
            this.extMap = map;
        }
    }

    public void setMtopStartTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1742803741")) {
            iSurgeon.surgeon$dispatch("-1742803741", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.mtopStartTime = j12;
        }
    }

    public void setMtopTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "762335991")) {
            iSurgeon.surgeon$dispatch("762335991", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.mtopTime = j12;
        }
    }

    public void setStartTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "472708171")) {
            iSurgeon.surgeon$dispatch("472708171", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.startTime = j12;
        }
    }
}
