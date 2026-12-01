package com.aliexpress.android.moduleaisku.data.model.promotionbanner;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AISkuSupplementaryList implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String color;
    private String type;
    private String value;

    public String getColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1175572950") ? (String) iSurgeon.surgeon$dispatch("1175572950", new Object[]{this}) : this.color;
    }

    public String getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "798292701") ? (String) iSurgeon.surgeon$dispatch("798292701", new Object[]{this}) : this.type;
    }

    public String getValue() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-789602076") ? (String) iSurgeon.surgeon$dispatch("-789602076", new Object[]{this}) : this.value;
    }

    public void setColor(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "279423328")) {
            iSurgeon.surgeon$dispatch("279423328", new Object[]{this, str});
        } else {
            this.color = str;
        }
    }

    public void setType(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1315486815")) {
            iSurgeon.surgeon$dispatch("-1315486815", new Object[]{this, str});
        } else {
            this.type = str;
        }
    }

    public void setValue(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-511460334")) {
            iSurgeon.surgeon$dispatch("-511460334", new Object[]{this, str});
        } else {
            this.value = str;
        }
    }
}
