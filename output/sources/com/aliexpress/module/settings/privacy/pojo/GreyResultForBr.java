package com.aliexpress.module.settings.privacy.pojo;

import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class GreyResultForBr implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 6759858782029560111L;
    private String data;
    private String status;

    public String getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "939176905") ? (String) iSurgeon.surgeon$dispatch("939176905", new Object[]{this}) : this.data;
    }

    public String getStatus() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1202644207") ? (String) iSurgeon.surgeon$dispatch("-1202644207", new Object[]{this}) : this.status;
    }

    public void setData(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1243043787")) {
            iSurgeon.surgeon$dispatch("-1243043787", new Object[]{this, str});
        } else {
            this.data = str;
        }
    }

    public void setStatus(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-22356755")) {
            iSurgeon.surgeon$dispatch("-22356755", new Object[]{this, str});
        } else {
            this.status = str;
        }
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1422354407")) {
            return (String) iSurgeon.surgeon$dispatch("-1422354407", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("GreyResultForBr{status='");
        sb2.append(this.status);
        sb2.append("', data='");
        return a0.b(sb2, this.data, "'}");
    }
}
