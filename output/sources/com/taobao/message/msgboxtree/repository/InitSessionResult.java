package com.taobao.message.msgboxtree.repository;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.msgboxtree.remote.SyncItem;
import com.taobao.message.msgboxtree.remote.mtop.querySessionList.SessionListData;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class InitSessionResult implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private boolean isHasMore;
    private String nextFromSessionList;
    private long nextStartTime;
    private List<SessionListData> sessionListData;
    private List<SyncItem> syncData;
    private Integer syncId;

    public String getNextFromSessionList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1463011704") ? (String) iSurgeon.surgeon$dispatch("-1463011704", new Object[]{this}) : this.nextFromSessionList;
    }

    public long getNextStartTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "810786983") ? ((Long) iSurgeon.surgeon$dispatch("810786983", new Object[]{this})).longValue() : this.nextStartTime;
    }

    public List<SessionListData> getSessionListData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-246891338") ? (List) iSurgeon.surgeon$dispatch("-246891338", new Object[]{this}) : this.sessionListData;
    }

    public List<SyncItem> getSyncData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "915298993") ? (List) iSurgeon.surgeon$dispatch("915298993", new Object[]{this}) : this.syncData;
    }

    public Integer getSyncId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1576226924") ? (Integer) iSurgeon.surgeon$dispatch("1576226924", new Object[]{this}) : this.syncId;
    }

    public boolean isHasMore() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-652064400") ? ((Boolean) iSurgeon.surgeon$dispatch("-652064400", new Object[]{this})).booleanValue() : this.isHasMore;
    }

    public void setHasMore(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "760623976")) {
            iSurgeon.surgeon$dispatch("760623976", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.isHasMore = z12;
        }
    }

    public void setNextFromSessionList(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-729000466")) {
            iSurgeon.surgeon$dispatch("-729000466", new Object[]{this, str});
        } else {
            this.nextFromSessionList = str;
        }
    }

    public void setNextStartTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1246299931")) {
            iSurgeon.surgeon$dispatch("-1246299931", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.nextStartTime = j12;
        }
    }

    public void setSessionListData(List<SessionListData> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-26813842")) {
            iSurgeon.surgeon$dispatch("-26813842", new Object[]{this, list});
        } else {
            this.sessionListData = list;
        }
    }

    public void setSyncData(List<SyncItem> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2114919739")) {
            iSurgeon.surgeon$dispatch("2114919739", new Object[]{this, list});
        } else {
            this.syncData = list;
        }
    }

    public void setSyncId(Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "298415326")) {
            iSurgeon.surgeon$dispatch("298415326", new Object[]{this, num});
        } else {
            this.syncId = num;
        }
    }
}
