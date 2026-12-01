package com.lazada.msg.ui.component.translationpanel.dialog;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class LanguageBean implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String breviary;
    private String langName;
    private List<LanguageBean> targetList;

    public String getBreviary() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1285359609") ? (String) iSurgeon.surgeon$dispatch("-1285359609", new Object[]{this}) : this.breviary;
    }

    public String getLangName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1849731392") ? (String) iSurgeon.surgeon$dispatch("1849731392", new Object[]{this}) : this.langName;
    }

    public List<LanguageBean> getTargetList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1908798109") ? (List) iSurgeon.surgeon$dispatch("1908798109", new Object[]{this}) : this.targetList;
    }

    public void setBreviary(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1073770057")) {
            iSurgeon.surgeon$dispatch("-1073770057", new Object[]{this, str});
        } else {
            this.breviary = str;
        }
    }

    public void setLangName(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1624770462")) {
            iSurgeon.surgeon$dispatch("1624770462", new Object[]{this, str});
        } else {
            this.langName = str;
        }
    }

    public void setTargetList(List<LanguageBean> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "66418127")) {
            iSurgeon.surgeon$dispatch("66418127", new Object[]{this, list});
        } else {
            this.targetList = list;
        }
    }
}
