package com.lazada.msg.ui.quickandautoreply.beans;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AutoReplyInfo implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private boolean actionSwitch;
    private List<AutoReplyAction> actionTable;
    private boolean holidaySwitch;
    private String holidayText;
    private boolean welcomeSwitch;
    private String welcomeText;
    private boolean workTimeSwitch;
    private String workTimeText;

    public List<AutoReplyAction> getActionTable() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1603916095") ? (List) iSurgeon.surgeon$dispatch("-1603916095", new Object[]{this}) : this.actionTable;
    }

    public String getHolidayText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "748509319") ? (String) iSurgeon.surgeon$dispatch("748509319", new Object[]{this}) : this.holidayText;
    }

    public String getWelcomeText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-209597039") ? (String) iSurgeon.surgeon$dispatch("-209597039", new Object[]{this}) : this.welcomeText;
    }

    public String getWorkTimeText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "644072287") ? (String) iSurgeon.surgeon$dispatch("644072287", new Object[]{this}) : this.workTimeText;
    }

    public boolean isActionSwitch() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1196222408") ? ((Boolean) iSurgeon.surgeon$dispatch("-1196222408", new Object[]{this})).booleanValue() : this.actionSwitch;
    }

    public boolean isHolidaySwitch() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1168862876") ? ((Boolean) iSurgeon.surgeon$dispatch("-1168862876", new Object[]{this})).booleanValue() : this.holidaySwitch;
    }

    public boolean isWelcomeSwitch() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "299493786") ? ((Boolean) iSurgeon.surgeon$dispatch("299493786", new Object[]{this})).booleanValue() : this.welcomeSwitch;
    }

    public boolean isWorkTimeSwitch() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1552239536") ? ((Boolean) iSurgeon.surgeon$dispatch("1552239536", new Object[]{this})).booleanValue() : this.workTimeSwitch;
    }

    public void setActionSwitch(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1747678814")) {
            iSurgeon.surgeon$dispatch("1747678814", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.actionSwitch = z12;
        }
    }

    public void setActionTable(List<AutoReplyAction> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "758550467")) {
            iSurgeon.surgeon$dispatch("758550467", new Object[]{this, list});
        } else {
            this.actionTable = list;
        }
    }

    public void setHolidaySwitch(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-719446026")) {
            iSurgeon.surgeon$dispatch("-719446026", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.holidaySwitch = z12;
        }
    }

    public void setHolidayText(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-570998833")) {
            iSurgeon.surgeon$dispatch("-570998833", new Object[]{this, str});
        } else {
            this.holidayText = str;
        }
    }

    public void setWelcomeSwitch(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1849937536")) {
            iSurgeon.surgeon$dispatch("1849937536", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.welcomeSwitch = z12;
        }
    }

    public void setWelcomeText(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-207524859")) {
            iSurgeon.surgeon$dispatch("-207524859", new Object[]{this, str});
        } else {
            this.welcomeText = str;
        }
    }

    public void setWorkTimeSwitch(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1958782362")) {
            iSurgeon.surgeon$dispatch("-1958782362", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.workTimeSwitch = z12;
        }
    }

    public void setWorkTimeText(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1110714529")) {
            iSurgeon.surgeon$dispatch("-1110714529", new Object[]{this, str});
        } else {
            this.workTimeText = str;
        }
    }
}
