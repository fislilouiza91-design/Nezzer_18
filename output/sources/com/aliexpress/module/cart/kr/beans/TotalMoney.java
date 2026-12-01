package com.aliexpress.module.cart.kr.beans;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class TotalMoney implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String cent;
    private String currencyCode;

    public String getCent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1643174491") ? (String) iSurgeon.surgeon$dispatch("-1643174491", new Object[]{this}) : this.cent;
    }

    public String getCurrencyCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "752768155") ? (String) iSurgeon.surgeon$dispatch("752768155", new Object[]{this}) : this.currencyCode;
    }

    public void setCent(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "308441561")) {
            iSurgeon.surgeon$dispatch("308441561", new Object[]{this, str});
        } else {
            this.cent = str;
        }
    }

    public void setCurrencyCode(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2036109917")) {
            iSurgeon.surgeon$dispatch("-2036109917", new Object[]{this, str});
        } else {
            this.currencyCode = str;
        }
    }
}
