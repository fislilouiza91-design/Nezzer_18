package com.alibaba.sky.auth.user.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class PasskeyCreateNativeRequestForLoginBean implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 7226449042991919596L;
    private List<?> allowCredentials;
    private String challenge;
    private String rpId;
    private int timeout;
    private String userVerification;

    public List<?> getAllowCredentials() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "216341931") ? (List) iSurgeon.surgeon$dispatch("216341931", new Object[]{this}) : this.allowCredentials;
    }

    public String getChallenge() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "832881832") ? (String) iSurgeon.surgeon$dispatch("832881832", new Object[]{this}) : this.challenge;
    }

    public String getRpId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-71155446") ? (String) iSurgeon.surgeon$dispatch("-71155446", new Object[]{this}) : this.rpId;
    }

    public int getTimeout() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1921359533") ? ((Integer) iSurgeon.surgeon$dispatch("1921359533", new Object[]{this})).intValue() : this.timeout;
    }

    public String getUserVerification() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1754840343") ? (String) iSurgeon.surgeon$dispatch("1754840343", new Object[]{this}) : this.userVerification;
    }

    public void setAllowCredentials(List<?> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-94894719")) {
            iSurgeon.surgeon$dispatch("-94894719", new Object[]{this, list});
        } else {
            this.allowCredentials = list;
        }
    }

    public void setChallenge(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1915671858")) {
            iSurgeon.surgeon$dispatch("-1915671858", new Object[]{this, str});
        } else {
            this.challenge = str;
        }
    }

    public void setRpId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1796391700")) {
            iSurgeon.surgeon$dispatch("1796391700", new Object[]{this, str});
        } else {
            this.rpId = str;
        }
    }

    public void setTimeout(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1955864317")) {
            iSurgeon.surgeon$dispatch("1955864317", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.timeout = i12;
        }
    }

    public void setUserVerification(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1688648359")) {
            iSurgeon.surgeon$dispatch("1688648359", new Object[]{this, str});
        } else {
            this.userVerification = str;
        }
    }
}
