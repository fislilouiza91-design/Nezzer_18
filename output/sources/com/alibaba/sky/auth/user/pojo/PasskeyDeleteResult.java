package com.alibaba.sky.auth.user.pojo;

import androidx.recyclerview.widget.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class PasskeyDeleteResult implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = -3452205618448885368L;
    private int code;
    private String codeInfo;
    private boolean returnObject;
    private boolean success;

    public int getCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-770353973") ? ((Integer) iSurgeon.surgeon$dispatch("-770353973", new Object[]{this})).intValue() : this.code;
    }

    public String getCodeInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-315913706") ? (String) iSurgeon.surgeon$dispatch("-315913706", new Object[]{this}) : this.codeInfo;
    }

    public boolean isReturnObject() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "767209626") ? ((Boolean) iSurgeon.surgeon$dispatch("767209626", new Object[]{this})).booleanValue() : this.returnObject;
    }

    public boolean isSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1051472518") ? ((Boolean) iSurgeon.surgeon$dispatch("1051472518", new Object[]{this})).booleanValue() : this.success;
    }

    public void setCode(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1800280631")) {
            iSurgeon.surgeon$dispatch("1800280631", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.code = i12;
        }
    }

    public void setCodeInfo(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1085718136")) {
            iSurgeon.surgeon$dispatch("-1085718136", new Object[]{this, str});
        } else {
            this.codeInfo = str;
        }
    }

    public void setReturnObject(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1279940522")) {
            iSurgeon.surgeon$dispatch("1279940522", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.returnObject = z12;
        }
    }

    public void setSuccess(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1067412890")) {
            iSurgeon.surgeon$dispatch("-1067412890", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.success = z12;
        }
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-844535971")) {
            return (String) iSurgeon.surgeon$dispatch("-844535971", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("PasskeyDeleteResult{code=");
        sb2.append(this.code);
        sb2.append(", codeInfo='");
        sb2.append(this.codeInfo);
        sb2.append("', returnObject=");
        sb2.append(this.returnObject);
        sb2.append(", success=");
        return c.c(sb2, this.success, '}');
    }
}
