package com.aliexpress.android.moduleaisku.data.bottombar;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AISkuBottomBarLeft implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private List<AISkuBottomBarButtons> buttons;

    public List<AISkuBottomBarButtons> getButtons() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1617632801") ? (List) iSurgeon.surgeon$dispatch("-1617632801", new Object[]{this}) : this.buttons;
    }

    public void setButtons(List<AISkuBottomBarButtons> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "494937701")) {
            iSurgeon.surgeon$dispatch("494937701", new Object[]{this, list});
        } else {
            this.buttons = list;
        }
    }
}
