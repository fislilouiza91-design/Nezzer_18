package com.taobao.message.sync.network.syncdata;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.sync.sdk.model.DataSyncModel;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class NetworkSyncDataModel implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String accountId;
    private int accountType;
    private long lastSyncId;
    private int namespace;
    private Map<String, Long> syncDataStatusMap;
    private Map<String, List<DataSyncModel>> syncDataValuesMap;
    private Map<String, Integer> syncRebaseStatusMap;

    public String getAccountId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2066235436") ? (String) iSurgeon.surgeon$dispatch("-2066235436", new Object[]{this}) : this.accountId;
    }

    public int getAccountType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "859782976") ? ((Integer) iSurgeon.surgeon$dispatch("859782976", new Object[]{this})).intValue() : this.accountType;
    }

    public long getLastSyncId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "235446398") ? ((Long) iSurgeon.surgeon$dispatch("235446398", new Object[]{this})).longValue() : this.lastSyncId;
    }

    public int getNamespace() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "43715628") ? ((Integer) iSurgeon.surgeon$dispatch("43715628", new Object[]{this})).intValue() : this.namespace;
    }

    public Map<String, Long> getSyncDataStatusMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1857360292") ? (Map) iSurgeon.surgeon$dispatch("1857360292", new Object[]{this}) : this.syncDataStatusMap;
    }

    public Map<String, List<DataSyncModel>> getSyncDataValuesMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1519544020") ? (Map) iSurgeon.surgeon$dispatch("1519544020", new Object[]{this}) : this.syncDataValuesMap;
    }

    public Map<String, Integer> getSyncRebaseStatusMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1877065090") ? (Map) iSurgeon.surgeon$dispatch("-1877065090", new Object[]{this}) : this.syncRebaseStatusMap;
    }

    public void setAccountId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1593993950")) {
            iSurgeon.surgeon$dispatch("-1593993950", new Object[]{this, str});
        } else {
            this.accountId = str;
        }
    }

    public void setAccountType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1803531978")) {
            iSurgeon.surgeon$dispatch("1803531978", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.accountType = i12;
        }
    }

    public void setLastSyncId(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2063748998")) {
            iSurgeon.surgeon$dispatch("2063748998", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.lastSyncId = j12;
        }
    }

    public void setNamespace(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-476228514")) {
            iSurgeon.surgeon$dispatch("-476228514", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.namespace = i12;
        }
    }

    public void setSyncDataStatusMap(Map<String, Long> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-275898006")) {
            iSurgeon.surgeon$dispatch("-275898006", new Object[]{this, map});
        } else {
            this.syncDataStatusMap = map;
        }
    }

    public void setSyncDataValuesMap(Map<String, List<DataSyncModel>> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2136699450")) {
            iSurgeon.surgeon$dispatch("2136699450", new Object[]{this, map});
        } else {
            this.syncDataValuesMap = map;
        }
    }

    public void setSyncRebaseStatusMap(Map<String, Integer> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2133655856")) {
            iSurgeon.surgeon$dispatch("-2133655856", new Object[]{this, map});
        } else {
            this.syncRebaseStatusMap = map;
        }
    }

    public int size() {
        int size = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "128695888")) {
            return ((Integer) iSurgeon.surgeon$dispatch("128695888", new Object[]{this})).intValue();
        }
        if (this.syncDataStatusMap == null) {
            return 0;
        }
        Iterator<Map.Entry<String, List<DataSyncModel>>> it = this.syncDataValuesMap.entrySet().iterator();
        while (it.hasNext()) {
            size += it.next().getValue().size();
        }
        return size;
    }
}
