package com.taobao.message.sync.datasource;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SyncDataSourceModel {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private transient long accsPushSyncId;
    private long errorSyncId;
    private long localSyncId;
    private transient long memSyncId;
    private int status;
    private String syncDataType;

    public SyncDataSourceModel() {
        this(null);
    }

    public long getAccsPushSyncId() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1623704101")) {
            return ((Long) iSurgeon.surgeon$dispatch("-1623704101", new Object[]{this})).longValue();
        }
        long j12 = this.accsPushSyncId;
        return j12 == -1 ? getMemSyncId() : j12;
    }

    public long getErrorSyncId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1888198071") ? ((Long) iSurgeon.surgeon$dispatch("1888198071", new Object[]{this})).longValue() : this.errorSyncId;
    }

    public long getLocalSyncId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2140147788") ? ((Long) iSurgeon.surgeon$dispatch("-2140147788", new Object[]{this})).longValue() : this.localSyncId;
    }

    public long getMemSyncId() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-247176310")) {
            return ((Long) iSurgeon.surgeon$dispatch("-247176310", new Object[]{this})).longValue();
        }
        long j12 = this.memSyncId;
        return j12 == -1 ? this.localSyncId : j12;
    }

    public int getStatus() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1777108374") ? ((Integer) iSurgeon.surgeon$dispatch("-1777108374", new Object[]{this})).intValue() : this.status;
    }

    public String getSyncDataType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1848182954") ? (String) iSurgeon.surgeon$dispatch("-1848182954", new Object[]{this}) : this.syncDataType;
    }

    public void setAccsPushSyncId(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-553945143")) {
            iSurgeon.surgeon$dispatch("-553945143", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.accsPushSyncId = j12;
        }
    }

    public void setErrorSyncId(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-675337515")) {
            iSurgeon.surgeon$dispatch("-675337515", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.errorSyncId = j12;
        }
    }

    public void setLocalSyncId(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1000007560")) {
            iSurgeon.surgeon$dispatch("-1000007560", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.localSyncId = j12;
        }
    }

    public void setMemSyncId(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-903943070")) {
            iSurgeon.surgeon$dispatch("-903943070", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.memSyncId = j12;
        }
    }

    public void setStatus(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1518376312")) {
            iSurgeon.surgeon$dispatch("1518376312", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.status = i12;
        }
    }

    public void setSyncDataType(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1061215672")) {
            iSurgeon.surgeon$dispatch("-1061215672", new Object[]{this, str});
        } else {
            this.syncDataType = str;
        }
    }

    public SyncDataSourceModel(String str) {
        this.syncDataType = str;
        this.status = 2;
        this.accsPushSyncId = -1L;
        this.memSyncId = -1L;
        this.localSyncId = -1L;
        this.errorSyncId = -1L;
    }
}
