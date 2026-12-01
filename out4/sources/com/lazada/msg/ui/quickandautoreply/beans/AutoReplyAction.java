package com.lazada.msg.ui.quickandautoreply.beans;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AutoReplyAction implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String actionType;
    private String actionTypeText;
    private String id;
    private String title;

    public String getActionType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1554736932") ? (String) iSurgeon.surgeon$dispatch("-1554736932", new Object[]{this}) : this.actionType;
    }

    public String getActionTypeText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2110015191") ? (String) iSurgeon.surgeon$dispatch("-2110015191", new Object[]{this}) : this.actionTypeText;
    }

    public String getId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2139714329") ? (String) iSurgeon.surgeon$dispatch("-2139714329", new Object[]{this}) : this.id;
    }

    public String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-82406654") ? (String) iSurgeon.surgeon$dispatch("-82406654", new Object[]{this}) : this.title;
    }

    public void setActionType(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1232879234")) {
            iSurgeon.surgeon$dispatch("1232879234", new Object[]{this, str});
        } else {
            this.actionType = str;
        }
    }

    public void setActionTypeText(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-103068203")) {
            iSurgeon.surgeon$dispatch("-103068203", new Object[]{this, str});
        } else {
            this.actionTypeText = str;
        }
    }

    public void setId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1229684695")) {
            iSurgeon.surgeon$dispatch("1229684695", new Object[]{this, str});
        } else {
            this.id = str;
        }
    }

    public void setTitle(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-63238732")) {
            iSurgeon.surgeon$dispatch("-63238732", new Object[]{this, str});
        } else {
            this.title = str;
        }
    }
}
