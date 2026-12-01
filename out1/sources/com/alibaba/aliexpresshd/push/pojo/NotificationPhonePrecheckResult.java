package com.alibaba.aliexpresshd.push.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class NotificationPhonePrecheckResult implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private int code;
    private String codeInfo;
    private boolean success;

    public int getCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2044898244") ? ((Integer) iSurgeon.surgeon$dispatch("2044898244", new Object[]{this})).intValue() : this.code;
    }

    public String getCodeInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-599623491") ? (String) iSurgeon.surgeon$dispatch("-599623491", new Object[]{this}) : this.codeInfo;
    }

    public boolean isSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "679456575") ? ((Boolean) iSurgeon.surgeon$dispatch("679456575", new Object[]{this})).booleanValue() : this.success;
    }

    public void setCode(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1121213858")) {
            iSurgeon.surgeon$dispatch("-1121213858", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.code = i10;
        }
    }

    public void setCodeInfo(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1290786879")) {
            iSurgeon.surgeon$dispatch("-1290786879", new Object[]{this, str});
        } else {
            this.codeInfo = str;
        }
    }

    public void setSuccess(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2092448545")) {
            iSurgeon.surgeon$dispatch("-2092448545", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.success = z10;
        }
    }
}
