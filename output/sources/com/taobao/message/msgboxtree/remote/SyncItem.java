package com.taobao.message.msgboxtree.remote;

import android.taobao.windvane.webview.c;
import androidx.annotation.Keep;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Keep
public class SyncItem implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 1;
    private String syncDataType;
    private long syncId;
    private int syncNamespace;

    public String getSyncDataType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1374283045") ? (String) iSurgeon.surgeon$dispatch("1374283045", new Object[]{this}) : this.syncDataType;
    }

    public long getSyncId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1512558040") ? ((Long) iSurgeon.surgeon$dispatch("1512558040", new Object[]{this})).longValue() : this.syncId;
    }

    public int getSyncNamespace() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1518936189") ? ((Integer) iSurgeon.surgeon$dispatch("-1518936189", new Object[]{this})).intValue() : this.syncNamespace;
    }

    public void setSyncDataType(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "50982489")) {
            iSurgeon.surgeon$dispatch("50982489", new Object[]{this, str});
        } else {
            this.syncDataType = str;
        }
    }

    public void setSyncId(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "418820972")) {
            iSurgeon.surgeon$dispatch("418820972", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.syncId = j12;
        }
    }

    public void setSyncNamespace(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-453275161")) {
            iSurgeon.surgeon$dispatch("-453275161", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.syncNamespace = i12;
        }
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2070473266")) {
            return (String) iSurgeon.surgeon$dispatch("2070473266", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("SyncItem{syncDataType='");
        sb2.append(this.syncDataType);
        sb2.append("', syncId=");
        sb2.append(this.syncId);
        sb2.append(", syncNamespace=");
        return c.a(sb2, this.syncNamespace, '}');
    }
}
