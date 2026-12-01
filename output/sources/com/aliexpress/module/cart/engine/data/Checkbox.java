package com.aliexpress.module.cart.engine.data;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class Checkbox implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private boolean enable;
    private boolean selected;

    public boolean isEnable() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1281749253") ? ((Boolean) iSurgeon.surgeon$dispatch("1281749253", new Object[]{this})).booleanValue() : this.enable;
    }

    public boolean isSelected() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "807742765") ? ((Boolean) iSurgeon.surgeon$dispatch("807742765", new Object[]{this})).booleanValue() : this.selected;
    }

    public void setEnable(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "70642109")) {
            iSurgeon.surgeon$dispatch("70642109", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.enable = z12;
        }
    }

    public void setSelected(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "356214805")) {
            iSurgeon.surgeon$dispatch("356214805", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.selected = z12;
        }
    }
}
