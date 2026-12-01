package com.aliexpress.component.countrypicker;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class l implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ ProvinceCitySelectActivity a;

    public l(ProvinceCitySelectActivity provinceCitySelectActivity) {
        this.a = provinceCitySelectActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2071945003")) {
            iSurgeon.surgeon$dispatch("-2071945003", new Object[]{this, view});
        } else {
            this.a.onBackPressed();
        }
    }
}
