package com.aliexpress.android.globalhouyi.trigger.config.model;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class ConfigActionData implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String ACTION_DELETE = "delete";
    public static final String ACTION_INSERT = "insert";
    private String action;
    private long sequence;

    public String getAction() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-586359638") ? (String) iSurgeon.surgeon$dispatch("-586359638", new Object[]{this}) : this.action;
    }

    public long getSequence() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "748896127") ? ((Long) iSurgeon.surgeon$dispatch("748896127", new Object[]{this})).longValue() : this.sequence;
    }

    public void setAction(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1902595700")) {
            iSurgeon.surgeon$dispatch("1902595700", new Object[]{this, str});
        } else {
            this.action = str;
        }
    }

    public void setSequence(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1643240539")) {
            iSurgeon.surgeon$dispatch("-1643240539", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.sequence = j12;
        }
    }
}
