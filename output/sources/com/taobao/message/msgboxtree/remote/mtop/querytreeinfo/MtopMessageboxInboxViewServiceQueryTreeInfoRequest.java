package com.taobao.message.msgboxtree.remote.mtop.querytreeinfo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.Env;
import sx1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MtopMessageboxInboxViewServiceQueryTreeInfoRequest implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String API_NAME;
    private String VERSION = "1.0";
    private boolean NEED_ECODE = false;
    private boolean NEED_SESSION = true;
    private String accessKey = Env.getMtopAccessKey();
    private String accessToken = Env.getMtopAccessToken();

    public String getAPI_NAME() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-290910389") ? (String) iSurgeon.surgeon$dispatch("-290910389", new Object[]{this}) : this.API_NAME;
    }

    public String getAccessKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1795872074") ? (String) iSurgeon.surgeon$dispatch("-1795872074", new Object[]{this}) : this.accessKey;
    }

    public String getAccessToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-816143792") ? (String) iSurgeon.surgeon$dispatch("-816143792", new Object[]{this}) : this.accessToken;
    }

    public String getVERSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1514248371") ? (String) iSurgeon.surgeon$dispatch("1514248371", new Object[]{this}) : this.VERSION;
    }

    public boolean isNEED_ECODE() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "768280736") ? ((Boolean) iSurgeon.surgeon$dispatch("768280736", new Object[]{this})).booleanValue() : this.NEED_ECODE;
    }

    public boolean isNEED_SESSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "767798556") ? ((Boolean) iSurgeon.surgeon$dispatch("767798556", new Object[]{this})).booleanValue() : this.NEED_SESSION;
    }

    public void setAPI_NAME(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-310615309")) {
            iSurgeon.surgeon$dispatch("-310615309", new Object[]{this, str});
        } else {
            this.API_NAME = str;
        }
    }

    public void setAccessKey(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1802664320")) {
            iSurgeon.surgeon$dispatch("-1802664320", new Object[]{this, str});
        } else {
            this.accessKey = str;
        }
    }

    public void setAccessToken(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1830605018")) {
            iSurgeon.surgeon$dispatch("-1830605018", new Object[]{this, str});
        } else {
            this.accessToken = str;
        }
    }

    public void setNEED_ECODE(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1308835804")) {
            iSurgeon.surgeon$dispatch("-1308835804", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.NEED_ECODE = z12;
        }
    }

    public void setNEED_SESSION(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1348354008")) {
            iSurgeon.surgeon$dispatch("-1348354008", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.NEED_SESSION = z12;
        }
    }

    public void setVERSION(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1919194333")) {
            iSurgeon.surgeon$dispatch("-1919194333", new Object[]{this, str});
        } else {
            this.VERSION = str;
        }
    }
}
