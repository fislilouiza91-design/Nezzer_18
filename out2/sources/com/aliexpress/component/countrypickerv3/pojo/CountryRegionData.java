package com.aliexpress.component.countrypickerv3.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.pojo.Country;
import com.aliexpress.component.countrypickerv3.weight.RegionListView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class CountryRegionData extends RegionListView.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private final Country country;

    public CountryRegionData(Country country) {
        this.country = country;
    }

    @Override // com.aliexpress.component.countrypickerv3.weight.RegionListView.c
    public String getC() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1556681024") ? (String) iSurgeon.surgeon$dispatch("-1556681024", new Object[]{this}) : this.country.getC();
    }

    public Country getCountry() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "790812600") ? (Country) iSurgeon.surgeon$dispatch("790812600", new Object[]{this}) : this.country;
    }

    @Override // com.aliexpress.component.countrypickerv3.weight.RegionListView.c
    public int getCountryFlagRes() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1537327460") ? ((Integer) iSurgeon.surgeon$dispatch("-1537327460", new Object[]{this})).intValue() : this.country.getCountryFlagRes();
    }

    @Override // com.aliexpress.component.countrypickerv3.weight.RegionListView.c
    public Object getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-66032203") ? iSurgeon.surgeon$dispatch("-66032203", new Object[]{this}) : this.country;
    }

    @Override // com.aliexpress.component.countrypickerv3.weight.RegionListView.c
    public String getN() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "768179019") ? (String) iSurgeon.surgeon$dispatch("768179019", new Object[]{this}) : this.country.getN();
    }
}
