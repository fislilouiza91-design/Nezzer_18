package com.aliexpress.module.settings.privacy.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class PrivacySaveResult implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 3220611576881366482L;
    private int status;

    public int getStatus() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "734759111") ? ((Integer) iSurgeon.surgeon$dispatch("734759111", new Object[]{this})).intValue() : this.status;
    }

    public boolean isStatusSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1120056185")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1120056185", new Object[]{this})).booleanValue();
        }
        return this.status == 1;
    }

    public void setStatus(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2076857019")) {
            iSurgeon.surgeon$dispatch("2076857019", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.status = i12;
        }
    }
}
