package com.aliexpress.module.smart.sku.data.model.promotionbanner;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class Background implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String type;
    private String value;

    public String getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1975086371") ? (String) iSurgeon.surgeon$dispatch("-1975086371", new Object[]{this}) : this.type;
    }

    public String getValue() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-865007388") ? (String) iSurgeon.surgeon$dispatch("-865007388", new Object[]{this}) : this.value;
    }

    public void setType(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1390892127")) {
            iSurgeon.surgeon$dispatch("-1390892127", new Object[]{this, str});
        } else {
            this.type = str;
        }
    }

    public void setValue(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1445942290")) {
            iSurgeon.surgeon$dispatch("1445942290", new Object[]{this, str});
        } else {
            this.value = str;
        }
    }
}
