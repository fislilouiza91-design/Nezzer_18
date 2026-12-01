package com.aliexpress.component.countrypicker;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.BusinessResult;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class n implements b61.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ ProvinceCitySelectActivity a;

    public n(ProvinceCitySelectActivity provinceCitySelectActivity) {
        this.a = provinceCitySelectActivity;
    }

    public final void onBusinessResult(BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1951590825")) {
            iSurgeon.surgeon$dispatch("-1951590825", new Object[]{this, businessResult});
            return;
        }
        ProvinceCitySelectActivity provinceCitySelectActivity = this.a;
        if (provinceCitySelectActivity.isAlive()) {
            ProvinceCitySelectActivity.access$1200(provinceCitySelectActivity, businessResult);
        }
    }
}
