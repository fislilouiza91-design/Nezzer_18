package com.aliexpress.framework.api.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class AddressNodesResult {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int VERSION = 2;
    public ArrayList<AddressNode> hotCountries;
    public AddressI18nMap i18nMap;
    public ArrayList<AddressNode> result;

    public ArrayList<AddressNode> getHotCountries() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1907563348") ? (ArrayList) iSurgeon.surgeon$dispatch("1907563348", new Object[]{this}) : this.hotCountries;
    }

    public ArrayList<AddressNode> getResult() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2054466654") ? (ArrayList) iSurgeon.surgeon$dispatch("2054466654", new Object[]{this}) : this.result;
    }

    public void setHotCountries(ArrayList<AddressNode> arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1507256444")) {
            iSurgeon.surgeon$dispatch("1507256444", new Object[]{this, arrayList});
        } else {
            this.hotCountries = arrayList;
        }
    }

    public void setResult(ArrayList<AddressNode> arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-480726606")) {
            iSurgeon.surgeon$dispatch("-480726606", new Object[]{this, arrayList});
        } else {
            this.result = arrayList;
        }
    }
}
