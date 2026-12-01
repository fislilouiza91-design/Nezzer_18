package com.taobao.message.platform.task.action.data;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SaveDraftData {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String draft;

    public SaveDraftData(String str) {
        this.draft = str;
    }

    public String getDraft() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-446000319") ? (String) iSurgeon.surgeon$dispatch("-446000319", new Object[]{this}) : this.draft;
    }

    public void setDraft(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1550259541")) {
            iSurgeon.surgeon$dispatch("1550259541", new Object[]{this, str});
        } else {
            this.draft = str;
        }
    }
}
