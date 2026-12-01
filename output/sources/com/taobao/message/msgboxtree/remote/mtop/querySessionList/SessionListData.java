package com.taobao.message.msgboxtree.remote.mtop.querySessionList;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.msgboxtree.remote.SyncItem;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SessionListData implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private boolean hasMore;
    private String nextFromSessionList;
    private long nextStartTime;
    private List<SessionDO> sessionViewDTOList;
    private List<SyncItem> syncDatas;
    private long syncId;
    private String userAccountId;
    private int userAccountType;

    public String getNextFromSessionList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1813663459") ? (String) iSurgeon.surgeon$dispatch("1813663459", new Object[]{this}) : this.nextFromSessionList;
    }

    public long getNextStartTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1702030676") ? ((Long) iSurgeon.surgeon$dispatch("-1702030676", new Object[]{this})).longValue() : this.nextStartTime;
    }

    public List<SessionDO> getSessionViewDTOList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "934858195") ? (List) iSurgeon.surgeon$dispatch("934858195", new Object[]{this}) : this.sessionViewDTOList;
    }

    public List<SyncItem> getSyncDatas() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1957747679") ? (List) iSurgeon.surgeon$dispatch("-1957747679", new Object[]{this}) : this.syncDatas;
    }

    public long getSyncId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-276463084") ? ((Long) iSurgeon.surgeon$dispatch("-276463084", new Object[]{this})).longValue() : this.syncId;
    }

    public String getUserAccountId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "916513385") ? (String) iSurgeon.surgeon$dispatch("916513385", new Object[]{this}) : this.userAccountId;
    }

    public int getUserAccountType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1856379573") ? ((Integer) iSurgeon.surgeon$dispatch("-1856379573", new Object[]{this})).intValue() : this.userAccountType;
    }

    public boolean isHasMore() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "407954187") ? ((Boolean) iSurgeon.surgeon$dispatch("407954187", new Object[]{this})).booleanValue() : this.hasMore;
    }

    public void setHasMore(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1531236931")) {
            iSurgeon.surgeon$dispatch("1531236931", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.hasMore = z12;
        }
    }

    public void setNextFromSessionList(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2063681779")) {
            iSurgeon.surgeon$dispatch("2063681779", new Object[]{this, str});
        } else {
            this.nextFromSessionList = str;
        }
    }

    public void setNextStartTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1834236032")) {
            iSurgeon.surgeon$dispatch("-1834236032", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.nextStartTime = j12;
        }
    }

    public void setSessionViewDTOList(List<SessionDO> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1350415015")) {
            iSurgeon.surgeon$dispatch("-1350415015", new Object[]{this, list});
        } else {
            this.sessionViewDTOList = list;
        }
    }

    public void setSyncDatas(List<SyncItem> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1271342749")) {
            iSurgeon.surgeon$dispatch("-1271342749", new Object[]{this, list});
        } else {
            this.syncDatas = list;
        }
    }

    public void setSyncId(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "793740976")) {
            iSurgeon.surgeon$dispatch("793740976", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.syncId = j12;
        }
    }

    public void setUserAccountId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "773447469")) {
            iSurgeon.surgeon$dispatch("773447469", new Object[]{this, str});
        } else {
            this.userAccountId = str;
        }
    }

    public void setUserAccountType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-400033761")) {
            iSurgeon.surgeon$dispatch("-400033761", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.userAccountType = i12;
        }
    }
}
