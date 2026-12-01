package com.alibaba.sky.auth.user.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class CheckIfAccountExistResult implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 6393827451603294520L;
    private int code;
    private String codeInfo;
    private String returnObject;
    private boolean success;

    public int getCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "926351809") ? ((Integer) iSurgeon.surgeon$dispatch("926351809", new Object[]{this})).intValue() : this.code;
    }

    public String getCodeInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-728845600") ? (String) iSurgeon.surgeon$dispatch("-728845600", new Object[]{this}) : this.codeInfo;
    }

    public String getReturnObject() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "239068212") ? (String) iSurgeon.surgeon$dispatch("239068212", new Object[]{this}) : this.returnObject;
    }

    public boolean isSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-501843460") ? ((Boolean) iSurgeon.surgeon$dispatch("-501843460", new Object[]{this})).booleanValue() : this.success;
    }

    public void setCode(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1436414975")) {
            iSurgeon.surgeon$dispatch("-1436414975", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.code = i12;
        }
    }

    public void setCodeInfo(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1001704962")) {
            iSurgeon.surgeon$dispatch("-1001704962", new Object[]{this, str});
        } else {
            this.codeInfo = str;
        }
    }

    public void setReturnObject(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-780938966")) {
            iSurgeon.surgeon$dispatch("-780938966", new Object[]{this, str});
        } else {
            this.returnObject = str;
        }
    }

    public void setSuccess(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "844551260")) {
            iSurgeon.surgeon$dispatch("844551260", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.success = z12;
        }
    }
}
