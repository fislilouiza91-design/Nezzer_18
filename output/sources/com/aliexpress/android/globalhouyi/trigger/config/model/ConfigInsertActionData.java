package com.aliexpress.android.globalhouyi.trigger.config.model;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class ConfigInsertActionData extends ConfigActionData {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private List<String> configs;
    private String taskID;

    public List<String> getConfigs() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "118368627") ? (List) iSurgeon.surgeon$dispatch("118368627", new Object[]{this}) : this.configs;
    }

    public String getTaskID() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1941599515") ? (String) iSurgeon.surgeon$dispatch("1941599515", new Object[]{this}) : this.taskID;
    }

    public void setConfigs(List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1523592879")) {
            iSurgeon.surgeon$dispatch("-1523592879", new Object[]{this, list});
        } else {
            this.configs = list;
        }
    }

    public void setTaskID(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1335049181")) {
            iSurgeon.surgeon$dispatch("-1335049181", new Object[]{this, str});
        } else {
            this.taskID = str;
        }
    }
}
