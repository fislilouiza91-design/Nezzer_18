package com.aliexpress.component.countrypicker;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class z implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ ShippingAddressSelectActivity a;

    public z(ShippingAddressSelectActivity shippingAddressSelectActivity) {
        this.a = shippingAddressSelectActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-405041731")) {
            iSurgeon.surgeon$dispatch("-405041731", new Object[]{this, view});
            return;
        }
        ShippingAddressSelectActivity shippingAddressSelectActivity = this.a;
        if (shippingAddressSelectActivity.I) {
            shippingAddressSelectActivity.I = false;
            shippingAddressSelectActivity.z();
        } else if (shippingAddressSelectActivity.J) {
            shippingAddressSelectActivity.J = false;
            shippingAddressSelectActivity.y();
        }
    }
}
