package com.aliexpress.module.product.service.pojo.promotion;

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
        return InstrumentAPI.support(iSurgeon, "476256637") ? (String) iSurgeon.surgeon$dispatch("476256637", new Object[]{this}) : this.color;
    }

    public String getEndTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1507379166") ? (String) iSurgeon.surgeon$dispatch("-1507379166", new Object[]{this}) : this.endTime;
    }

    public boolean getShowCountdown() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1875760490") ? ((Boolean) iSurgeon.surgeon$dispatch("-1875760490", new Object[]{this})).booleanValue() : this.showCountdown;
    }

    public String getText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1123868873") ? (String) iSurgeon.surgeon$dispatch("1123868873", new Object[]{this}) : this.text;
    }

    public void setColor(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "75454105")) {
            iSurgeon.surgeon$dispatch("75454105", new Object[]{this, str});
        } else {
            this.color = str;
        }
    }

    public void setEndTime(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1100367468")) {
            iSurgeon.surgeon$dispatch("-1100367468", new Object[]{this, str});
        } else {
            this.endTime = str;
        }
    }

    public void setShowCountdown(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1370089206")) {
            iSurgeon.surgeon$dispatch("1370089206", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.showCountdown = z12;
        }
    }

    public void setText(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "187439925")) {
            iSurgeon.surgeon$dispatch("187439925", new Object[]{this, str});
        } else {
            this.text = str;
        }
    }
}
