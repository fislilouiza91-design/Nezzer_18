package com.aliexpress.module.product.service.pojo.promotion;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class SupplementaryList implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String color;
    private String type;
    private String value;

    public String getColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "706927948") ? (String) iSurgeon.surgeon$dispatch("706927948", new Object[]{this}) : this.color;
    }

    public String getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-602298201") ? (String) iSurgeon.surgeon$dispatch("-602298201", new Object[]{this}) : this.type;
    }

    public String getValue() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1258247078") ? (String) iSurgeon.surgeon$dispatch("-1258247078", new Object[]{this}) : this.value;
    }

    public void setColor(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1363669846")) {
            iSurgeon.surgeon$dispatch("-1363669846", new Object[]{this, str});
        } else {
            this.color = str;
        }
    }

    public void setType(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1784131817")) {
            iSurgeon.surgeon$dispatch("-1784131817", new Object[]{this, str});
        } else {
            this.type = str;
        }
    }

    public void setValue(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2140413788")) {
            iSurgeon.surgeon$dispatch("2140413788", new Object[]{this, str});
        } else {
            this.value = str;
        }
    }
}
