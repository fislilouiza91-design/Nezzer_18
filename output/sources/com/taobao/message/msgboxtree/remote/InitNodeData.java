package com.taobao.message.msgboxtree.remote;

import androidx.annotation.Keep;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Keep
public class InitNodeData extends QueryNodeListData implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 1;
    private String ext;
    private boolean isHasMore;
    private long nextStartTime;
    private List<SyncItem> syncData;

    public String getExt() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "483198623") ? (String) iSurgeon.surgeon$dispatch("483198623", new Object[]{this}) : this.ext;
    }

    public long getNextStartTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "898311034") ? ((Long) iSurgeon.surgeon$dispatch("898311034", new Object[]{this})).longValue() : this.nextStartTime;
    }

    public List<SyncItem> getSyncData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1045082564") ? (List) iSurgeon.surgeon$dispatch("1045082564", new Object[]{this}) : this.syncData;
    }

    public boolean isHasMore() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-568459779") ? ((Boolean) iSurgeon.surgeon$dispatch("-568459779", new Object[]{this})).booleanValue() : this.isHasMore;
    }

    public void setExt(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-782163785")) {
            iSurgeon.surgeon$dispatch("-782163785", new Object[]{this, str});
        } else {
            this.ext = str;
        }
    }

    public void setHasMore(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-499713867")) {
            iSurgeon.surgeon$dispatch("-499713867", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.isHasMore = z12;
        }
    }

    public void setNextStartTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1466945650")) {
            iSurgeon.surgeon$dispatch("1466945650", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.nextStartTime = j12;
        }
    }

    public void setSyncData(List<SyncItem> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1843243144")) {
            iSurgeon.surgeon$dispatch("1843243144", new Object[]{this, list});
        } else {
            this.syncData = list;
        }
    }
}
