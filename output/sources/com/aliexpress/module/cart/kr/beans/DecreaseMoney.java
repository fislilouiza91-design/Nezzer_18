package com.aliexpress.module.cart.kr.beans;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class DecreaseMoney implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String cent;
    private String currencyCode;

    public String getCent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-490716915") ? (String) iSurgeon.surgeon$dispatch("-490716915", new Object[]{this}) : this.cent;
    }

    public String getCurrencyCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1542354941") ? (String) iSurgeon.surgeon$dispatch("-1542354941", new Object[]{this}) : this.currencyCode;
    }

    public void setCent(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1674888049")) {
            iSurgeon.surgeon$dispatch("1674888049", new Object[]{this, str});
        } else {
            this.cent = str;
        }
    }

    public void setCurrencyCode(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-170481861")) {
            iSurgeon.surgeon$dispatch("-170481861", new Object[]{this, str});
        } else {
            this.currencyCode = str;
        }
    }
}
