package com.aliexpress.traffic.sdk.http;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AEGTMtopRequestModel implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String apiName;
    private String apiVersionStr;
    private boolean needSign;

    public String getApiName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "839896176") ? (String) iSurgeon.surgeon$dispatch("839896176", new Object[]{this}) : this.apiName;
    }

    public String getApiVersionStr() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1563684254") ? (String) iSurgeon.surgeon$dispatch("1563684254", new Object[]{this}) : this.apiVersionStr;
    }

    public boolean isNeedSign() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2025351098") ? ((Boolean) iSurgeon.surgeon$dispatch("-2025351098", new Object[]{this})).booleanValue() : this.needSign;
    }

    public void setApiName(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1349275898")) {
            iSurgeon.surgeon$dispatch("-1349275898", new Object[]{this, str});
        } else {
            this.apiName = str;
        }
    }

    public void setApiVersionStr(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-639092072")) {
            iSurgeon.surgeon$dispatch("-639092072", new Object[]{this, str});
        } else {
            this.apiVersionStr = str;
        }
    }

    public void setNeedSign(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-203401314")) {
            iSurgeon.surgeon$dispatch("-203401314", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.needSign = z12;
        }
    }
}
