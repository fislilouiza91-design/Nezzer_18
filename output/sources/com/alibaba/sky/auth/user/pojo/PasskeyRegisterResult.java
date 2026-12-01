package com.alibaba.sky.auth.user.pojo;

import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class PasskeyRegisterResult implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 5312851274888321145L;
    private int code;
    private String codeInfo;
    private boolean success;

    public int getCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "15319171") ? ((Integer) iSurgeon.surgeon$dispatch("15319171", new Object[]{this})).intValue() : this.code;
    }

    public String getCodeInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1611259554") ? (String) iSurgeon.surgeon$dispatch("-1611259554", new Object[]{this}) : this.codeInfo;
    }

    public boolean isSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "169119806") ? ((Boolean) iSurgeon.surgeon$dispatch("169119806", new Object[]{this})).booleanValue() : this.success;
    }

    public void setCode(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "386344319")) {
            iSurgeon.surgeon$dispatch("386344319", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.code = i12;
        }
    }

    public void setCodeInfo(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1708233536")) {
            iSurgeon.surgeon$dispatch("1708233536", new Object[]{this, str});
        } else {
            this.codeInfo = str;
        }
    }

    public void setSuccess(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1395155486")) {
            iSurgeon.surgeon$dispatch("1395155486", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.success = z12;
        }
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2026853653")) {
            return (String) iSurgeon.surgeon$dispatch("2026853653", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("PasskeyRegisterResult{code=");
        sb2.append(this.code);
        sb2.append(", success=");
        sb2.append(this.success);
        sb2.append(", codeInfo='");
        return a0.b(sb2, this.codeInfo, "'}");
    }
}
