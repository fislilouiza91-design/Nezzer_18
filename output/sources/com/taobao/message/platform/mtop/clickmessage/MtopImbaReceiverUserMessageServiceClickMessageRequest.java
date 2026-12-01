package com.taobao.message.platform.mtop.clickmessage;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.Env;
import sx1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MtopImbaReceiverUserMessageServiceClickMessageRequest implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String API_NAME = "mtop.imba.receiver.userMessageService.clickMessage";
    private String VERSION = "1.0";
    private boolean NEED_ECODE = true;
    private boolean NEED_SESSION = true;
    private String sessionId = null;
    private String accessKey = Env.getMtopAccessKey();
    private String messageIds = null;
    private String accessToken = Env.getMtopAccessToken();

    public String getAPI_NAME() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-578996211") ? (String) iSurgeon.surgeon$dispatch("-578996211", new Object[]{this}) : this.API_NAME;
    }

    public String getAccessKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2136597964") ? (String) iSurgeon.surgeon$dispatch("-2136597964", new Object[]{this}) : this.accessKey;
    }

    public String getAccessToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1836209586") ? (String) iSurgeon.surgeon$dispatch("-1836209586", new Object[]{this}) : this.accessToken;
    }

    public String getMessageIds() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1392414894") ? (String) iSurgeon.surgeon$dispatch("1392414894", new Object[]{this}) : this.messageIds;
    }

    public String getSessionId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1150024490") ? (String) iSurgeon.surgeon$dispatch("1150024490", new Object[]{this}) : this.sessionId;
    }

    public String getVERSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1681633359") ? (String) iSurgeon.surgeon$dispatch("-1681633359", new Object[]{this}) : this.VERSION;
    }

    public boolean isNEED_ECODE() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1698493794") ? ((Boolean) iSurgeon.surgeon$dispatch("1698493794", new Object[]{this})).booleanValue() : this.NEED_ECODE;
    }

    public boolean isNEED_SESSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1349349726") ? ((Boolean) iSurgeon.surgeon$dispatch("1349349726", new Object[]{this})).booleanValue() : this.NEED_SESSION;
    }

    public void setAPI_NAME(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-651341199")) {
            iSurgeon.surgeon$dispatch("-651341199", new Object[]{this, str});
        } else {
            this.API_NAME = str;
        }
    }

    public void setAccessKey(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "519734978")) {
            iSurgeon.surgeon$dispatch("519734978", new Object[]{this, str});
        } else {
            this.accessKey = str;
        }
    }

    public void setAccessToken(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "907093736")) {
            iSurgeon.surgeon$dispatch("907093736", new Object[]{this, str});
        } else {
            this.accessToken = str;
        }
    }

    public void setMessageIds(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1894694672")) {
            iSurgeon.surgeon$dispatch("-1894694672", new Object[]{this, str});
        } else {
            this.messageIds = str;
        }
    }

    public void setNEED_ECODE(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-727284634")) {
            iSurgeon.surgeon$dispatch("-727284634", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.NEED_ECODE = z12;
        }
    }

    public void setNEED_SESSION(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-823428118")) {
            iSurgeon.surgeon$dispatch("-823428118", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.NEED_SESSION = z12;
        }
    }

    public void setSessionId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-674184052")) {
            iSurgeon.surgeon$dispatch("-674184052", new Object[]{this, str});
        } else {
            this.sessionId = str;
        }
    }

    public void setVERSION(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2087687141")) {
            iSurgeon.surgeon$dispatch("2087687141", new Object[]{this, str});
        } else {
            this.VERSION = str;
        }
    }
}
