package com.taobao.message.sync.executor;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.sync.util.SyncContext;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class BizModel {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String bizData;
    private int bizSerializeType;
    private String fromTaskId;
    private SyncContext syncContext;
    private long syncId;
    private boolean isFirstSync = false;
    private boolean hasMore = false;

    public BizModel(long j, int i, String str) {
        this.syncId = j;
        this.bizSerializeType = i;
        this.bizData = str;
    }

    public String getBizData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1730230619") ? (String) iSurgeon.surgeon$dispatch("1730230619", new Object[]{this}) : this.bizData;
    }

    public int getBizSerializeType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-863128108") ? ((Integer) iSurgeon.surgeon$dispatch("-863128108", new Object[]{this})).intValue() : this.bizSerializeType;
    }

    public String getFromTaskId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1607818498") ? (String) iSurgeon.surgeon$dispatch("1607818498", new Object[]{this}) : this.fromTaskId;
    }

    public SyncContext getSyncContext() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-936504201") ? (SyncContext) iSurgeon.surgeon$dispatch("-936504201", new Object[]{this}) : this.syncContext;
    }

    public long getSyncId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1394654714") ? ((Long) iSurgeon.surgeon$dispatch("-1394654714", new Object[]{this})).longValue() : this.syncId;
    }

    public boolean isFirstSync() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2134319007") ? ((Boolean) iSurgeon.surgeon$dispatch("-2134319007", new Object[]{this})).booleanValue() : this.isFirstSync;
    }

    public boolean isHasMore() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-710237443") ? ((Boolean) iSurgeon.surgeon$dispatch("-710237443", new Object[]{this})).booleanValue() : this.hasMore;
    }

    public void setBizData(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "481288059")) {
            iSurgeon.surgeon$dispatch("481288059", new Object[]{this, str});
        } else {
            this.bizData = str;
        }
    }

    public void setBizSerializeType(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1065134158")) {
            iSurgeon.surgeon$dispatch("1065134158", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.bizSerializeType = i;
        }
    }

    public void setFirstSync(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1869150639")) {
            iSurgeon.surgeon$dispatch("-1869150639", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.isFirstSync = z;
        }
    }

    public void setFromTaskId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "487849756")) {
            iSurgeon.surgeon$dispatch("487849756", new Object[]{this, str});
        } else {
            this.fromTaskId = str;
        }
    }

    public void setHasMore(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "690904501")) {
            iSurgeon.surgeon$dispatch("690904501", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.hasMore = z;
        }
    }

    public void setSyncContext(SyncContext syncContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1845256503")) {
            iSurgeon.surgeon$dispatch("-1845256503", new Object[]{this, syncContext});
        } else {
            this.syncContext = syncContext;
        }
    }

    public void setSyncId(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "489538814")) {
            iSurgeon.surgeon$dispatch("489538814", new Object[]{this, Long.valueOf(j)});
        } else {
            this.syncId = j;
        }
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-146914720")) {
            return (String) iSurgeon.surgeon$dispatch("-146914720", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("BizModel{syncId=");
        sb.append(this.syncId);
        sb.append(", bizSerializeType=");
        sb.append(this.bizSerializeType);
        sb.append(", bizData='");
        sb.append(this.bizData);
        sb.append("', fromTaskId");
        return z0.b(sb, this.fromTaskId, '}');
    }
}
