package com.aliexpress.component.countrypickerv3.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.countrypickerv3.weight.RegionListView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class ZipCodeRegionData extends RegionListView.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private final String zipCode;

    public ZipCodeRegionData(String str) {
        this.zipCode = str;
    }

    @Override // com.aliexpress.component.countrypickerv3.weight.RegionListView.c
    public String getC() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-437621800") ? (String) iSurgeon.surgeon$dispatch("-437621800", new Object[]{this}) : this.zipCode;
    }

    @Override // com.aliexpress.component.countrypickerv3.weight.RegionListView.c
    public int getCountryFlagRes() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1405880244")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1405880244", new Object[]{this})).intValue();
        }
        return 0;
    }

    @Override // com.aliexpress.component.countrypickerv3.weight.RegionListView.c
    public Object getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "291158429") ? iSurgeon.surgeon$dispatch("291158429", new Object[]{this}) : this.zipCode;
    }

    @Override // com.aliexpress.component.countrypickerv3.weight.RegionListView.c
    public String getN() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1887238243") ? (String) iSurgeon.surgeon$dispatch("1887238243", new Object[]{this}) : this.zipCode;
    }
}
