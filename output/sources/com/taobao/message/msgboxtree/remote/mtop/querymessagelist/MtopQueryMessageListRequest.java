package com.taobao.message.msgboxtree.remote.mtop.querymessagelist;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.Env;
import sx1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MtopQueryMessageListRequest implements a {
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
        return InstrumentAPI.support(iSurgeon, "-186927875") ? (String) iSurgeon.surgeon$dispatch("-186927875", new Object[]{this}) : this.API_NAME;
    }

    public String getAccessKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1427585860") ? (String) iSurgeon.surgeon$dispatch("1427585860", new Object[]{this}) : this.accessKey;
    }

    public String getAccessToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "255510366") ? (String) iSurgeon.surgeon$dispatch("255510366", new Object[]{this}) : this.accessToken;
    }

    public int getAccountType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1845627869") ? ((Integer) iSurgeon.surgeon$dispatch("-1845627869", new Object[]{this})).intValue() : this.accountType;
    }

    public long getFetchCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "662873970") ? ((Long) iSurgeon.surgeon$dispatch("662873970", new Object[]{this})).longValue() : this.fetchCount;
    }

    public String getNodeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1452811818") ? (String) iSurgeon.surgeon$dispatch("1452811818", new Object[]{this}) : this.nodeId;
    }

    public String getSessionViewId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1133297471") ? (String) iSurgeon.surgeon$dispatch("1133297471", new Object[]{this}) : this.sessionViewId;
    }

    public long getStartTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-896019364") ? ((Long) iSurgeon.surgeon$dispatch("-896019364", new Object[]{this})).longValue() : this.startTime;
    }

    public String getVERSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "824865985") ? (String) iSurgeon.surgeon$dispatch("824865985", new Object[]{this}) : this.VERSION;
    }

    public boolean isNEED_ECODE() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1033065042") ? ((Boolean) iSurgeon.surgeon$dispatch("1033065042", new Object[]{this})).booleanValue() : this.NEED_ECODE;
    }

    public boolean isNEED_SESSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1822446158") ? ((Boolean) iSurgeon.surgeon$dispatch("1822446158", new Object[]{this})).booleanValue() : this.NEED_SESSION;
    }

    public void setAPI_NAME(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1382124671")) {
            iSurgeon.surgeon$dispatch("-1382124671", new Object[]{this, str});
        } else {
            this.API_NAME = str;
        }
    }

    public void setAccessKey(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-659716174")) {
            iSurgeon.surgeon$dispatch("-659716174", new Object[]{this, str});
        } else {
            this.accessKey = str;
        }
    }

    public void setAccessToken(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1325902808")) {
            iSurgeon.surgeon$dispatch("1325902808", new Object[]{this, str});
        } else {
            this.accessToken = str;
        }
    }

    public void setAccountType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-459825593")) {
            iSurgeon.surgeon$dispatch("-459825593", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.accountType = i12;
        }
    }

    public void setFetchCount(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1865865454")) {
            iSurgeon.surgeon$dispatch("-1865865454", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.fetchCount = j12;
        }
    }

    public void setNEED_ECODE(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-254188202")) {
            iSurgeon.surgeon$dispatch("-254188202", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.NEED_ECODE = z12;
        }
    }

    public void setNEED_SESSION(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1444290342")) {
            iSurgeon.surgeon$dispatch("-1444290342", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.NEED_SESSION = z12;
        }
    }

    public void setNodeId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "692401396")) {
            iSurgeon.surgeon$dispatch("692401396", new Object[]{this, str});
        } else {
            this.nodeId = str;
        }
    }

    public void setSessionViewId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1096180457")) {
            iSurgeon.surgeon$dispatch("-1096180457", new Object[]{this, str});
        } else {
            this.sessionViewId = str;
        }
    }

    public void setStartTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "456758736")) {
            iSurgeon.surgeon$dispatch("456758736", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.startTime = j12;
        }
    }

    public void setVERSION(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1815211819")) {
            iSurgeon.surgeon$dispatch("-1815211819", new Object[]{this, str});
        } else {
            this.VERSION = str;
        }
    }
}
