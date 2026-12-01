package com.aliexpress.component.countrypicker;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ ProvinceCitySelectActivity a;

    public k(ProvinceCitySelectActivity provinceCitySelectActivity) {
        this.a = provinceCitySelectActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1783103622")) {
            iSurgeon.surgeon$dispatch("-1783103622", new Object[]{this});
        } else {
            this.a.B.sendEmptyMessage(5);
        }
    }
}
