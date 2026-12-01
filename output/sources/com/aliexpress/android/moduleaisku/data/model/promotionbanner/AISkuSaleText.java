package com.aliexpress.android.moduleaisku.data.model.promotionbanner;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AISkuSaleText implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String color;
    private String type;
    private String value;

    public String getColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1682025245") ? (String) iSurgeon.surgeon$dispatch("1682025245", new Object[]{this}) : this.color;
    }

    public String getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1125032778") ? (String) iSurgeon.surgeon$dispatch("-1125032778", new Object[]{this}) : this.type;
    }

    public String getValue() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-283149781") ? (String) iSurgeon.surgeon$dispatch("-283149781", new Object[]{this}) : this.value;
    }

    public void setColor(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1200424711")) {
            iSurgeon.surgeon$dispatch("-1200424711", new Object[]{this, str});
        } else {
            this.color = str;
        }
    }

    public void setType(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-809034520")) {
            iSurgeon.surgeon$dispatch("-809034520", new Object[]{this, str});
        } else {
            this.type = str;
        }
    }

    public void setValue(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1991308373")) {
            iSurgeon.surgeon$dispatch("-1991308373", new Object[]{this, str});
        } else {
            this.value = str;
        }
    }
}
