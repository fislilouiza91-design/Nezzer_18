package com.aliexpress.framework.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class Switch implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public boolean enabled;

    public boolean isEnabled() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1243425198") ? ((Boolean) iSurgeon.surgeon$dispatch("-1243425198", new Object[]{this})).booleanValue() : this.enabled;
    }

    public void setEnabled(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1559946222")) {
            iSurgeon.surgeon$dispatch("1559946222", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.enabled = z12;
        }
    }
}
