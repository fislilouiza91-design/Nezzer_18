package com.taobao.message.ripple.network.officialswitch;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.Env;
import sx1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class OfficialSwitchRequest implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private int actionType;
    private String publicAccountId;
    private boolean status;
    private String API_NAME = "mtop.global.imba.app.buyer.publicaccount.push.switch";
    private String VERSION = "1.0";
    private boolean NEED_ECODE = true;
    private boolean NEED_SESSION = true;
    private String accessKey = Env.getMtopAccessKey();
    private String accessToken = Env.getMtopAccessToken();

    public OfficialSwitchRequest(String str, int i12, boolean z12) {
        this.publicAccountId = str;
        this.actionType = i12;
        this.status = z12;
    }

    public String getAPI_NAME() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-562006821") ? (String) iSurgeon.surgeon$dispatch("-562006821", new Object[]{this}) : this.API_NAME;
    }

    public String getAccessKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1609926874") ? (String) iSurgeon.surgeon$dispatch("-1609926874", new Object[]{this}) : this.accessKey;
    }

    public String getAccessToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1783534272") ? (String) iSurgeon.surgeon$dispatch("1783534272", new Object[]{this}) : this.accessToken;
    }

    public String getVERSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-434159325") ? (String) iSurgeon.surgeon$dispatch("-434159325", new Object[]{this}) : this.VERSION;
    }

    public boolean isNEED_ECODE() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-440431056") ? ((Boolean) iSurgeon.surgeon$dispatch("-440431056", new Object[]{this})).booleanValue() : this.NEED_ECODE;
    }

    public boolean isNEED_SESSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1163063636") ? ((Boolean) iSurgeon.surgeon$dispatch("-1163063636", new Object[]{this})).booleanValue() : this.NEED_SESSION;
    }

    public void setAPI_NAME(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-124670109")) {
            iSurgeon.surgeon$dispatch("-124670109", new Object[]{this, str});
        } else {
            this.API_NAME = str;
        }
    }

    public void setAccessKey(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-333330416")) {
            iSurgeon.surgeon$dispatch("-333330416", new Object[]{this, str});
        } else {
            this.accessKey = str;
        }
    }

    public void setAccessToken(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1450003638")) {
            iSurgeon.surgeon$dispatch("1450003638", new Object[]{this, str});
        } else {
            this.accessToken = str;
        }
    }

    public void setNEED_ECODE(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1055269300")) {
            iSurgeon.surgeon$dispatch("1055269300", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.NEED_ECODE = z12;
        }
    }

    public void setNEED_SESSION(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1481048648")) {
            iSurgeon.surgeon$dispatch("-1481048648", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.NEED_SESSION = z12;
        }
    }

    public void setVERSION(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2104676531")) {
            iSurgeon.surgeon$dispatch("2104676531", new Object[]{this, str});
        } else {
            this.VERSION = str;
        }
    }
}
