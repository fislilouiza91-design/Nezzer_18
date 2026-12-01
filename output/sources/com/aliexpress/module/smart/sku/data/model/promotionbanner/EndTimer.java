package com.aliexpress.module.smart.sku.data.model.promotionbanner;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class EndTimer implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String color;
    private String endTime;
    private boolean showCountdown;
    private String text;

    public String getColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "231216786") ? (String) iSurgeon.surgeon$dispatch("231216786", new Object[]{this}) : this.color;
    }

    public String getEndTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-767474697") ? (String) iSurgeon.surgeon$dispatch("-767474697", new Object[]{this}) : this.endTime;
    }

    public boolean getShowCountdown() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-599182879") ? ((Boolean) iSurgeon.surgeon$dispatch("-599182879", new Object[]{this})).booleanValue() : this.showCountdown;
    }

    public String getText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-685150956") ? (String) iSurgeon.surgeon$dispatch("-685150956", new Object[]{this}) : this.text;
    }

    public void setColor(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1069153316")) {
            iSurgeon.surgeon$dispatch("1069153316", new Object[]{this, str});
        } else {
            this.color = str;
        }
    }

    public void setEndTime(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "361834591")) {
            iSurgeon.surgeon$dispatch("361834591", new Object[]{this, str});
        } else {
            this.endTime = str;
        }
    }

    public void setShowCountdown(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2005677813")) {
            iSurgeon.surgeon$dispatch("-2005677813", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.showCountdown = z12;
        }
    }

    public void setText(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-57599926")) {
            iSurgeon.surgeon$dispatch("-57599926", new Object[]{this, str});
        } else {
            this.text = str;
        }
    }
}
