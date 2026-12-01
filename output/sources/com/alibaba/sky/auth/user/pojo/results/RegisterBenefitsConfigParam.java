package com.alibaba.sky.auth.user.pojo.results;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class RegisterBenefitsConfigParam implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 6229989410780756399L;
    private String bizCode;
    private String countryCode;
    private String isNeedLanding;

    public RegisterBenefitsConfigParam(String str, String str2, String str3) {
        this.isNeedLanding = str;
        this.bizCode = str2;
        this.countryCode = str3;
    }

    public String getBizCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1368412455") ? (String) iSurgeon.surgeon$dispatch("-1368412455", new Object[]{this}) : this.bizCode;
    }

    public String getCountryCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-237139620") ? (String) iSurgeon.surgeon$dispatch("-237139620", new Object[]{this}) : this.countryCode;
    }

    public String getIsNeedLanding() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1760111024") ? (String) iSurgeon.surgeon$dispatch("-1760111024", new Object[]{this}) : this.isNeedLanding;
    }

    public void setBizCode(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1087366723")) {
            iSurgeon.surgeon$dispatch("-1087366723", new Object[]{this, str});
        } else {
            this.bizCode = str;
        }
    }

    public void setCountryCode(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1061344870")) {
            iSurgeon.surgeon$dispatch("-1061344870", new Object[]{this, str});
        } else {
            this.countryCode = str;
        }
    }

    public void setIsNeedLanding(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-597530586")) {
            iSurgeon.surgeon$dispatch("-597530586", new Object[]{this, str});
        } else {
            this.isNeedLanding = str;
        }
    }
}
