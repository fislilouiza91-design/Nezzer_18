package com.taobao.message.msgboxtree.tree.helper;

import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.msgboxtree.tree.Node;
import d20.c;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class TreeTraceHelper {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private List<Node> pathNodeSnapshot;
    private boolean snapshotFlag = false;
    private List<Code> path = new ArrayList();
    private Set<Code> nodeIdSet = new HashSet();

    public void enableSnapshot(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "205509840")) {
            iSurgeon.surgeon$dispatch("205509840", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.snapshotFlag = z;
            this.pathNodeSnapshot = new ArrayList();
        }
    }

    public List<Code> getPath() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1610485533") ? (List) iSurgeon.surgeon$dispatch("-1610485533", new Object[]{this}) : this.path;
    }

    public boolean isVisited(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "790248013") ? ((Boolean) iSurgeon.surgeon$dispatch("790248013", new Object[]{this, str})).booleanValue() : this.nodeIdSet.contains(str);
    }

    public void record(Node node) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1802348640")) {
            iSurgeon.surgeon$dispatch("-1802348640", new Object[]{this, node});
            return;
        }
        if (node == null) {
            return;
        }
        this.path.add(node.getNodeCode());
        this.nodeIdSet.add(node.getNodeCode());
        if (this.snapshotFlag) {
            this.pathNodeSnapshot.add(node.clone());
        }
    }

    public String toJsonString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "245093417") ? (String) iSurgeon.surgeon$dispatch("245093417", new Object[]{this}) : JSON.toJSONString(this);
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1897674847")) {
            return (String) iSurgeon.surgeon$dispatch("-1897674847", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("TreeTraceHelper{snapshotFlag=");
        sb.append(this.snapshotFlag);
        sb.append(", path=");
        sb.append(this.path);
        sb.append(", nodeIdSet=");
        sb.append(this.nodeIdSet);
        sb.append(", pathNodeSnapshot=");
        return c.a(sb, this.pathNodeSnapshot, '}');
    }
}
