package com.aliexpress.component.countrypicker;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class m implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ ProvinceCitySelectActivity a;

    public m(ProvinceCitySelectActivity provinceCitySelectActivity) {
        this.a = provinceCitySelectActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "212918452")) {
            iSurgeon.surgeon$dispatch("212918452", new Object[]{this, view});
            return;
        }
        ProvinceCitySelectActivity provinceCitySelectActivity = this.a;
        if (provinceCitySelectActivity.E) {
            provinceCitySelectActivity.E = false;
            ProvinceCitySelectActivity.access$200(provinceCitySelectActivity);
        } else if (provinceCitySelectActivity.F) {
            provinceCitySelectActivity.F = false;
            provinceCitySelectActivity.x();
        }
    }
}
