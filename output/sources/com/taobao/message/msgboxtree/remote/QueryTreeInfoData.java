package com.taobao.message.msgboxtree.remote;

import androidx.annotation.Keep;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import d20.c;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Keep
public class QueryTreeInfoData implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 1;
    private List<RemoteNode> nodeList;
    private String treeVersion;

    public List<RemoteNode> getNodeList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1385127669") ? (List) iSurgeon.surgeon$dispatch("1385127669", new Object[]{this}) : this.nodeList;
    }

    public String getTreeVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2057719554") ? (String) iSurgeon.surgeon$dispatch("2057719554", new Object[]{this}) : this.treeVersion;
    }

    public void setNodeList(List<RemoteNode> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-500260489")) {
            iSurgeon.surgeon$dispatch("-500260489", new Object[]{this, list});
        } else {
            this.nodeList = list;
        }
    }

    public void setTreeVersion(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1359812788")) {
            iSurgeon.surgeon$dispatch("1359812788", new Object[]{this, str});
        } else {
            this.treeVersion = str;
        }
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2068438410")) {
            return (String) iSurgeon.surgeon$dispatch("2068438410", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("QueryTreeInfoData{treeVersion='");
        sb2.append(this.treeVersion);
        sb2.append("', nodeList=");
        return c.a(sb2, this.nodeList, '}');
    }
}
