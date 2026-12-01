package com.aliexpress.module.detail.data.promotion;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class GalaxySlogan implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String type;
    private String value;

    public String getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-166403945") ? (String) iSurgeon.surgeon$dispatch("-166403945", new Object[]{this}) : this.type;
    }

    public String getValue() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-630427030") ? (String) iSurgeon.surgeon$dispatch("-630427030", new Object[]{this}) : this.value;
    }

    public void setType(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1156311769")) {
            iSurgeon.surgeon$dispatch("-1156311769", new Object[]{this, str});
        } else {
            this.type = str;
        }
    }

    public void setValue(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "127998796")) {
            iSurgeon.surgeon$dispatch("127998796", new Object[]{this, str});
        } else {
            this.value = str;
        }
    }
}
