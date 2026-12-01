package com.aliexpress.module.settings.privacy.pojo;

import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class GreyResultForEu implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 6759858782029560110L;
    private String data;
    private String status;

    public String getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2025525097") ? (String) iSurgeon.surgeon$dispatch("2025525097", new Object[]{this}) : this.data;
    }

    public String getStatus() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-899084623") ? (String) iSurgeon.surgeon$dispatch("-899084623", new Object[]{this}) : this.status;
    }

    public void setData(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1925988203")) {
            iSurgeon.surgeon$dispatch("-1925988203", new Object[]{this, str});
        } else {
            this.data = str;
        }
    }

    public void setStatus(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "798055757")) {
            iSurgeon.surgeon$dispatch("798055757", new Object[]{this, str});
        } else {
            this.status = str;
        }
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2105298823")) {
            return (String) iSurgeon.surgeon$dispatch("-2105298823", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("GreyResultForEu{status='");
        sb2.append(this.status);
        sb2.append("', data='");
        return a0.b(sb2, this.data, "'}");
    }
}
