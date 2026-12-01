package com.aliexpress.component.countrypicker;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class u implements d61.b<Boolean> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ ShippingAddressSelectActivity a;

    public u(ShippingAddressSelectActivity shippingAddressSelectActivity) {
        this.a = shippingAddressSelectActivity;
    }

    public final void a(d61.a<Boolean> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2115635682")) {
            iSurgeon.surgeon$dispatch("-2115635682", new Object[]{this, aVar});
        } else {
            this.a.E.sendEmptyMessage(1);
        }
    }

    public final void b(d61.a<Boolean> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "17558935")) {
            iSurgeon.surgeon$dispatch("17558935", new Object[]{this, aVar});
            return;
        }
        ShippingAddressSelectActivity shippingAddressSelectActivity = this.a;
        if (shippingAddressSelectActivity.isAlive()) {
            if (aVar.get() == null || !((Boolean) aVar.get()).booleanValue()) {
                shippingAddressSelectActivity.E.sendEmptyMessage(3);
            } else {
                shippingAddressSelectActivity.E.sendEmptyMessage(2);
                ShippingAddressSelectActivity.access$2900(shippingAddressSelectActivity);
            }
        }
    }
}
