package com.aliexpress.module.smart.sku.data.model.promotionbanner;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class Slogan implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String type;
    private String value;

    public String getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "95412397") ? (String) iSurgeon.surgeon$dispatch("95412397", new Object[]{this}) : this.type;
    }

    public String getValue() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1104055020") ? (String) iSurgeon.surgeon$dispatch("-1104055020", new Object[]{this}) : this.value;
    }

    public void setType(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1629939759")) {
            iSurgeon.surgeon$dispatch("-1629939759", new Object[]{this, str});
        } else {
            this.type = str;
        }
    }

    public void setValue(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1669567006")) {
            iSurgeon.surgeon$dispatch("-1669567006", new Object[]{this, str});
        } else {
            this.value = str;
        }
    }
}
