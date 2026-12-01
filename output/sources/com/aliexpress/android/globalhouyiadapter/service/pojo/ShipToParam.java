package com.aliexpress.android.globalhouyiadapter.service.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class ShipToParam implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private boolean newActivityDevice;

    public boolean isNewActivityDevice() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1822260768") ? ((Boolean) iSurgeon.surgeon$dispatch("1822260768", new Object[]{this})).booleanValue() : this.newActivityDevice;
    }

    public void setNewActivityDevice(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "821634116")) {
            iSurgeon.surgeon$dispatch("821634116", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.newActivityDevice = z12;
        }
    }
}
