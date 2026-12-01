package com.taobao.message.msgboxtree.repository;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.msgboxtree.tree.Node;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class QueryPageResult {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private Node currentNode;
    private long endCursorTime;
    private List<? extends Node> originRemoteNodeList;
    private List<? extends Node> pageNodeList;
    private List<? extends Node> relatedNodeList;
    private long startCursorTime;
    private String treeVersion;
    private List<? extends Node> unconfiguredNodeList;
    private List<? extends Node> virtualNodeList;

    public QueryPageResult() {
    }

    public void compareAndSetStartCursorTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "546858481")) {
            iSurgeon.surgeon$dispatch("546858481", new Object[]{this, Long.valueOf(j12)});
        } else if (this.startCursorTime > j12) {
            this.startCursorTime = j12;
        }
    }

    public Node getCurrentNode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "797575373") ? (Node) iSurgeon.surgeon$dispatch("797575373", new Object[]{this}) : this.currentNode;
    }

    public long getEndCursorTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1341145812") ? ((Long) iSurgeon.surgeon$dispatch("1341145812", new Object[]{this})).longValue() : this.endCursorTime;
    }

    public List<? extends Node> getOriginRemoteNodeList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-373395961") ? (List) iSurgeon.surgeon$dispatch("-373395961", new Object[]{this}) : this.originRemoteNodeList;
    }

    public List<? extends Node> getPageNodeList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1439007542") ? (List) iSurgeon.surgeon$dispatch("-1439007542", new Object[]{this}) : this.pageNodeList;
    }

    public List<? extends Node> getRelatedNodeList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "651604212") ? (List) iSurgeon.surgeon$dispatch("651604212", new Object[]{this}) : this.relatedNodeList;
    }

    public long getStartCursorTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-733793171") ? ((Long) iSurgeon.surgeon$dispatch("-733793171", new Object[]{this})).longValue() : this.startCursorTime;
    }

    public String getTreeVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1420722596") ? (String) iSurgeon.surgeon$dispatch("-1420722596", new Object[]{this}) : this.treeVersion;
    }

    public List<? extends Node> getUnconfiguredNodeList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "891700434") ? (List) iSurgeon.surgeon$dispatch("891700434", new Object[]{this}) : this.unconfiguredNodeList;
    }

    public List<? extends Node> getVirtualNodeList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-103785516") ? (List) iSurgeon.surgeon$dispatch("-103785516", new Object[]{this}) : this.virtualNodeList;
    }

    public void setCurrentNode(Node node) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-380959701")) {
            iSurgeon.surgeon$dispatch("-380959701", new Object[]{this, node});
        } else {
            this.currentNode = node;
        }
    }

    public void setEndCursorTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1985045416")) {
            iSurgeon.surgeon$dispatch("-1985045416", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.endCursorTime = j12;
        }
    }

    public void setOriginRemoteNodeList(List<? extends Node> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2121800027")) {
            iSurgeon.surgeon$dispatch("-2121800027", new Object[]{this, list});
        } else {
            this.originRemoteNodeList = list;
        }
    }

    public void setPageNodeList(List<? extends Node> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1431069762")) {
            iSurgeon.surgeon$dispatch("1431069762", new Object[]{this, list});
        } else {
            this.pageNodeList = list;
        }
    }

    public void setRelatedNodeList(List<? extends Node> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2056744432")) {
            iSurgeon.surgeon$dispatch("2056744432", new Object[]{this, list});
        } else {
            this.relatedNodeList = list;
        }
    }

    public void setStartCursorTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "40407263")) {
            iSurgeon.surgeon$dispatch("40407263", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.startCursorTime = j12;
        }
    }

    public void setTreeVersion(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "902288538")) {
            iSurgeon.surgeon$dispatch("902288538", new Object[]{this, str});
        } else {
            this.treeVersion = str;
        }
    }

    public void setUnconfiguredNodeList(List<? extends Node> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1558517446")) {
            iSurgeon.surgeon$dispatch("-1558517446", new Object[]{this, list});
        } else {
            this.unconfiguredNodeList = list;
        }
    }

    public void setVirtualNodeList(List<? extends Node> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "114499344")) {
            iSurgeon.surgeon$dispatch("114499344", new Object[]{this, list});
        } else {
            this.virtualNodeList = list;
        }
    }

    public QueryPageResult(String str, Node node, List<Node> list) {
        this.treeVersion = str;
        this.currentNode = node;
        this.pageNodeList = list;
    }
}
