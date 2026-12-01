package com.taobao.message.msgboxtree.remote.mtop.querynodelist;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.Env;
import sx1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MtopMessageboxInboxViewServiceQueryNodeListRequest implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String sessionViewId;
    private String API_NAME = "";
    private String VERSION = "1.0";
    private boolean NEED_ECODE = false;
    private boolean NEED_SESSION = true;
    private String accessKey = Env.getMtopAccessKey();
    private long fetchCount = 0;
    private long startTime = 0;
    private String accessToken = Env.getMtopAccessToken();
    private String nodeId = null;
    private int accountType = 2;

    public String getAPI_NAME() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "27951603") ? (String) iSurgeon.surgeon$dispatch("27951603", new Object[]{this}) : this.API_NAME;
    }

    public String getAccessKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-501084914") ? (String) iSurgeon.surgeon$dispatch("-501084914", new Object[]{this}) : this.accessKey;
    }

    public String getAccessToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2066198872") ? (String) iSurgeon.surgeon$dispatch("-2066198872", new Object[]{this}) : this.accessToken;
    }

    public int getAccountType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "243730329") ? ((Integer) iSurgeon.surgeon$dispatch("243730329", new Object[]{this})).intValue() : this.accountType;
    }

    public long getFetchCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-932295364") ? ((Long) iSurgeon.surgeon$dispatch("-932295364", new Object[]{this})).longValue() : this.fetchCount;
    }

    public String getNodeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-142493536") ? (String) iSurgeon.surgeon$dispatch("-142493536", new Object[]{this}) : this.nodeId;
    }

    public String getSessionViewId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-941253623") ? (String) iSurgeon.surgeon$dispatch("-941253623", new Object[]{this}) : this.sessionViewId;
    }

    public long getStartTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "437996882") ? ((Long) iSurgeon.surgeon$dispatch("437996882", new Object[]{this})).longValue() : this.startTime;
    }

    public String getVERSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1384959733") ? (String) iSurgeon.surgeon$dispatch("-1384959733", new Object[]{this}) : this.VERSION;
    }

    public boolean isNEED_ECODE() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1927886008") ? ((Boolean) iSurgeon.surgeon$dispatch("-1927886008", new Object[]{this})).booleanValue() : this.NEED_ECODE;
    }

    public boolean isNEED_SESSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-383162940") ? ((Boolean) iSurgeon.surgeon$dispatch("-383162940", new Object[]{this})).booleanValue() : this.NEED_SESSION;
    }

    public void setAPI_NAME(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "984171851")) {
            iSurgeon.surgeon$dispatch("984171851", new Object[]{this, str});
        } else {
            this.API_NAME = str;
        }
    }

    public void setAccessKey(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-318968024")) {
            iSurgeon.surgeon$dispatch("-318968024", new Object[]{this, str});
        } else {
            this.accessKey = str;
        }
    }

    public void setAccessToken(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1927606834")) {
            iSurgeon.surgeon$dispatch("-1927606834", new Object[]{this, str});
        } else {
            this.accessToken = str;
        }
    }

    public void setAccountType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-114230895")) {
            iSurgeon.surgeon$dispatch("-114230895", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.accountType = i12;
        }
    }

    public void setFetchCount(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "223492744")) {
            iSurgeon.surgeon$dispatch("223492744", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.fetchCount = j12;
        }
    }

    public void setNEED_ECODE(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1835169996")) {
            iSurgeon.surgeon$dispatch("1835169996", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.NEED_ECODE = z12;
        }
    }

    public void setNEED_SESSION(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "679210704")) {
            iSurgeon.surgeon$dispatch("679210704", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.NEED_SESSION = z12;
        }
    }

    public void setNodeId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1517424322")) {
            iSurgeon.surgeon$dispatch("-1517424322", new Object[]{this, str});
        } else {
            this.nodeId = str;
        }
    }

    public void setSessionViewId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-982754931")) {
            iSurgeon.surgeon$dispatch("-982754931", new Object[]{this, str});
        } else {
            this.sessionViewId = str;
        }
    }

    public void setStartTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1138410598")) {
            iSurgeon.surgeon$dispatch("-1138410598", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.startTime = j12;
        }
    }

    public void setVERSION(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1600332341")) {
            iSurgeon.surgeon$dispatch("-1600332341", new Object[]{this, str});
        } else {
            this.VERSION = str;
        }
    }
}
