package com.lazada.msg.ui.chatsetting.colortags;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ColorTagInfo implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private int backgroundId;
    private boolean check;
    private int checkIcon;
    private String tagColor;
    private int tagIconId;
    private String tagId;

    public boolean equals(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-186435661")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-186435661", new Object[]{this, obj})).booleanValue();
        }
        if (obj instanceof ColorTagInfo) {
            return ((ColorTagInfo) obj).getTagId().equals(this.tagId);
        }
        return super.equals(obj);
    }

    public int getBackgroundId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1997141236") ? ((Integer) iSurgeon.surgeon$dispatch("-1997141236", new Object[]{this})).intValue() : this.backgroundId;
    }

    public int getCheckIcon() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-892542438") ? ((Integer) iSurgeon.surgeon$dispatch("-892542438", new Object[]{this})).intValue() : this.checkIcon;
    }

    public String getTagColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1693289177") ? (String) iSurgeon.surgeon$dispatch("-1693289177", new Object[]{this}) : this.tagColor;
    }

    public int getTagIconId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1060880147") ? ((Integer) iSurgeon.surgeon$dispatch("-1060880147", new Object[]{this})).intValue() : this.tagIconId;
    }

    public String getTagId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1096555149") ? (String) iSurgeon.surgeon$dispatch("1096555149", new Object[]{this}) : this.tagId;
    }

    public boolean isCheck() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-650596066") ? ((Boolean) iSurgeon.surgeon$dispatch("-650596066", new Object[]{this})).booleanValue() : this.check;
    }

    public void setBackgroundId(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "969433110")) {
            iSurgeon.surgeon$dispatch("969433110", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.backgroundId = i12;
        }
    }

    public void setCheck(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2115822488")) {
            iSurgeon.surgeon$dispatch("-2115822488", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.check = z12;
        }
    }

    public void setCheckIcon(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "564542512")) {
            iSurgeon.surgeon$dispatch("564542512", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.checkIcon = i12;
        }
    }

    public void setTagColor(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-834684777")) {
            iSurgeon.surgeon$dispatch("-834684777", new Object[]{this, str});
        } else {
            this.tagColor = str;
        }
    }

    public void setTagIconId(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-358959171")) {
            iSurgeon.surgeon$dispatch("-358959171", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.tagIconId = i12;
        }
    }

    public void setTagId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2124838793")) {
            iSurgeon.surgeon$dispatch("2124838793", new Object[]{this, str});
        } else {
            this.tagId = str;
        }
    }
}
