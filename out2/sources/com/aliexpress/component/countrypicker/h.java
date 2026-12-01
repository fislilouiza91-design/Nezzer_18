package com.aliexpress.component.countrypicker;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h implements d61.b<Boolean> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ ProvinceCitySelectActivity a;

    public h(ProvinceCitySelectActivity provinceCitySelectActivity) {
        this.a = provinceCitySelectActivity;
    }

    public final void a(d61.a<Boolean> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-579599289")) {
            iSurgeon.surgeon$dispatch("-579599289", new Object[]{this, aVar});
        } else {
            this.a.B.sendEmptyMessage(1);
        }
    }

    public final void b(d61.a<Boolean> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2145318478")) {
            iSurgeon.surgeon$dispatch("2145318478", new Object[]{this, aVar});
            return;
        }
        ProvinceCitySelectActivity provinceCitySelectActivity = this.a;
        if (provinceCitySelectActivity.isAlive()) {
            if (aVar.get() == null || !((Boolean) aVar.get()).booleanValue()) {
                provinceCitySelectActivity.B.sendEmptyMessage(3);
            } else {
                provinceCitySelectActivity.B.sendEmptyMessage(2);
                ProvinceCitySelectActivity.access$2600(provinceCitySelectActivity);
            }
        }
    }
}
