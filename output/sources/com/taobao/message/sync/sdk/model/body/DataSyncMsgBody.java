package com.taobao.message.sync.sdk.model.body;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class DataSyncMsgBody extends BaseSyncMsgBody {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private int dataSerializeType;
    private String syncDataType;
    private long syncId;

    public DataSyncMsgBody() {
    }

    public int getDataSerializeType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "622809017") ? ((Integer) iSurgeon.surgeon$dispatch("622809017", new Object[]{this})).intValue() : this.dataSerializeType;
    }

    public String getSyncDataType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "550827403") ? (String) iSurgeon.surgeon$dispatch("550827403", new Object[]{this}) : this.syncDataType;
    }

    public long getSyncId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1145157682") ? ((Long) iSurgeon.surgeon$dispatch("1145157682", new Object[]{this})).longValue() : this.syncId;
    }

    public void setDataSerializeType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1323159153")) {
            iSurgeon.surgeon$dispatch("1323159153", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.dataSerializeType = i12;
        }
    }

    public void setSyncDataType(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "293661363")) {
            iSurgeon.surgeon$dispatch("293661363", new Object[]{this, str});
        } else {
            this.syncDataType = str;
        }
    }

    public void setSyncId(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1914311762")) {
            iSurgeon.surgeon$dispatch("1914311762", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.syncId = j12;
        }
    }

    public DataSyncMsgBody(int i12, String str, int i13, String str2, long j12, int i14) {
        super(i12, str, i13);
        this.syncDataType = str2;
        this.syncId = j12;
        this.dataSerializeType = i14;
    }
}
