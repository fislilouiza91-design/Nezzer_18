package com.aliexpress.android.moduleaisku.data.model.promotionbanner;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AISkuSlogan implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String type;
    private String value;

    public String getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "795390252") ? (String) iSurgeon.surgeon$dispatch("795390252", new Object[]{this}) : this.type;
    }

    public String getValue() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-879577995") ? (String) iSurgeon.surgeon$dispatch("-879577995", new Object[]{this}) : this.value;
    }

    public void setType(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1405462734")) {
            iSurgeon.surgeon$dispatch("-1405462734", new Object[]{this, str});
        } else {
            this.type = str;
        }
    }

    public void setValue(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "994253473")) {
            iSurgeon.surgeon$dispatch("994253473", new Object[]{this, str});
        } else {
            this.value = str;
        }
    }
}
