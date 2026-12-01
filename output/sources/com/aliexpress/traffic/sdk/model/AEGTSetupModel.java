package com.aliexpress.traffic.sdk.model;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AEGTSetupModel implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String tenant;

    public String getTenant() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "783340068") ? (String) iSurgeon.surgeon$dispatch("783340068", new Object[]{this}) : this.tenant;
    }

    public void setTenant(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1413613626")) {
            iSurgeon.surgeon$dispatch("1413613626", new Object[]{this, str});
        } else {
            this.tenant = str;
        }
    }
}
