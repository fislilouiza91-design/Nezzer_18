package com.aliexpress.android.placeorder.types.shipping.usshipping;

import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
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
        return InstrumentAPI.support(iSurgeon, "-884781094") ? (String) iSurgeon.surgeon$dispatch("-884781094", new Object[]{this}) : this.currency;
    }

    @Nullable
    public String getFormattedAmount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1062308415") ? (String) iSurgeon.surgeon$dispatch("-1062308415", new Object[]{this}) : this.formattedAmount;
    }

    public double getValue() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "369390544") ? ((Double) iSurgeon.surgeon$dispatch("369390544", new Object[]{this})).doubleValue() : this.value;
    }

    public void setCurrency(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1540737980")) {
            iSurgeon.surgeon$dispatch("-1540737980", new Object[]{this, str});
        } else {
            this.currency = str;
        }
    }

    public void setFormattedAmount(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1709990869")) {
            iSurgeon.surgeon$dispatch("1709990869", new Object[]{this, str});
        } else {
            this.formattedAmount = str;
        }
    }

    public void setValue(double d12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "115222800")) {
            iSurgeon.surgeon$dispatch("115222800", new Object[]{this, Double.valueOf(d12)});
        } else {
            this.value = d12;
        }
    }
}
