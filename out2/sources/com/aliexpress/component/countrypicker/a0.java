package com.aliexpress.component.countrypicker;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.nav.Nav;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a0 implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ ShippingAddressSelectActivity a;

    public a0(ShippingAddressSelectActivity shippingAddressSelectActivity) {
        this.a = shippingAddressSelectActivity;
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [android.content.Context, com.aliexpress.component.countrypicker.ShippingAddressSelectActivity] */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1879821724")) {
            iSurgeon.surgeon$dispatch("1879821724", new Object[]{this, view});
            return;
        }
        ?? r5 = this.a;
        if (TextUtils.isEmpty(r5.mTipLink)) {
            return;
        }
        Nav.d((Context) r5).z(r5.mTipLink);
    }
}
