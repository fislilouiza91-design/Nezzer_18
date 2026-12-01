package com.taobao.message.msgboxtree.task.action.data;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.type.FetchType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class RefreshData {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private long cursorTime;
    private FetchType fetchType;
    private int pageSize;

    public long getCursorTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "902149277") ? ((Long) iSurgeon.surgeon$dispatch("902149277", new Object[]{this})).longValue() : this.cursorTime;
    }

    public FetchType getFetchType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2038558246") ? (FetchType) iSurgeon.surgeon$dispatch("2038558246", new Object[]{this}) : this.fetchType;
    }

    public int getPageSize() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-49585329") ? ((Integer) iSurgeon.surgeon$dispatch("-49585329", new Object[]{this})).intValue() : this.pageSize;
    }

    public void setCursorTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1256701767")) {
            iSurgeon.surgeon$dispatch("1256701767", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.cursorTime = j12;
        }
    }

    public void setFetchType(FetchType fetchType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1715697360")) {
            iSurgeon.surgeon$dispatch("-1715697360", new Object[]{this, fetchType});
        } else {
            this.fetchType = fetchType;
        }
    }

    public void setPageSize(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-626362829")) {
            iSurgeon.surgeon$dispatch("-626362829", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.pageSize = i12;
        }
    }
}
