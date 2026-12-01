package com.alibaba.sky.auth.user.pojo;

import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class PasskeyCreateAccountResult implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 9141901679138863194L;
    private int code;
    private String codeInfo;
    private SafeAuthLoginInfo returnObject;
    private boolean success;

    public int getCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1201833335") ? ((Integer) iSurgeon.surgeon$dispatch("1201833335", new Object[]{this})).intValue() : this.code;
    }

    public String getCodeInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-694829846") ? (String) iSurgeon.surgeon$dispatch("-694829846", new Object[]{this}) : this.codeInfo;
    }

    public SafeAuthLoginInfo getReturnObject() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-193922336") ? (SafeAuthLoginInfo) iSurgeon.surgeon$dispatch("-193922336", new Object[]{this}) : this.returnObject;
    }

    public boolean isSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2052069326") ? ((Boolean) iSurgeon.surgeon$dispatch("-2052069326", new Object[]{this})).booleanValue() : this.success;
    }

    public void setCode(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1486422261")) {
            iSurgeon.surgeon$dispatch("-1486422261", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.code = i12;
        }
    }

    public void setCodeInfo(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "52783412")) {
            iSurgeon.surgeon$dispatch("52783412", new Object[]{this, str});
        } else {
            this.codeInfo = str;
        }
    }

    public void setReturnObject(SafeAuthLoginInfo safeAuthLoginInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1322068610")) {
            iSurgeon.surgeon$dispatch("1322068610", new Object[]{this, safeAuthLoginInfo});
        } else {
            this.returnObject = safeAuthLoginInfo;
        }
    }

    public void setSuccess(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1431145746")) {
            iSurgeon.surgeon$dispatch("1431145746", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.success = z12;
        }
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-87800567")) {
            return (String) iSurgeon.surgeon$dispatch("-87800567", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("PasskeyCreateAccountResult{returnObject=");
        sb2.append(this.returnObject);
        sb2.append(", success=");
        sb2.append(this.success);
        sb2.append(", code=");
        sb2.append(this.code);
        sb2.append(", codeInfo='");
        return a0.b(sb2, this.codeInfo, "'}");
    }
}
