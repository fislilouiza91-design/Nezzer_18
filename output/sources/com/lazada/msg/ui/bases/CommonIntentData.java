package com.lazada.msg.ui.bases;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class CommonIntentData implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String accountId;
    private String accountType;
    private Map<String, Object> sessionData;
    private String sessionId;

    public String getAccountId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1151014064") ? (String) iSurgeon.surgeon$dispatch("-1151014064", new Object[]{this}) : this.accountId;
    }

    public String getAccountType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-363735697") ? (String) iSurgeon.surgeon$dispatch("-363735697", new Object[]{this}) : this.accountType;
    }

    public Map<String, Object> getSessionData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1731879795") ? (Map) iSurgeon.surgeon$dispatch("-1731879795", new Object[]{this}) : this.sessionData;
    }

    public String getSessionId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "766492409") ? (String) iSurgeon.surgeon$dispatch("766492409", new Object[]{this}) : this.sessionId;
    }

    public void setAccountId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1008064806")) {
            iSurgeon.surgeon$dispatch("1008064806", new Object[]{this, str});
        } else {
            this.accountId = str;
        }
    }

    public void setAccountType(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-690855961")) {
            iSurgeon.surgeon$dispatch("-690855961", new Object[]{this, str});
        } else {
            this.accountType = str;
        }
    }

    public void setSessionData(Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-638412127")) {
            iSurgeon.surgeon$dispatch("-638412127", new Object[]{this, map});
        } else {
            this.sessionData = map;
        }
    }

    public void setSessionId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "321223325")) {
            iSurgeon.surgeon$dispatch("321223325", new Object[]{this, str});
        } else {
            this.sessionId = str;
        }
    }
}
