package com.alibaba.sky.auth.user.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class SkyBindPhoneSendCodeResult implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 8349695360099392188L;
    private int code;
    private String codeInfo;
    private String returnObject;
    private boolean success;

    public int getCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1786927559") ? ((Integer) iSurgeon.surgeon$dispatch("-1786927559", new Object[]{this})).intValue() : this.code;
    }

    public String getCodeInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-129627800") ? (String) iSurgeon.surgeon$dispatch("-129627800", new Object[]{this}) : this.codeInfo;
    }

    public String getReturnObject() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1104721596") ? (String) iSurgeon.surgeon$dispatch("1104721596", new Object[]{this}) : this.returnObject;
    }

    public boolean isSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-918167436") ? ((Boolean) iSurgeon.surgeon$dispatch("-918167436", new Object[]{this})).booleanValue() : this.success;
    }

    public void setCode(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "351270537")) {
            iSurgeon.surgeon$dispatch("351270537", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.code = i12;
        }
    }

    public void setCodeInfo(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "394177654")) {
            iSurgeon.surgeon$dispatch("394177654", new Object[]{this, str});
        } else {
            this.codeInfo = str;
        }
    }

    public void setReturnObject(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "284512162")) {
            iSurgeon.surgeon$dispatch("284512162", new Object[]{this, str});
        } else {
            this.returnObject = str;
        }
    }

    public void setSuccess(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "189168852")) {
            iSurgeon.surgeon$dispatch("189168852", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.success = z12;
        }
    }
}
