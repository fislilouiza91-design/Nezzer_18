package com.alibaba.sky.auth.user.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class PasskeyVerifyAndLoginRequestBean implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = -5005139213050262155L;
    private String authenticatorData;
    private String bizSegment;
    private String clientDataJSON;
    private String credentialId;
    private String identityScene;
    private String identityType;
    public boolean isCreate;
    private String ivToken;
    private String signature;
    private String startSignal;
    private String umidToken;

    public String getAuthenticatorData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-807560502") ? (String) iSurgeon.surgeon$dispatch("-807560502", new Object[]{this}) : this.authenticatorData;
    }

    public String getBizSegment() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1887495401") ? (String) iSurgeon.surgeon$dispatch("1887495401", new Object[]{this}) : this.bizSegment;
    }

    public String getClientDataJSON() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1759329466") ? (String) iSurgeon.surgeon$dispatch("-1759329466", new Object[]{this}) : this.clientDataJSON;
    }

    public String getCredentialId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-653854309") ? (String) iSurgeon.surgeon$dispatch("-653854309", new Object[]{this}) : this.credentialId;
    }

    public String getIdentityScene() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1379459067") ? (String) iSurgeon.surgeon$dispatch("1379459067", new Object[]{this}) : this.identityScene;
    }

    public String getIdentityType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1185171425") ? (String) iSurgeon.surgeon$dispatch("1185171425", new Object[]{this}) : this.identityType;
    }

    public String getIvToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1816448807") ? (String) iSurgeon.surgeon$dispatch("-1816448807", new Object[]{this}) : this.ivToken;
    }

    public String getSignature() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1817289285") ? (String) iSurgeon.surgeon$dispatch("1817289285", new Object[]{this}) : this.signature;
    }

    public String getStartSignal() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "190644663") ? (String) iSurgeon.surgeon$dispatch("190644663", new Object[]{this}) : this.startSignal;
    }

    public String getUmidToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-159063405") ? (String) iSurgeon.surgeon$dispatch("-159063405", new Object[]{this}) : this.umidToken;
    }

    public void setAuthenticatorData(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1746423020")) {
            iSurgeon.surgeon$dispatch("1746423020", new Object[]{this, str});
        } else {
            this.authenticatorData = str;
        }
    }

    public void setBizSegment(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "567899157")) {
            iSurgeon.surgeon$dispatch("567899157", new Object[]{this, str});
        } else {
            this.bizSegment = str;
        }
    }

    public void setClientDataJSON(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2116712616")) {
            iSurgeon.surgeon$dispatch("-2116712616", new Object[]{this, str});
        } else {
            this.clientDataJSON = str;
        }
    }

    public void setCredentialId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1603233955")) {
            iSurgeon.surgeon$dispatch("1603233955", new Object[]{this, str});
        } else {
            this.credentialId = str;
        }
    }

    public void setIdentityScene(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2055105573")) {
            iSurgeon.surgeon$dispatch("-2055105573", new Object[]{this, str});
        } else {
            this.identityScene = str;
        }
    }

    public void setIdentityType(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1516510435")) {
            iSurgeon.surgeon$dispatch("-1516510435", new Object[]{this, str});
        } else {
            this.identityType = str;
        }
    }

    public void setIvToken(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2091591747")) {
            iSurgeon.surgeon$dispatch("-2091591747", new Object[]{this, str});
        } else {
            this.ivToken = str;
        }
    }

    public void setSignature(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1463811887")) {
            iSurgeon.surgeon$dispatch("-1463811887", new Object[]{this, str});
        } else {
            this.signature = str;
        }
    }

    public void setStartSignal(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-684933985")) {
            iSurgeon.surgeon$dispatch("-684933985", new Object[]{this, str});
        } else {
            this.startSignal = str;
        }
    }

    public void setUmidToken(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1693764163")) {
            iSurgeon.surgeon$dispatch("1693764163", new Object[]{this, str});
        } else {
            this.umidToken = str;
        }
    }
}
