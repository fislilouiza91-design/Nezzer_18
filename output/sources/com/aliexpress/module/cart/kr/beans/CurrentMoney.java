package com.aliexpress.module.cart.kr.beans;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class CurrentMoney implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String cent;
    private String currencyCode;

    public String getCent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-471464870") ? (String) iSurgeon.surgeon$dispatch("-471464870", new Object[]{this}) : this.cent;
    }

    public String getCurrencyCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1767485008") ? (String) iSurgeon.surgeon$dispatch("1767485008", new Object[]{this}) : this.currencyCode;
    }

    public void setCent(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2023265852")) {
            iSurgeon.surgeon$dispatch("-2023265852", new Object[]{this, str});
        } else {
            this.cent = str;
        }
    }

    public void setCurrencyCode(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-644658546")) {
            iSurgeon.surgeon$dispatch("-644658546", new Object[]{this, str});
        } else {
            this.currencyCode = str;
        }
    }
}
