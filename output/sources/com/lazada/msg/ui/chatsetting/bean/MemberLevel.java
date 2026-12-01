package com.lazada.msg.ui.chatsetting.bean;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class MemberLevel implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String level;
    private String tip;
    private String url;

    public String getLevel() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1680964113") ? (String) iSurgeon.surgeon$dispatch("1680964113", new Object[]{this}) : this.level;
    }

    public String getTip() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1097725480") ? (String) iSurgeon.surgeon$dispatch("1097725480", new Object[]{this}) : this.tip;
    }

    public String getUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "334448892") ? (String) iSurgeon.surgeon$dispatch("334448892", new Object[]{this}) : this.url;
    }

    public void setLevel(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1233319803")) {
            iSurgeon.surgeon$dispatch("-1233319803", new Object[]{this, str});
        } else {
            this.level = str;
        }
    }

    public void setTip(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1088299598")) {
            iSurgeon.surgeon$dispatch("1088299598", new Object[]{this, str});
        } else {
            this.tip = str;
        }
    }

    public void setUrl(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1098438150")) {
            iSurgeon.surgeon$dispatch("-1098438150", new Object[]{this, str});
        } else {
            this.url = str;
        }
    }
}
