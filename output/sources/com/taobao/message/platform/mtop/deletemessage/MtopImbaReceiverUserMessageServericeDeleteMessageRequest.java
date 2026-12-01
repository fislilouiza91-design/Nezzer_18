package com.taobao.message.platform.mtop.deletemessage;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.Env;
import sx1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MtopImbaReceiverUserMessageServericeDeleteMessageRequest implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String API_NAME = "mtop.imba.receiver.userMessageServerice.deleteMessage";
    private String VERSION = "1.0";
    private boolean NEED_ECODE = false;
    private boolean NEED_SESSION = true;
    private String sessionId = null;
    private String accessKey = Env.getMtopAccessKey();
    private String messageIds = null;
    private String accessToken = Env.getMtopAccessToken();

    public String getAPI_NAME() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1537118416") ? (String) iSurgeon.surgeon$dispatch("-1537118416", new Object[]{this}) : this.API_NAME;
    }

    public String getAccessKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1773615247") ? (String) iSurgeon.surgeon$dispatch("-1773615247", new Object[]{this}) : this.accessKey;
    }

    public String getAccessToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-902169525") ? (String) iSurgeon.surgeon$dispatch("-902169525", new Object[]{this}) : this.accessToken;
    }

    public String getMessageIds() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-240022767") ? (String) iSurgeon.surgeon$dispatch("-240022767", new Object[]{this}) : this.messageIds;
    }

    public String getSessionId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1513007207") ? (String) iSurgeon.surgeon$dispatch("1513007207", new Object[]{this}) : this.sessionId;
    }

    public String getVERSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-742709202") ? (String) iSurgeon.surgeon$dispatch("-742709202", new Object[]{this}) : this.VERSION;
    }

    public boolean isNEED_ECODE() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "138531461") ? ((Boolean) iSurgeon.surgeon$dispatch("138531461", new Object[]{this})).booleanValue() : this.NEED_ECODE;
    }

    public boolean isNEED_SESSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1169134017") ? ((Boolean) iSurgeon.surgeon$dispatch("1169134017", new Object[]{this})).booleanValue() : this.NEED_SESSION;
    }

    public void setAPI_NAME(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-288358482")) {
            iSurgeon.surgeon$dispatch("-288358482", new Object[]{this, str});
        } else {
            this.API_NAME = str;
        }
    }

    public void setAccessKey(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1112702683")) {
            iSurgeon.surgeon$dispatch("-1112702683", new Object[]{this, str});
        } else {
            this.accessKey = str;
        }
    }

    public void setAccessToken(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-202435445")) {
            iSurgeon.surgeon$dispatch("-202435445", new Object[]{this, str});
        } else {
            this.accessToken = str;
        }
    }

    public void setMessageIds(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-960654611")) {
            iSurgeon.surgeon$dispatch("-960654611", new Object[]{this, str});
        } else {
            this.messageIds = str;
        }
    }

    public void setNEED_ECODE(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-907500343")) {
            iSurgeon.surgeon$dispatch("-907500343", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.NEED_ECODE = z12;
        }
    }

    public void setNEED_SESSION(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2082934669")) {
            iSurgeon.surgeon$dispatch("2082934669", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.NEED_SESSION = z12;
        }
    }

    public void setSessionId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1988345583")) {
            iSurgeon.surgeon$dispatch("1988345583", new Object[]{this, str});
        } else {
            this.sessionId = str;
        }
    }

    public void setVERSION(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1129564936")) {
            iSurgeon.surgeon$dispatch("1129564936", new Object[]{this, str});
        } else {
            this.VERSION = str;
        }
    }
}
