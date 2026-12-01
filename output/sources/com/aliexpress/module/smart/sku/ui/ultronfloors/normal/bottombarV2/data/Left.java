package com.aliexpress.module.smart.sku.ui.ultronfloors.normal.bottombarV2.data;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class Left implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private List<Buttons> buttons;

    public List<Buttons> getButtons() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-941508086") ? (List) iSurgeon.surgeon$dispatch("-941508086", new Object[]{this}) : this.buttons;
    }

    public void setButtons(List<Buttons> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-20032614")) {
            iSurgeon.surgeon$dispatch("-20032614", new Object[]{this, list});
        } else {
            this.buttons = list;
        }
    }
}
