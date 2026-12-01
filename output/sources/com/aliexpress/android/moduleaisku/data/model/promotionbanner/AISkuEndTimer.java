package com.aliexpress.android.moduleaisku.data.model.promotionbanner;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AISkuEndTimer implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String color;
    private String endTime;
    private boolean showCountdown;
    private String text;

    public String getColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1205273011") ? (String) iSurgeon.surgeon$dispatch("1205273011", new Object[]{this}) : this.color;
    }

    public String getEndTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1002313000") ? (String) iSurgeon.surgeon$dispatch("-1002313000", new Object[]{this}) : this.endTime;
    }

    public boolean getShowCountdown() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "856427936") ? ((Boolean) iSurgeon.surgeon$dispatch("856427936", new Object[]{this})).booleanValue() : this.showCountdown;
    }

    public String getText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1978669523") ? (String) iSurgeon.surgeon$dispatch("1978669523", new Object[]{this}) : this.text;
    }

    public void setColor(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1200125219")) {
            iSurgeon.surgeon$dispatch("1200125219", new Object[]{this, str});
        } else {
            this.color = str;
        }
    }

    public void setEndTime(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1671781790")) {
            iSurgeon.surgeon$dispatch("1671781790", new Object[]{this, str});
        } else {
            this.endTime = str;
        }
    }

    public void setShowCountdown(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "168584492")) {
            iSurgeon.surgeon$dispatch("168584492", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.showCountdown = z12;
        }
    }

    public void setText(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "916456299")) {
            iSurgeon.surgeon$dispatch("916456299", new Object[]{this, str});
        } else {
            this.text = str;
        }
    }
}
