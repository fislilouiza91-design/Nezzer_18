package com.taobao.message.sync.sdk.model;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.sync.sdk.model.body.CommandSyncMsgBody;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class CommandSyncModel extends BaseSyncModel<CommandSyncMsgBody> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String fromTaskId;
    private int fromType;
    private Integer source;

    public CommandSyncModel() {
        this.fromType = 0;
    }

    public String getFromTaskId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1353081989") ? (String) iSurgeon.surgeon$dispatch("1353081989", new Object[]{this}) : this.fromTaskId;
    }

    public int getFromType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-387395852") ? ((Integer) iSurgeon.surgeon$dispatch("-387395852", new Object[]{this})).intValue() : this.fromType;
    }

    public Integer getSource() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1551653327") ? (Integer) iSurgeon.surgeon$dispatch("-1551653327", new Object[]{this}) : this.source;
    }

    public void setFromTaskId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1180952569")) {
            iSurgeon.surgeon$dispatch("1180952569", new Object[]{this, str});
        } else {
            this.fromTaskId = str;
        }
    }

    public void setFromType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1786412846")) {
            iSurgeon.surgeon$dispatch("1786412846", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.fromType = i12;
        }
    }

    public void setSource(Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2118375353")) {
            iSurgeon.surgeon$dispatch("2118375353", new Object[]{this, num});
        } else {
            this.source = num;
        }
    }

    public CommandSyncModel(int i12, int i13, int i14, CommandSyncMsgBody commandSyncMsgBody, Integer num, int i15) {
        super(i12, i13, i14, commandSyncMsgBody);
        this.source = num;
        this.fromType = i15;
    }
}
