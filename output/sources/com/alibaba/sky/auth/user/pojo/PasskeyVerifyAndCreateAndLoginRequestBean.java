package com.alibaba.sky.auth.user.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class PasskeyVerifyAndCreateAndLoginRequestBean extends PasskeyRegisterRequestBean implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = -5005139213050262155L;
    private String bizSegment;
    private String identityScene;
    private String identityType;
    private boolean isCreate;
    private String ivToken;
    private String startSignal;
    private String umidToken;

    public String getBizSegment() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-212894352") ? (String) iSurgeon.surgeon$dispatch("-212894352", new Object[]{this}) : this.bizSegment;
    }

    public String getIdentityScene() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2046862868") ? (String) iSurgeon.surgeon$dispatch("2046862868", new Object[]{this}) : this.identityScene;
    }

    public String getIdentityType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1345247912") ? (String) iSurgeon.surgeon$dispatch("1345247912", new Object[]{this}) : this.identityType;
    }

    public String getIvToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2047623758") ? (String) iSurgeon.surgeon$dispatch("-2047623758", new Object[]{this}) : this.ivToken;
    }

    public String getStartSignal() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-496928240") ? (String) iSurgeon.surgeon$dispatch("-496928240", new Object[]{this}) : this.startSignal;
    }

    public String getUmidToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1020108076") ? (String) iSurgeon.surgeon$dispatch("1020108076", new Object[]{this}) : this.umidToken;
    }

    public boolean isCreate() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1073392706") ? ((Boolean) iSurgeon.surgeon$dispatch("1073392706", new Object[]{this})).booleanValue() : this.isCreate;
    }

    public void setBizSegment(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-119673746")) {
            iSurgeon.surgeon$dispatch("-119673746", new Object[]{this, str});
        } else {
            this.bizSegment = str;
        }
    }

    public void setCreate(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "244193420")) {
            iSurgeon.surgeon$dispatch("244193420", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.isCreate = z12;
        }
    }

    public void setIdentityScene(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1454543074")) {
            iSurgeon.surgeon$dispatch("1454543074", new Object[]{this, str});
        } else {
            this.identityScene = str;
        }
    }

    public void setIdentityType(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-849106634")) {
            iSurgeon.surgeon$dispatch("-849106634", new Object[]{this, str});
        } else {
            this.identityType = str;
        }
    }

    public void setIvToken(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-668080636")) {
            iSurgeon.surgeon$dispatch("-668080636", new Object[]{this, str});
        } else {
            this.ivToken = str;
        }
    }

    public void setStartSignal(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-524857498")) {
            iSurgeon.surgeon$dispatch("-524857498", new Object[]{this, str});
        } else {
            this.startSignal = str;
        }
    }

    public void setUmidToken(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-406625590")) {
            iSurgeon.surgeon$dispatch("-406625590", new Object[]{this, str});
        } else {
            this.umidToken = str;
        }
    }
}
