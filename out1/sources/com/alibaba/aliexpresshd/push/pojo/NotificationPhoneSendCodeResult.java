package com.alibaba.aliexpresshd.push.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class NotificationPhoneSendCodeResult implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private int code;
    private String codeInfo;
    private String returnObject;
    private boolean success;

    public int getCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "293831956") ? ((Integer) iSurgeon.surgeon$dispatch("293831956", new Object[]{this})).intValue() : this.code;
    }

    public String getCodeInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1382182547") ? (String) iSurgeon.surgeon$dispatch("-1382182547", new Object[]{this}) : this.codeInfo;
    }

    public String getReturnObject() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-260918207") ? (String) iSurgeon.surgeon$dispatch("-260918207", new Object[]{this}) : this.returnObject;
    }

    public boolean isSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1531933839") ? ((Boolean) iSurgeon.surgeon$dispatch("1531933839", new Object[]{this})).booleanValue() : this.success;
    }

    public void setCode(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "430306062")) {
            iSurgeon.surgeon$dispatch("430306062", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.code = i10;
        }
    }

    public void setCodeInfo(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "219686161")) {
            iSurgeon.surgeon$dispatch("219686161", new Object[]{this, str});
        } else {
            this.codeInfo = str;
        }
    }

    public void setReturnObject(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "899351229")) {
            iSurgeon.surgeon$dispatch("899351229", new Object[]{this, str});
        } else {
            this.returnObject = str;
        }
    }

    public void setSuccess(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1094415919")) {
            iSurgeon.surgeon$dispatch("1094415919", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.success = z10;
        }
    }
}
