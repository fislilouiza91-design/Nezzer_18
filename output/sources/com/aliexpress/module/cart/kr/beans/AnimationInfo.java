package com.aliexpress.module.cart.kr.beans;

import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class AnimationInfo implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private boolean currencyIsFront;

    @Nullable
    private String currencySymbol;

    @Nullable
    private Float digitalEndPrice;

    @Nullable
    private Float digitalStartPrice;

    @Nullable
    public String getCurrencySymbol() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-467653666") ? (String) iSurgeon.surgeon$dispatch("-467653666", new Object[]{this}) : this.currencySymbol;
    }

    @Nullable
    public Float getDigitalEndPrice() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "769344546") ? (Float) iSurgeon.surgeon$dispatch("769344546", new Object[]{this}) : this.digitalEndPrice;
    }

    @Nullable
    public Float getDigitalStartPrice() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1438855639") ? (Float) iSurgeon.surgeon$dispatch("-1438855639", new Object[]{this}) : this.digitalStartPrice;
    }

    public boolean isCurrencyIsFront() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1420515745") ? ((Boolean) iSurgeon.surgeon$dispatch("1420515745", new Object[]{this})).booleanValue() : this.currencyIsFront;
    }

    public void setCurrencyIsFront(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1088504311")) {
            iSurgeon.surgeon$dispatch("1088504311", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.currencyIsFront = z12;
        }
    }

    public void setCurrencySymbol(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-729468480")) {
            iSurgeon.surgeon$dispatch("-729468480", new Object[]{this, str});
        } else {
            this.currencySymbol = str;
        }
    }

    public void setDigitalEndPrice(@Nullable Float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1702902124")) {
            iSurgeon.surgeon$dispatch("-1702902124", new Object[]{this, f12});
        } else {
            this.digitalEndPrice = f12;
        }
    }

    public void setDigitalStartPrice(@Nullable Float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "802648173")) {
            iSurgeon.surgeon$dispatch("802648173", new Object[]{this, f12});
        } else {
            this.digitalStartPrice = f12;
        }
    }
}
