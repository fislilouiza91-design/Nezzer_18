package com.aliexpress.module.settings.privacy.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class SwitchItem implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 1248554566778139617L;
    private boolean isSwitchOn;
    private String text;

    public SwitchItem(String str, boolean z12) {
        this.text = str;
        this.isSwitchOn = z12;
    }

    public String getText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1547616374") ? (String) iSurgeon.surgeon$dispatch("-1547616374", new Object[]{this}) : this.text;
    }

    public boolean isSwitchOn() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1601498248") ? ((Boolean) iSurgeon.surgeon$dispatch("-1601498248", new Object[]{this})).booleanValue() : this.isSwitchOn;
    }

    public void setSwitchOn(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-329465904")) {
            iSurgeon.surgeon$dispatch("-329465904", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.isSwitchOn = z12;
        }
    }
}
