package com.taobao.message.msgboxtree.remote;

import androidx.annotation.Keep;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Keep
public class QueryNodeListData implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 1;
    private RemoteNode currentNodeInfo;
    private String extendedData;
    private List<RemoteNode> nodeList;
    private List<RemoteNode> relatedNodeList;
    private String treeVersion;
    private List<RemoteNode> unconfiguredNodeList;
    private List<RemoteNode> virtualNodeList;

    public RemoteNode getCurrentNodeInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "74233543") ? (RemoteNode) iSurgeon.surgeon$dispatch("74233543", new Object[]{this}) : this.currentNodeInfo;
    }

    public String getExtendedData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1957493181") ? (String) iSurgeon.surgeon$dispatch("1957493181", new Object[]{this}) : this.extendedData;
    }

    public List<RemoteNode> getNodeList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "157198881") ? (List) iSurgeon.surgeon$dispatch("157198881", new Object[]{this}) : this.nodeList;
    }

    public List<RemoteNode> getRelatedNodeList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "425982830") ? (List) iSurgeon.surgeon$dispatch("425982830", new Object[]{this}) : this.relatedNodeList;
    }

    public String getTreeVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-205316266") ? (String) iSurgeon.surgeon$dispatch("-205316266", new Object[]{this}) : this.treeVersion;
    }

    public List<RemoteNode> getUnconfiguredNodeList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-377063784") ? (List) iSurgeon.surgeon$dispatch("-377063784", new Object[]{this}) : this.unconfiguredNodeList;
    }

    public List<RemoteNode> getVirtualNodeList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-329406898") ? (List) iSurgeon.surgeon$dispatch("-329406898", new Object[]{this}) : this.virtualNodeList;
    }

    public void setCurrentNodeInfo(RemoteNode remoteNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1125091637")) {
            iSurgeon.surgeon$dispatch("1125091637", new Object[]{this, remoteNode});
        } else {
            this.currentNodeInfo = remoteNode;
        }
    }

    public void setExtendedData(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "950627521")) {
            iSurgeon.surgeon$dispatch("950627521", new Object[]{this, str});
        } else {
            this.extendedData = str;
        }
    }

    public void setNodeList(List<RemoteNode> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "88652747")) {
            iSurgeon.surgeon$dispatch("88652747", new Object[]{this, list});
        } else {
            this.nodeList = list;
        }
    }

    public void setRelatedNodeList(List<RemoteNode> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-642551114")) {
            iSurgeon.surgeon$dispatch("-642551114", new Object[]{this, list});
        } else {
            this.relatedNodeList = list;
        }
    }

    public void setTreeVersion(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-74820896")) {
            iSurgeon.surgeon$dispatch("-74820896", new Object[]{this, str});
        } else {
            this.treeVersion = str;
        }
    }

    public void setUnconfiguredNodeList(List<RemoteNode> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2059464756")) {
            iSurgeon.surgeon$dispatch("2059464756", new Object[]{this, list});
        } else {
            this.unconfiguredNodeList = list;
        }
    }

    public void setVirtualNodeList(List<RemoteNode> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1710171094")) {
            iSurgeon.surgeon$dispatch("1710171094", new Object[]{this, list});
        } else {
            this.virtualNodeList = list;
        }
    }
}
