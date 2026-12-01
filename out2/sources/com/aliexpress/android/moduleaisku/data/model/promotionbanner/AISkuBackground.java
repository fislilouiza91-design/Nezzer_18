package com.aliexpress.android.moduleaisku.data.model.promotionbanner;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AISkuBackground implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String type;
    private String value;

    public String getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1844114468") ? (String) iSurgeon.surgeon$dispatch("-1844114468", new Object[]{this}) : this.type;
    }

    public String getValue() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1099845691") ? (String) iSurgeon.surgeon$dispatch("-1099845691", new Object[]{this}) : this.value;
    }

    public void setType(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1625730430")) {
            iSurgeon.surgeon$dispatch("-1625730430", new Object[]{this, str});
        } else {
            this.type = str;
        }
    }

    public void setValue(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1539077807")) {
            iSurgeon.surgeon$dispatch("-1539077807", new Object[]{this, str});
        } else {
            this.value = str;
        }
    }
}
