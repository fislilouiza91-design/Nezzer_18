package com.aliexpress.traffic.sdk.model;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AEGTDeviceTraceModel implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "AEGTDeviceTraceModel";
    private int code;

    public int getCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1674032454") ? ((Integer) iSurgeon.surgeon$dispatch("-1674032454", new Object[]{this})).intValue() : this.code;
    }

    public void setCode(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-443948504")) {
            iSurgeon.surgeon$dispatch("-443948504", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.code = i12;
        }
    }
}
