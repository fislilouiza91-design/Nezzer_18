package com.taobao.message.msgboxtree.model;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class Mirror {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String relatedNodeId;

    public String getRelatedNodeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-732921442") ? (String) iSurgeon.surgeon$dispatch("-732921442", new Object[]{this}) : this.relatedNodeId;
    }

    public void setRelatedNodeId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1180575384")) {
            iSurgeon.surgeon$dispatch("1180575384", new Object[]{this, str});
        } else {
            this.relatedNodeId = str;
        }
    }
}
