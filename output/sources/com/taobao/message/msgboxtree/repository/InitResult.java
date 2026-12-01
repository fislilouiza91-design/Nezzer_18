package com.taobao.message.msgboxtree.repository;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.msgboxtree.remote.SyncItem;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class InitResult {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private long endCursorTime;
    private boolean isHasMore;
    private List<SyncItem> syncData;

    public long getEndCursorTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-125998677") ? ((Long) iSurgeon.surgeon$dispatch("-125998677", new Object[]{this})).longValue() : this.endCursorTime;
    }

    public List<SyncItem> getSyncData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1239196329") ? (List) iSurgeon.surgeon$dispatch("-1239196329", new Object[]{this}) : this.syncData;
    }

    public boolean isHasMore() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-393753078") ? ((Boolean) iSurgeon.surgeon$dispatch("-393753078", new Object[]{this})).booleanValue() : this.isHasMore;
    }

    public void setEndCursorTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-221884319")) {
            iSurgeon.surgeon$dispatch("-221884319", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.endCursorTime = j12;
        }
    }

    public void setHasMore(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-110298750")) {
            iSurgeon.surgeon$dispatch("-110298750", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.isHasMore = z12;
        }
    }

    public void setSyncData(List<SyncItem> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-249925803")) {
            iSurgeon.surgeon$dispatch("-249925803", new Object[]{this, list});
        } else {
            this.syncData = list;
        }
    }
}
