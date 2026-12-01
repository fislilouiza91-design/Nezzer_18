package com.alibaba.sky.auth.user.pojo;

import androidx.recyclerview.widget.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class SkyBindPhoneVerifyCodeResult implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 7126180632145297930L;
    private int code;
    private String codeInfo;
    private String returnObject;
    private boolean success;

    public int getCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1797929942") ? ((Integer) iSurgeon.surgeon$dispatch("-1797929942", new Object[]{this})).intValue() : this.code;
    }

    public String getCodeInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1240906775") ? (String) iSurgeon.surgeon$dispatch("1240906775", new Object[]{this}) : this.codeInfo;
    }

    public String getReturnObject() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "293763563") ? (String) iSurgeon.surgeon$dispatch("293763563", new Object[]{this}) : this.returnObject;
    }

    public boolean isSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1393444389") ? ((Boolean) iSurgeon.surgeon$dispatch("1393444389", new Object[]{this})).booleanValue() : this.success;
    }

    public void setCode(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "10196664")) {
            iSurgeon.surgeon$dispatch("10196664", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.code = i12;
        }
    }

    public void setCodeInfo(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-68923481")) {
            iSurgeon.surgeon$dispatch("-68923481", new Object[]{this, str});
        } else {
            this.codeInfo = str;
        }
    }

    public void setReturnObject(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "914616915")) {
            iSurgeon.surgeon$dispatch("914616915", new Object[]{this, str});
        } else {
            this.returnObject = str;
        }
    }

    public void setSuccess(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1150040645")) {
            iSurgeon.surgeon$dispatch("1150040645", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.success = z12;
        }
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1828299524")) {
            return (String) iSurgeon.surgeon$dispatch("-1828299524", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("SkyBindPhoneVerifyCodeResult{code=");
        sb2.append(this.code);
        sb2.append(", codeInfo='");
        sb2.append(this.codeInfo);
        sb2.append("', returnObject='");
        sb2.append(this.returnObject);
        sb2.append("', success=");
        return c.c(sb2, this.success, '}');
    }
}
