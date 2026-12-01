package com.aliexpress.component.countrypickerv3.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.countrypickerv3.weight.RegionListView;
import com.aliexpress.framework.api.pojo.AddressNode;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AreaNodeData extends RegionListView.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private final AddressNode node;

    public AreaNodeData(AddressNode addressNode) {
        this.node = addressNode;
    }

    @Override // com.aliexpress.component.countrypickerv3.weight.RegionListView.c
    public String getC() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1616884191") ? (String) iSurgeon.surgeon$dispatch("1616884191", new Object[]{this}) : this.node.getCode();
    }

    @Override // com.aliexpress.component.countrypickerv3.weight.RegionListView.c
    public int getCountryFlagRes() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1466657083")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1466657083", new Object[]{this})).intValue();
        }
        return 0;
    }

    @Override // com.aliexpress.component.countrypickerv3.weight.RegionListView.c
    public Object getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1499798986") ? iSurgeon.surgeon$dispatch("-1499798986", new Object[]{this}) : this.node;
    }

    @Override // com.aliexpress.component.countrypickerv3.weight.RegionListView.c
    public String getN() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-353223062") ? (String) iSurgeon.surgeon$dispatch("-353223062", new Object[]{this}) : this.node.getName();
    }

    public AddressNode getNode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-597271915") ? (AddressNode) iSurgeon.surgeon$dispatch("-597271915", new Object[]{this}) : this.node;
    }
}
