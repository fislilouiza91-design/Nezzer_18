package com.aliexpress.module.placeorder.biz.components.shipping_option.data;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class POAmount implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String currency;

    @Nullable
    private String formattedAmount;
    private double value = 0.0d;

    @Nullable
    public String getCurrency() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "597219543") ? (String) iSurgeon.surgeon$dispatch("597219543", new Object[]{this}) : this.currency;
    }

    @Nullable
    public String getFormattedAmount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1743174108") ? (String) iSurgeon.surgeon$dispatch("-1743174108", new Object[]{this}) : this.formattedAmount;
    }

    public double getValue() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "978885965") ? ((Double) iSurgeon.surgeon$dispatch("978885965", new Object[]{this})).doubleValue() : this.value;
    }

    public void setCurrency(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1451608807")) {
            iSurgeon.surgeon$dispatch("1451608807", new Object[]{this, str});
        } else {
            this.currency = str;
        }
    }

    public void setFormattedAmount(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2077990866")) {
            iSurgeon.surgeon$dispatch("2077990866", new Object[]{this, str});
        } else {
            this.formattedAmount = str;
        }
    }

    public void setValue(double d12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1829711667")) {
            iSurgeon.surgeon$dispatch("1829711667", new Object[]{this, Double.valueOf(d12)});
        } else {
            this.value = d12;
        }
    }
}
