package com.taobao.message.msgboxtree.remote.mtop.querySessionList;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.Env;
import sx1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MtopMessageboxInboxViewQuerySessionListRequest implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String API_NAME = "";
    private String VERSION = "1.0";
    private boolean NEED_ECODE = true;
    private boolean NEED_SESSION = true;
    private String accessKey = Env.getMtopAccessKey();
    private int fetchCount = 0;
    private long startTime = 0;
    private long sessionVersion = 0;
    private String sortBy = "version";
    private String accessToken = Env.getMtopAccessToken();
    private int accountType = 0;
    private String fromSessionList = "";

    public String getAPI_NAME() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2143861564") ? (String) iSurgeon.surgeon$dispatch("-2143861564", new Object[]{this}) : this.API_NAME;
    }

    public String getAccessKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "892183645") ? (String) iSurgeon.surgeon$dispatch("892183645", new Object[]{this}) : this.accessKey;
    }

    public String getAccessToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1130057271") ? (String) iSurgeon.surgeon$dispatch("1130057271", new Object[]{this}) : this.accessToken;
    }

    public int getAccountType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-396387286") ? ((Integer) iSurgeon.surgeon$dispatch("-396387286", new Object[]{this})).intValue() : this.accountType;
    }

    public int getFetchCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1540907658") ? ((Integer) iSurgeon.surgeon$dispatch("1540907658", new Object[]{this})).intValue() : this.fetchCount;
    }

    public String getFromSessionList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-822601332") ? (String) iSurgeon.surgeon$dispatch("-822601332", new Object[]{this}) : this.fromSessionList;
    }

    public long getSessionVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-115544834") ? ((Long) iSurgeon.surgeon$dispatch("-115544834", new Object[]{this})).longValue() : this.sessionVersion;
    }

    public String getSortBy() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "712208265") ? (String) iSurgeon.surgeon$dispatch("712208265", new Object[]{this}) : this.sortBy;
    }

    public long getStartTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1283337693") ? ((Long) iSurgeon.surgeon$dispatch("-1283337693", new Object[]{this})).longValue() : this.startTime;
    }

    public String getVERSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1177923558") ? (String) iSurgeon.surgeon$dispatch("-1177923558", new Object[]{this}) : this.VERSION;
    }

    public boolean isNEED_ECODE() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "645746713") ? ((Boolean) iSurgeon.surgeon$dispatch("645746713", new Object[]{this})).booleanValue() : this.NEED_ECODE;
    }

    public boolean isNEED_SESSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1023280555") ? ((Boolean) iSurgeon.surgeon$dispatch("-1023280555", new Object[]{this})).booleanValue() : this.NEED_SESSION;
    }

    public void setAPI_NAME(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1917526886")) {
            iSurgeon.surgeon$dispatch("-1917526886", new Object[]{this, str});
        } else {
            this.API_NAME = str;
        }
    }

    public void setAccessKey(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-77315655")) {
            iSurgeon.surgeon$dispatch("-77315655", new Object[]{this, str});
        } else {
            this.accessKey = str;
        }
    }

    public void setAccountType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1516959520")) {
            iSurgeon.surgeon$dispatch("1516959520", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.accountType = i12;
        }
    }

    public void setFetchCount(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-416625832")) {
            iSurgeon.surgeon$dispatch("-416625832", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.fetchCount = i12;
        }
    }

    public void setFromSessionList(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "550975850")) {
            iSurgeon.surgeon$dispatch("550975850", new Object[]{this, str});
        } else {
            this.fromSessionList = str;
        }
    }

    public void setNEED_ECODE(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1195052381")) {
            iSurgeon.surgeon$dispatch("1195052381", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.NEED_ECODE = z12;
        }
    }

    public void setNEED_SESSION(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-293493983")) {
            iSurgeon.surgeon$dispatch("-293493983", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.NEED_SESSION = z12;
        }
    }

    public void setSessionVersion(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1045648122")) {
            iSurgeon.surgeon$dispatch("-1045648122", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.sessionVersion = j12;
        }
    }

    public void setSortBy(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-791472267")) {
            iSurgeon.surgeon$dispatch("-791472267", new Object[]{this, str});
        } else {
            this.sortBy = str;
        }
    }

    public void setStartTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1334792425")) {
            iSurgeon.surgeon$dispatch("1334792425", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.startTime = j12;
        }
    }

    public void setVERSION(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "522821788")) {
            iSurgeon.surgeon$dispatch("522821788", new Object[]{this, str});
        } else {
            this.VERSION = str;
        }
    }
}
