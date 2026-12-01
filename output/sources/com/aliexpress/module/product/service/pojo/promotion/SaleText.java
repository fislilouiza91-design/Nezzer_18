package com.aliexpress.module.product.service.pojo.promotion;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class SaleText implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String color;
    private String type;
    private String value;

    public String getColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "953008871") ? (String) iSurgeon.surgeon$dispatch("953008871", new Object[]{this}) : this.color;
    }

    public String getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1979833428") ? (String) iSurgeon.surgeon$dispatch("-1979833428", new Object[]{this}) : this.type;
    }

    public String getValue() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1012166155") ? (String) iSurgeon.surgeon$dispatch("-1012166155", new Object[]{this}) : this.value;
    }

    public void setColor(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1969871471")) {
            iSurgeon.surgeon$dispatch("1969871471", new Object[]{this, str});
        } else {
            this.color = str;
        }
    }

    public void setType(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1538050894")) {
            iSurgeon.surgeon$dispatch("-1538050894", new Object[]{this, str});
        } else {
            this.type = str;
        }
    }

    public void setValue(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1178987809")) {
            iSurgeon.surgeon$dispatch("1178987809", new Object[]{this, str});
        } else {
            this.value = str;
        }
    }
}
