package com.taobao.message.msgboxtree.repository;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.msgboxtree.tree.Node;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class QueryStructResult {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private List<? extends Node> nodeList;
    private String treeVersion;

    public QueryStructResult() {
    }

    public List<? extends Node> getNodeList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-623647275") ? (List) iSurgeon.surgeon$dispatch("-623647275", new Object[]{this}) : this.nodeList;
    }

    public String getTreeVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1534913502") ? (String) iSurgeon.surgeon$dispatch("-1534913502", new Object[]{this}) : this.treeVersion;
    }

    public void setNodeList(List<? extends Node> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1652225687")) {
            iSurgeon.surgeon$dispatch("1652225687", new Object[]{this, list});
        } else {
            this.nodeList = list;
        }
    }

    public void setTreeVersion(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1657337748")) {
            iSurgeon.surgeon$dispatch("1657337748", new Object[]{this, str});
        } else {
            this.treeVersion = str;
        }
    }

    public QueryStructResult(String str, List<? extends Node> list) {
        this.treeVersion = str;
        this.nodeList = list;
    }
}
