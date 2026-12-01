package com.aliexpress.android.globalhouyiadapter;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.norm.IModuleSwitchAdapter;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class u implements IModuleSwitchAdapter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.android.globalhouyi.norm.IModuleSwitchAdapter
    public final boolean isFileHelperFixEnable() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1364300905") ? ((Boolean) iSurgeon.surgeon$dispatch("1364300905", new Object[]{this})).booleanValue() : r.b();
    }

    @Override // com.aliexpress.android.globalhouyi.norm.IModuleSwitchAdapter
    public final boolean isPreDealTriggerEnable() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1213468495")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1213468495", new Object[]{this})).booleanValue();
        }
        return false;
    }

    @Override // com.aliexpress.android.globalhouyi.norm.IModuleSwitchAdapter
    public final boolean isReopenPopEnable() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-653972768")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-653972768", new Object[]{this})).booleanValue();
        }
        return false;
    }
}
