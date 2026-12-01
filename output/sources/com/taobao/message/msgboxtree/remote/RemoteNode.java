package com.taobao.message.msgboxtree.remote;

import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Keep
public class RemoteNode implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 1;
    private String childDefaultComputed;
    private int childDefaultSyncMode;
    private boolean childDefaultVirtual;
    private String childSortData;
    private int childSortType;
    private String computed;
    private int configNode;
    private String data;
    private String dataId;
    private String ext;
    private boolean isNeedInit;
    private boolean isVirtual;
    private String nodeId;
    private String parentNodeId;
    private String sortData;
    private int sortType;
    private int status;
    private int syncMode;
    private int type;

    public String getChildDefaultComputed() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1772363454") ? (String) iSurgeon.surgeon$dispatch("1772363454", new Object[]{this}) : this.childDefaultComputed;
    }

    public int getChildDefaultSyncMode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-308986716") ? ((Integer) iSurgeon.surgeon$dispatch("-308986716", new Object[]{this})).intValue() : this.childDefaultSyncMode;
    }

    public String getChildSortData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1898202034") ? (String) iSurgeon.surgeon$dispatch("-1898202034", new Object[]{this}) : this.childSortData;
    }

    public int getChildSortType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "573334773") ? ((Integer) iSurgeon.surgeon$dispatch("573334773", new Object[]{this})).intValue() : this.childSortType;
    }

    public String getComputed() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1291299865") ? (String) iSurgeon.surgeon$dispatch("1291299865", new Object[]{this}) : this.computed;
    }

    public int getConfigNode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2087931619") ? ((Integer) iSurgeon.surgeon$dispatch("2087931619", new Object[]{this})).intValue() : this.configNode;
    }

    @Nullable
    public String getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1426737994") ? (String) iSurgeon.surgeon$dispatch("-1426737994", new Object[]{this}) : this.data;
    }

    public String getDataId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1011170383") ? (String) iSurgeon.surgeon$dispatch("-1011170383", new Object[]{this}) : this.dataId;
    }

    public String getExt() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1124469003") ? (String) iSurgeon.surgeon$dispatch("1124469003", new Object[]{this}) : this.ext;
    }

    public String getNodeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2039066633") ? (String) iSurgeon.surgeon$dispatch("2039066633", new Object[]{this}) : this.nodeId;
    }

    public String getParentNodeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-437014637") ? (String) iSurgeon.surgeon$dispatch("-437014637", new Object[]{this}) : this.parentNodeId;
    }

    public String getSortData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1914194932") ? (String) iSurgeon.surgeon$dispatch("1914194932", new Object[]{this}) : this.sortData;
    }

    public int getSortType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1840595825") ? ((Integer) iSurgeon.surgeon$dispatch("-1840595825", new Object[]{this})).intValue() : this.sortType;
    }

    public int getStatus() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-691574763") ? ((Integer) iSurgeon.surgeon$dispatch("-691574763", new Object[]{this})).intValue() : this.status;
    }

    public int getSyncMode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1646150121") ? ((Integer) iSurgeon.surgeon$dispatch("1646150121", new Object[]{this})).intValue() : this.syncMode;
    }

    public int getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2085228659") ? ((Integer) iSurgeon.surgeon$dispatch("-2085228659", new Object[]{this})).intValue() : this.type;
    }

    public boolean isChildDefaultVirtual() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1688221998") ? ((Boolean) iSurgeon.surgeon$dispatch("-1688221998", new Object[]{this})).booleanValue() : this.childDefaultVirtual;
    }

    public boolean isNeedInit() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-156050060") ? ((Boolean) iSurgeon.surgeon$dispatch("-156050060", new Object[]{this})).booleanValue() : this.isNeedInit;
    }

    public boolean isVirtual() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1172218349") ? ((Boolean) iSurgeon.surgeon$dispatch("1172218349", new Object[]{this})).booleanValue() : this.isVirtual;
    }

    public void setChildDefaultComputed(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1833618464")) {
            iSurgeon.surgeon$dispatch("-1833618464", new Object[]{this, str});
        } else {
            this.childDefaultComputed = str;
        }
    }

    public void setChildDefaultSyncMode(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1960809854")) {
            iSurgeon.surgeon$dispatch("1960809854", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.childDefaultSyncMode = i12;
        }
    }

    public void setChildDefaultVirtual(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-515045928")) {
            iSurgeon.surgeon$dispatch("-515045928", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.childDefaultVirtual = z12;
        }
    }

    public void setChildSortData(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-583384600")) {
            iSurgeon.surgeon$dispatch("-583384600", new Object[]{this, str});
        } else {
            this.childSortData = str;
        }
    }

    public void setChildSortType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-17384779")) {
            iSurgeon.surgeon$dispatch("-17384779", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.childSortType = i12;
        }
    }

    public void setComputed(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1493262309")) {
            iSurgeon.surgeon$dispatch("1493262309", new Object[]{this, str});
        } else {
            this.computed = str;
        }
    }

    public void setConfigNode(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-638752225")) {
            iSurgeon.surgeon$dispatch("-638752225", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.configNode = i12;
        }
    }

    public void setData(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1571961624")) {
            iSurgeon.surgeon$dispatch("-1571961624", new Object[]{this, str});
        } else {
            this.data = str;
        }
    }

    public void setDataId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1618364493")) {
            iSurgeon.surgeon$dispatch("1618364493", new Object[]{this, str});
        } else {
            this.dataId = str;
        }
    }

    public void setExt(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1917348811")) {
            iSurgeon.surgeon$dispatch("1917348811", new Object[]{this, str});
        } else {
            this.ext = str;
        }
    }

    public void setNeedInit(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2109891950")) {
            iSurgeon.surgeon$dispatch("-2109891950", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.isNeedInit = z12;
        }
    }

    public void setNodeId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1686431477")) {
            iSurgeon.surgeon$dispatch("1686431477", new Object[]{this, str});
        } else {
            this.nodeId = str;
        }
    }

    public void setParentNodeId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-264670805")) {
            iSurgeon.surgeon$dispatch("-264670805", new Object[]{this, str});
        } else {
            this.parentNodeId = str;
        }
    }

    public void setSortData(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-671827094")) {
            iSurgeon.surgeon$dispatch("-671827094", new Object[]{this, str});
        } else {
            this.sortData = str;
        }
    }

    public void setSortType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-313113357")) {
            iSurgeon.surgeon$dispatch("-313113357", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.sortType = i12;
        }
    }

    public void setStatus(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "810179885")) {
            iSurgeon.surgeon$dispatch("810179885", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.status = i12;
        }
    }

    public void setSyncMode(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "401828569")) {
            iSurgeon.surgeon$dispatch("401828569", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.syncMode = i12;
        }
    }

    public void setType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-306128971")) {
            iSurgeon.surgeon$dispatch("-306128971", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.type = i12;
        }
    }

    public void setVirtual(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-703882979")) {
            iSurgeon.surgeon$dispatch("-703882979", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.isVirtual = z12;
        }
    }
}
