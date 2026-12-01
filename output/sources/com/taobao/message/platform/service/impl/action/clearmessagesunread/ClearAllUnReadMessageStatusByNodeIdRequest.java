package com.taobao.message.platform.service.impl.action.clearmessagesunread;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.Env;
import sx1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ClearAllUnReadMessageStatusByNodeIdRequest implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String nodeId;
    private String API_NAME = "mtop.messagebox.app.buyer.inboxView.markNodeMessageRead";
    private String VERSION = "1.0";
    private boolean NEED_ECODE = true;
    private boolean NEED_SESSION = true;
    private String accessKey = Env.getMtopAccessKey();
    private String accessToken = Env.getMtopAccessToken();

    public String getAPI_NAME() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "216036625") ? (String) iSurgeon.surgeon$dispatch("216036625", new Object[]{this}) : this.API_NAME;
    }

    public String getAccessKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1034583472") ? (String) iSurgeon.surgeon$dispatch("1034583472", new Object[]{this}) : this.accessKey;
    }

    public String getAccessToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "537337546") ? (String) iSurgeon.surgeon$dispatch("537337546", new Object[]{this}) : this.accessToken;
    }

    public String getNodeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "523623230") ? (String) iSurgeon.surgeon$dispatch("523623230", new Object[]{this}) : this.nodeId;
    }

    public String getVERSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2084790829") ? (String) iSurgeon.surgeon$dispatch("2084790829", new Object[]{this}) : this.VERSION;
    }

    public boolean isNEED_ECODE() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "69384806") ? ((Boolean) iSurgeon.surgeon$dispatch("69384806", new Object[]{this})).booleanValue() : this.NEED_ECODE;
    }

    public boolean isNEED_SESSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-856291998") ? ((Boolean) iSurgeon.surgeon$dispatch("-856291998", new Object[]{this})).booleanValue() : this.NEED_SESSION;
    }

    public void setAPI_NAME(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1775127059")) {
            iSurgeon.surgeon$dispatch("-1775127059", new Object[]{this, str});
        } else {
            this.API_NAME = str;
        }
    }

    public void setAccessKey(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "42111686")) {
            iSurgeon.surgeon$dispatch("42111686", new Object[]{this, str});
        } else {
            this.accessKey = str;
        }
    }

    public void setAccessToken(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1472610796")) {
            iSurgeon.surgeon$dispatch("1472610796", new Object[]{this, str});
        } else {
            this.accessToken = str;
        }
    }

    public void setNEED_ECODE(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1362040938")) {
            iSurgeon.surgeon$dispatch("1362040938", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.NEED_ECODE = z12;
        }
    }

    public void setNEED_SESSION(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1268719342")) {
            iSurgeon.surgeon$dispatch("1268719342", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.NEED_SESSION = z12;
        }
    }

    public void setNodeId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1952326240")) {
            iSurgeon.surgeon$dispatch("1952326240", new Object[]{this, str});
        } else {
            this.nodeId = str;
        }
    }

    public void setVERSION(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1412247319")) {
            iSurgeon.surgeon$dispatch("-1412247319", new Object[]{this, str});
        } else {
            this.VERSION = str;
        }
    }
}
