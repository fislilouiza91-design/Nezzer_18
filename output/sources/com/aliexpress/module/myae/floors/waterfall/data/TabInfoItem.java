package com.aliexpress.module.myae.floors.waterfall.data;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class TabInfoItem implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String displayName;
    public String requestType;
    public String templateName;
    public String titleKey;

    public String getDisplayName() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-373403651")) {
            return (String) iSurgeon.surgeon$dispatch("-373403651", new Object[]{this});
        }
        String str = this.displayName;
        return str != null ? str : "";
    }

    public void setDisplayName(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-990562535")) {
            iSurgeon.surgeon$dispatch("-990562535", new Object[]{this, str});
        } else {
            this.displayName = str;
        }
    }
}
