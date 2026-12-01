package com.aliexpress.component.countrypicker;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class v implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ ShippingAddressSelectActivity a;

    public v(ShippingAddressSelectActivity shippingAddressSelectActivity) {
        this.a = shippingAddressSelectActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-954560959")) {
            iSurgeon.surgeon$dispatch("-954560959", new Object[]{this, view});
        } else {
            this.a.dismissTipView();
        }
    }
}
