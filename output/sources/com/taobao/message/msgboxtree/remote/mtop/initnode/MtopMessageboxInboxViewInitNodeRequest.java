package com.taobao.message.msgboxtree.remote.mtop.initnode;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.Env;
import sx1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MtopMessageboxInboxViewInitNodeRequest implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String API_NAME = "";
    private String VERSION = "1.0";
    private boolean NEED_ECODE = true;
    private boolean NEED_SESSION = true;
    private String accessKey = Env.getMtopAccessKey();
    private long fetchCount = 0;
    private long startTime = 0;
    private String accessToken = Env.getMtopAccessToken();
    private String nodeId = null;
    private String ext = null;

    public String getAPI_NAME() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1081475280") ? (String) iSurgeon.surgeon$dispatch("-1081475280", new Object[]{this}) : this.API_NAME;
    }

    public String getAccessKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-533579919") ? (String) iSurgeon.surgeon$dispatch("-533579919", new Object[]{this}) : this.accessKey;
    }

    public String getAccessToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1065839691") ? (String) iSurgeon.surgeon$dispatch("1065839691", new Object[]{this}) : this.accessToken;
    }

    public String getExt() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-146403209") ? (String) iSurgeon.surgeon$dispatch("-146403209", new Object[]{this}) : this.ext;
    }

    public long getFetchCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1567464863") ? ((Long) iSurgeon.surgeon$dispatch("1567464863", new Object[]{this})).longValue() : this.fetchCount;
    }

    public String getNodeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1621713181") ? (String) iSurgeon.surgeon$dispatch("1621713181", new Object[]{this}) : this.nodeId;
    }

    public long getStartTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1282481009") ? ((Long) iSurgeon.surgeon$dispatch("-1282481009", new Object[]{this})).longValue() : this.startTime;
    }

    public String getVERSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1765840942") ? (String) iSurgeon.surgeon$dispatch("1765840942", new Object[]{this}) : this.VERSION;
    }

    public boolean isNEED_ECODE() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "646603397") ? ((Boolean) iSurgeon.surgeon$dispatch("646603397", new Object[]{this})).booleanValue() : this.NEED_ECODE;
    }

    public boolean isNEED_SESSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-200007231") ? ((Boolean) iSurgeon.surgeon$dispatch("-200007231", new Object[]{this})).booleanValue() : this.NEED_SESSION;
    }

    public void setAPI_NAME(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "951676846")) {
            iSurgeon.surgeon$dispatch("951676846", new Object[]{this, str});
        } else {
            this.API_NAME = str;
        }
    }

    public void setAccessKey(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1326313179")) {
            iSurgeon.surgeon$dispatch("-1326313179", new Object[]{this, str});
        } else {
            this.accessKey = str;
        }
    }

    public void setAccessToken(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "676308107")) {
            iSurgeon.surgeon$dispatch("676308107", new Object[]{this, str});
        } else {
            this.accessToken = str;
        }
    }

    public void setExt(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1175015903")) {
            iSurgeon.surgeon$dispatch("1175015903", new Object[]{this, str});
        } else {
            this.ext = str;
        }
    }

    public void setFetchCount(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "406648453")) {
            iSurgeon.surgeon$dispatch("406648453", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.fetchCount = j12;
        }
    }

    public void setNEED_ECODE(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2018325705")) {
            iSurgeon.surgeon$dispatch("2018325705", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.NEED_ECODE = z12;
        }
    }

    public void setNEED_SESSION(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "598187917")) {
            iSurgeon.surgeon$dispatch("598187917", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.NEED_SESSION = z12;
        }
    }

    public void setNodeId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1633376353")) {
            iSurgeon.surgeon$dispatch("1633376353", new Object[]{this, str});
        } else {
            this.nodeId = str;
        }
    }

    public void setStartTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1361349629")) {
            iSurgeon.surgeon$dispatch("1361349629", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.startTime = j12;
        }
    }

    public void setVERSION(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1585208072")) {
            iSurgeon.surgeon$dispatch("1585208072", new Object[]{this, str});
        } else {
            this.VERSION = str;
        }
    }
}
