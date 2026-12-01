package com.aliexpress.android.globalhouyi.info.frequency;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class a {
        public static final e a = new e();
    }

    public static e b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1995933403") ? (e) iSurgeon.surgeon$dispatch("-1995933403", new Object[0]) : a.a;
    }

    @Override // com.aliexpress.android.globalhouyi.info.frequency.b
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1506666301")) {
            iSurgeon.surgeon$dispatch("1506666301", new Object[]{this});
        }
    }

    @Override // com.aliexpress.android.globalhouyi.info.frequency.b
    public final int checkConfigFrequencyInfo(BaseConfigItem baseConfigItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-133601093") ? ((Integer) iSurgeon.surgeon$dispatch("-133601093", new Object[]{this, baseConfigItem})).intValue() : y20.a.X().g(baseConfigItem);
    }

    @Override // com.aliexpress.android.globalhouyi.info.frequency.b
    public final void clearAll() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1486913733")) {
            iSurgeon.surgeon$dispatch("1486913733", new Object[]{this});
        }
    }

    @Override // com.aliexpress.android.globalhouyi.info.frequency.b
    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1744048036")) {
            iSurgeon.surgeon$dispatch("-1744048036", new Object[]{this});
        }
    }

    @Override // com.aliexpress.android.globalhouyi.info.frequency.b
    public final FrequencyManager.FrequencyInfo getFrequencyInfo(BaseConfigItem baseConfigItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1404261857") ? (FrequencyManager.FrequencyInfo) iSurgeon.surgeon$dispatch("1404261857", new Object[]{this, baseConfigItem}) : y20.a.X().B(baseConfigItem);
    }

    @Override // com.aliexpress.android.globalhouyi.info.frequency.b
    public final void putFrequencyInfos(List<BaseConfigItem> list, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1585993590")) {
            iSurgeon.surgeon$dispatch("-1585993590", new Object[]{this, list, Boolean.valueOf(z)});
        } else {
            y20.a.X().q0(list, z);
        }
    }

    @Override // com.aliexpress.android.globalhouyi.info.frequency.b
    public final boolean updateConfigFrequencyInfo(BaseConfigItem baseConfigItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-847737997") ? ((Boolean) iSurgeon.surgeon$dispatch("-847737997", new Object[]{this, baseConfigItem})).booleanValue() : y20.a.X().E0(baseConfigItem);
    }
}
