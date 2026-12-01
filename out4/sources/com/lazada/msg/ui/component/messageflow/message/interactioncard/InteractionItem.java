package com.lazada.msg.ui.component.messageflow.message.interactioncard;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class InteractionItem implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String actionCode;
    private String actionTxt;

    public String getActionCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "482164048") ? (String) iSurgeon.surgeon$dispatch("482164048", new Object[]{this}) : this.actionCode;
    }

    public String getActionTxt() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-351313117") ? (String) iSurgeon.surgeon$dispatch("-351313117", new Object[]{this}) : this.actionTxt;
    }

    public void setActionCode(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-47699826")) {
            iSurgeon.surgeon$dispatch("-47699826", new Object[]{this, str});
        } else {
            this.actionCode = str;
        }
    }

    public void setActionTxt(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "28990387")) {
            iSurgeon.surgeon$dispatch("28990387", new Object[]{this, str});
        } else {
            this.actionTxt = str;
        }
    }
}
