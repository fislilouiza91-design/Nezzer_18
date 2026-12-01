package com.taobao.message.msgboxtree.engine.operator.data;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.ripple.datasource.dataobject.ChangedRecoder;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class NodeChangedData {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private ChangedRecoder changedRecoder;
    private ContentNode contentNode;
    private boolean needReport;

    public ChangedRecoder getChangedRecoder() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-552775149") ? (ChangedRecoder) iSurgeon.surgeon$dispatch("-552775149", new Object[]{this}) : this.changedRecoder;
    }

    public ContentNode getContentNode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1009681774") ? (ContentNode) iSurgeon.surgeon$dispatch("-1009681774", new Object[]{this}) : this.contentNode;
    }

    public boolean isNeedReport() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "941806034") ? ((Boolean) iSurgeon.surgeon$dispatch("941806034", new Object[]{this})).booleanValue() : this.needReport;
    }

    public void setChangedRecoder(ChangedRecoder changedRecoder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-149033255")) {
            iSurgeon.surgeon$dispatch("-149033255", new Object[]{this, changedRecoder});
        } else {
            this.changedRecoder = changedRecoder;
        }
    }

    public void setContentNode(ContentNode contentNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-183757982")) {
            iSurgeon.surgeon$dispatch("-183757982", new Object[]{this, contentNode});
        } else {
            this.contentNode = contentNode;
        }
    }

    public void setNeedReport(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1616394552")) {
            iSurgeon.surgeon$dispatch("1616394552", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.needReport = z12;
        }
    }
}
