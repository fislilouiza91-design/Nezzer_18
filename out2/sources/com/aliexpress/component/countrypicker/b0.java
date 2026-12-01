package com.aliexpress.component.countrypicker;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.BusinessResult;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b0 implements b61.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ ShippingAddressSelectActivity a;

    public b0(ShippingAddressSelectActivity shippingAddressSelectActivity) {
        this.a = shippingAddressSelectActivity;
    }

    public final void onBusinessResult(BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "555172142")) {
            iSurgeon.surgeon$dispatch("555172142", new Object[]{this, businessResult});
            return;
        }
        ShippingAddressSelectActivity shippingAddressSelectActivity = this.a;
        if (shippingAddressSelectActivity.isAlive()) {
            ShippingAddressSelectActivity.access$1500(shippingAddressSelectActivity, businessResult);
        }
    }
}
