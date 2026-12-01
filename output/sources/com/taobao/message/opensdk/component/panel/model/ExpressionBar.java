package com.taobao.message.opensdk.component.panel.model;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ExpressionBar implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int BAR_TYPE_EMOJIS = 0;
    public static final int BAR_TYPE_STICKERS = 1;
    private static final long serialVersionUID = 6025290441838187962L;
    private String icon;
    private int iconRes;
    private String name;
    private int position;
    private boolean select;
    private int type = 0;

    public String getIcon() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1676007686") ? (String) iSurgeon.surgeon$dispatch("1676007686", new Object[]{this}) : this.icon;
    }

    public int getIconRes() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-917912221") ? ((Integer) iSurgeon.surgeon$dispatch("-917912221", new Object[]{this})).intValue() : this.iconRes;
    }

    public String getName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1025399320") ? (String) iSurgeon.surgeon$dispatch("1025399320", new Object[]{this}) : this.name;
    }

    public int getPosition() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1016832285") ? ((Integer) iSurgeon.surgeon$dispatch("1016832285", new Object[]{this})).intValue() : this.position;
    }

    public int getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-275180436") ? ((Integer) iSurgeon.surgeon$dispatch("-275180436", new Object[]{this})).intValue() : this.type;
    }

    public boolean isSelect() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1878475073") ? ((Boolean) iSurgeon.surgeon$dispatch("-1878475073", new Object[]{this})).booleanValue() : this.select;
    }

    public void setIcon(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "123873944")) {
            iSurgeon.surgeon$dispatch("123873944", new Object[]{this, str});
        } else {
            this.icon = str;
        }
    }

    public void setIconRes(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-162214137")) {
            iSurgeon.surgeon$dispatch("-162214137", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.iconRes = i12;
        }
    }

    public void setName(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1429851078")) {
            iSurgeon.surgeon$dispatch("1429851078", new Object[]{this, str});
        } else {
            this.name = str;
        }
    }

    public void setPosition(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1927155163")) {
            iSurgeon.surgeon$dispatch("-1927155163", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.position = i12;
        }
    }

    public void setSelect(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1261557815")) {
            iSurgeon.surgeon$dispatch("-1261557815", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.select = z12;
        }
    }

    public void setType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-29208906")) {
            iSurgeon.surgeon$dispatch("-29208906", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.type = i12;
        }
    }
}
