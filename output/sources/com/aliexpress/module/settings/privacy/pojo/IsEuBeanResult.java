package com.aliexpress.module.settings.privacy.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class IsEuBeanResult implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = -8528173110675730453L;
    private String result;

    public String getResult() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-134289062") ? (String) iSurgeon.surgeon$dispatch("-134289062", new Object[]{this}) : this.result;
    }

    public void setResult(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1263085628")) {
            iSurgeon.surgeon$dispatch("-1263085628", new Object[]{this, str});
        } else {
            this.result = str;
        }
    }
}
