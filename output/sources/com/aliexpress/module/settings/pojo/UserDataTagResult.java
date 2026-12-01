package com.aliexpress.module.settings.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class UserDataTagResult implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = -8020231518651204548L;
    private String tagName;
    private String tagValue;
    private String userId;

    public String getTagName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-405717541") ? (String) iSurgeon.surgeon$dispatch("-405717541", new Object[]{this}) : this.tagName;
    }

    public String getTagValue() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1206404009") ? (String) iSurgeon.surgeon$dispatch("-1206404009", new Object[]{this}) : this.tagValue;
    }

    public String getUserId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-750740378") ? (String) iSurgeon.surgeon$dispatch("-750740378", new Object[]{this}) : this.userId;
    }

    public void setTagName(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1308595461")) {
            iSurgeon.surgeon$dispatch("-1308595461", new Object[]{this, str});
        } else {
            this.tagName = str;
        }
    }

    public void setTagValue(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1373853543")) {
            iSurgeon.surgeon$dispatch("1373853543", new Object[]{this, str});
        } else {
            this.tagValue = str;
        }
    }

    public void setUserId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1101760056")) {
            iSurgeon.surgeon$dispatch("1101760056", new Object[]{this, str});
        } else {
            this.userId = str;
        }
    }
}
