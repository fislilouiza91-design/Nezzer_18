package com.taobao.message.msgboxtree.task.action.data;

import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.type.FetchType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class OfficialRequestData implements Cloneable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private long cursor;
    private FetchType fetchType;
    private int pageSize;

    @Nullable
    private Code sessionCode;
    private int sessionType;
    private boolean skipCache;
    private boolean useNewLogic;

    public OfficialRequestData() {
        this.sessionType = 1000;
        this.cursor = -1L;
        this.fetchType = FetchType.FetchTypeNew;
        this.pageSize = 15;
        this.skipCache = false;
        this.useNewLogic = false;
    }

    public Object clone() throws CloneNotSupportedException {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1720022940") ? iSurgeon.surgeon$dispatch("-1720022940", new Object[]{this}) : super.clone();
    }

    public long getCursor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-436990413") ? ((Long) iSurgeon.surgeon$dispatch("-436990413", new Object[]{this})).longValue() : this.cursor;
    }

    public FetchType getFetchType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1240868847") ? (FetchType) iSurgeon.surgeon$dispatch("1240868847", new Object[]{this}) : this.fetchType;
    }

    public int getPageSize() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-774075368") ? ((Integer) iSurgeon.surgeon$dispatch("-774075368", new Object[]{this})).intValue() : this.pageSize;
    }

    @Nullable
    public Code getSessionCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-435366403") ? (Code) iSurgeon.surgeon$dispatch("-435366403", new Object[]{this}) : this.sessionCode;
    }

    public int getSessionType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1427015832") ? ((Integer) iSurgeon.surgeon$dispatch("1427015832", new Object[]{this})).intValue() : this.sessionType;
    }

    public boolean isSkipCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1025704118") ? ((Boolean) iSurgeon.surgeon$dispatch("1025704118", new Object[]{this})).booleanValue() : this.skipCache;
    }

    public boolean isUseNewLogic() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "652056180") ? ((Boolean) iSurgeon.surgeon$dispatch("652056180", new Object[]{this})).booleanValue() : this.useNewLogic;
    }

    public void setCursor(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "112361073")) {
            iSurgeon.surgeon$dispatch("112361073", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.cursor = j12;
        }
    }

    public void setFetchType(FetchType fetchType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-674264953")) {
            iSurgeon.surgeon$dispatch("-674264953", new Object[]{this, fetchType});
        } else {
            this.fetchType = fetchType;
        }
    }

    public void setPageSize(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1610717558")) {
            iSurgeon.surgeon$dispatch("-1610717558", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.pageSize = i12;
        }
    }

    public void setSessionCode(@Nullable Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1568930019")) {
            iSurgeon.surgeon$dispatch("-1568930019", new Object[]{this, code});
        } else {
            this.sessionCode = code;
        }
    }

    public void setSessionType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2087085966")) {
            iSurgeon.surgeon$dispatch("-2087085966", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.sessionType = i12;
        }
    }

    public void setSkipCache(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-442146282")) {
            iSurgeon.surgeon$dispatch("-442146282", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.skipCache = z12;
        }
    }

    public void setUseNewLogic(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "935192344")) {
            iSurgeon.surgeon$dispatch("935192344", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.useNewLogic = z12;
        }
    }

    public OfficialRequestData(long j12, FetchType fetchType, int i12) {
        this.sessionType = 1000;
        this.cursor = -1L;
        FetchType fetchType2 = FetchType.FetchTypeNew;
        this.skipCache = false;
        this.useNewLogic = false;
        this.cursor = j12;
        this.fetchType = fetchType;
        this.pageSize = i12;
    }
}
