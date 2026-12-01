package com.aliexpress.module.cart.kr.beans;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class ThresholdMoney implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String cent;
    private String currencyCode;

    public String getCent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1795639436") ? (String) iSurgeon.surgeon$dispatch("1795639436", new Object[]{this}) : this.cent;
    }

    public String getCurrencyCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1649713282") ? (String) iSurgeon.surgeon$dispatch("1649713282", new Object[]{this}) : this.currencyCode;
    }

    public void setCent(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-462509102")) {
            iSurgeon.surgeon$dispatch("-462509102", new Object[]{this, str});
        } else {
            this.cent = str;
        }
    }

    public void setCurrencyCode(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-614756")) {
            iSurgeon.surgeon$dispatch("-614756", new Object[]{this, str});
        } else {
            this.currencyCode = str;
        }
    }
}
