package com.alibaba.sky.auth.user.pojo;

import androidx.recyclerview.widget.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class SkyPhonePrecheckResult implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 2119983043560780188L;
    private int code;
    private String codeInfo;
    private boolean success;

    public int getCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-152469274") ? ((Integer) iSurgeon.surgeon$dispatch("-152469274", new Object[]{this})).intValue() : this.code;
    }

    public String getCodeInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "17140955") ? (String) iSurgeon.surgeon$dispatch("17140955", new Object[]{this}) : this.codeInfo;
    }

    public boolean isSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2133181409") ? ((Boolean) iSurgeon.surgeon$dispatch("2133181409", new Object[]{this})).booleanValue() : this.success;
    }

    public void setCode(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-520130180")) {
            iSurgeon.surgeon$dispatch("-520130180", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.code = i12;
        }
    }

    public void setCodeInfo(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "649041763")) {
            iSurgeon.surgeon$dispatch("649041763", new Object[]{this, str});
        } else {
            this.codeInfo = str;
        }
    }

    public void setSuccess(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-927254271")) {
            iSurgeon.surgeon$dispatch("-927254271", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.success = z12;
        }
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-549264712")) {
            return (String) iSurgeon.surgeon$dispatch("-549264712", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("SkyPhonePrecheckResult{code=");
        sb2.append(this.code);
        sb2.append(", codeInfo='");
        sb2.append(this.codeInfo);
        sb2.append("', success=");
        return c.c(sb2, this.success, '}');
    }
}
