package com.aliexpress.android.globalhouyi.info.increment;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements com.aliexpress.android.globalhouyi.info.increment.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class a {
        public static final c a = new c();
    }

    public static c b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "995655602") ? (c) iSurgeon.surgeon$dispatch("995655602", new Object[0]) : a.a;
    }

    @Override // com.aliexpress.android.globalhouyi.info.increment.a
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1782946367")) {
            iSurgeon.surgeon$dispatch("-1782946367", new Object[]{this});
        }
    }

    @Override // com.aliexpress.android.globalhouyi.info.increment.a
    public final long getIncrementMaxEffectTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-462921448") ? ((Long) iSurgeon.surgeon$dispatch("-462921448", new Object[]{this})).longValue() : y20.a.X().D();
    }

    @Override // com.aliexpress.android.globalhouyi.info.increment.a
    public final boolean isIncrementEnable() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1740017207") ? ((Boolean) iSurgeon.surgeon$dispatch("-1740017207", new Object[]{this})).booleanValue() : y20.a.X().d0();
    }

    @Override // com.aliexpress.android.globalhouyi.info.increment.a
    public final void putIncrementalConfigs(List<BaseConfigItem> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-895977064")) {
            iSurgeon.surgeon$dispatch("-895977064", new Object[]{this, list});
        } else {
            y20.a.X().r0(list);
        }
    }
}
