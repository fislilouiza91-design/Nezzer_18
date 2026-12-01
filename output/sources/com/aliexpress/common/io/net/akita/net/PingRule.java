package com.aliexpress.common.io.net.akita.net;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class PingRule implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private List<Map<String, String>> dests;
    private String enable;
    private List<String> hosts;
    private int intervalSec;
    private int timeoutSec;
    private int ttlMax;
    private String type;
    private String uri;

    public List<Map<String, String>> getDests() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1602688900") ? (List) iSurgeon.surgeon$dispatch("1602688900", new Object[]{this}) : this.dests;
    }

    public String getEnable() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1664931501") ? (String) iSurgeon.surgeon$dispatch("1664931501", new Object[]{this}) : this.enable;
    }

    public List<String> getHosts() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-913914178") ? (List) iSurgeon.surgeon$dispatch("-913914178", new Object[]{this}) : this.hosts;
    }

    public int getIntervalSec() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1354706939") ? ((Integer) iSurgeon.surgeon$dispatch("1354706939", new Object[]{this})).intValue() : this.intervalSec;
    }

    public int getTimeoutSec() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-918167303") ? ((Integer) iSurgeon.surgeon$dispatch("-918167303", new Object[]{this})).intValue() : this.timeoutSec;
    }

    public int getTtlMax() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "940647377") ? ((Integer) iSurgeon.surgeon$dispatch("940647377", new Object[]{this})).intValue() : this.ttlMax;
    }

    public String getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1415091548") ? (String) iSurgeon.surgeon$dispatch("-1415091548", new Object[]{this}) : this.type;
    }

    public String getUri() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "353169080") ? (String) iSurgeon.surgeon$dispatch("353169080", new Object[]{this}) : this.uri;
    }

    public void setDests(List<Map<String, String>> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "467843168")) {
            iSurgeon.surgeon$dispatch("467843168", new Object[]{this, list});
        } else {
            this.dests = list;
        }
    }

    public void setEnable(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1321823023")) {
            iSurgeon.surgeon$dispatch("-1321823023", new Object[]{this, str});
        } else {
            this.enable = str;
        }
    }

    public void setHosts(List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-237440922")) {
            iSurgeon.surgeon$dispatch("-237440922", new Object[]{this, list});
        } else {
            this.hosts = list;
        }
    }

    public void setIntervalSec(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-33694353")) {
            iSurgeon.surgeon$dispatch("-33694353", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.intervalSec = i12;
        }
    }

    public void setTimeoutSec(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "661461705")) {
            iSurgeon.surgeon$dispatch("661461705", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.timeoutSec = i12;
        }
    }

    public void setTtlMax(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-130541327")) {
            iSurgeon.surgeon$dispatch("-130541327", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.ttlMax = i12;
        }
    }

    public void setType(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1210921798")) {
            iSurgeon.surgeon$dispatch("-1210921798", new Object[]{this, str});
        } else {
            this.type = str;
        }
    }

    public void setUri(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-518112322")) {
            iSurgeon.surgeon$dispatch("-518112322", new Object[]{this, str});
        } else {
            this.uri = str;
        }
    }
}
