package com.aliexpress.module.detail.data.promotion;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class GalaxyEndTimer implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String color;
    private String endTime;
    private boolean showCountdown;
    private String text;

    public String getColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "121181800") ? (String) iSurgeon.surgeon$dispatch("121181800", new Object[]{this}) : this.color;
    }

    public String getEndTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "863086157") ? (String) iSurgeon.surgeon$dispatch("863086157", new Object[]{this}) : this.endTime;
    }

    public boolean getShowCountdown() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1019144523") ? ((Boolean) iSurgeon.surgeon$dispatch("1019144523", new Object[]{this})).booleanValue() : this.showCountdown;
    }

    public String getText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1112414846") ? (String) iSurgeon.surgeon$dispatch("1112414846", new Object[]{this}) : this.text;
    }

    public void setColor(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1953036046")) {
            iSurgeon.surgeon$dispatch("1953036046", new Object[]{this, str});
        } else {
            this.color = str;
        }
    }

    public void setEndTime(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-630386487")) {
            iSurgeon.surgeon$dispatch("-630386487", new Object[]{this, str});
        } else {
            this.endTime = str;
        }
    }

    public void setShowCountdown(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "917831393")) {
            iSurgeon.surgeon$dispatch("917831393", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.showCountdown = z12;
        }
    }

    public void setText(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-167634912")) {
            iSurgeon.surgeon$dispatch("-167634912", new Object[]{this, str});
        } else {
            this.text = str;
        }
    }
}
