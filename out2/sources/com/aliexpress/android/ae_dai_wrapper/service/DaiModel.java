package com.aliexpress.android.ae_dai_wrapper.service;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class DaiModel implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String modelName;
    public String triggerId;

    public DaiModel(String str, String str2) {
        this.triggerId = str;
        this.modelName = str2;
    }

    public String getModelName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-547172149") ? (String) iSurgeon.surgeon$dispatch("-547172149", new Object[]{this}) : this.modelName;
    }

    public String getTriggerId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-94146838") ? (String) iSurgeon.surgeon$dispatch("-94146838", new Object[]{this}) : this.triggerId;
    }
}
