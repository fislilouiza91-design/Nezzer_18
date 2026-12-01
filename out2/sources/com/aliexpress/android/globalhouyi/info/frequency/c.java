package com.aliexpress.android.globalhouyi.info.frequency;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.norm.IModuleSwitchAdapter;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.List;
import t30.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c extends FrequencyManager implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class a {
        public static final c a = new c();
    }

    public static b r() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "150113382")) {
            return (b) iSurgeon.surgeon$dispatch("150113382", new Object[0]);
        }
        if (!PopLayer.m().x()) {
            return e.b();
        }
        IModuleSwitchAdapter iModuleSwitchAdapterC = x20.a.f().c();
        return (iModuleSwitchAdapterC == null || !iModuleSwitchAdapterC.isFileHelperFixEnable()) ? a.a : d.j();
    }

    @Override // com.aliexpress.android.globalhouyi.info.frequency.b
    public final int checkConfigFrequencyInfo(BaseConfigItem baseConfigItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-649173404")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-649173404", new Object[]{this, baseConfigItem})).intValue();
        }
        if (baseConfigItem == null || baseConfigItem.freq == null) {
            return -1;
        }
        String strQ = q(baseConfigItem.isIncremental());
        String str = baseConfigItem.indexID;
        long startTimeStamp = baseConfigItem.getStartTimeStamp();
        long jF = PopLayer.m().f();
        BaseConfigItem.FrequencyConfigInfo frequencyConfigInfo = baseConfigItem.freq;
        return k(strQ, str, startTimeStamp, jF, frequencyConfigInfo.freqSecs, frequencyConfigInfo.freqMaxCount, frequencyConfigInfo.freqFirstOffset, frequencyConfigInfo.freqEnableSection, frequencyConfigInfo.freqIntervalSecs);
    }

    @Override // com.aliexpress.android.globalhouyi.info.frequency.b
    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-164540013")) {
            iSurgeon.surgeon$dispatch("-164540013", new Object[]{this});
            return;
        }
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(q(true));
            arrayList.add(q(false));
            l(arrayList);
        } catch (Exception e) {
            j.b("PopFrequencyInfoFileHelper_clearFrequencyInfo", e);
        }
    }

    @Override // b30.a
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "971091267") ? (String) iSurgeon.surgeon$dispatch("971091267", new Object[]{this}) : "global_houyi_frequency_page";
    }

    @Override // com.aliexpress.android.globalhouyi.info.frequency.b
    public final FrequencyManager.FrequencyInfo getFrequencyInfo(BaseConfigItem baseConfigItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-642290088") ? (FrequencyManager.FrequencyInfo) iSurgeon.surgeon$dispatch("-642290088", new Object[]{this, baseConfigItem}) : m(q(baseConfigItem.isIncremental()), baseConfigItem.indexID);
    }

    @Override // com.aliexpress.android.globalhouyi.info.frequency.b
    public final void putFrequencyInfos(List<BaseConfigItem> list, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-952517695")) {
            iSurgeon.surgeon$dispatch("-952517695", new Object[]{this, list, Boolean.valueOf(z)});
            return;
        }
        if (list == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (BaseConfigItem baseConfigItem : list) {
            BaseConfigItem.FrequencyConfigInfo frequencyConfigInfo = baseConfigItem.freq;
            if (frequencyConfigInfo != null && n(frequencyConfigInfo.freqSecs, frequencyConfigInfo.freqIntervalSecs)) {
                arrayList.add(baseConfigItem.indexID);
            }
        }
        o(q(z), arrayList);
    }

    public final String q(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "166001953")) {
            return (String) iSurgeon.surgeon$dispatch("166001953", new Object[]{this, Boolean.valueOf(z)});
        }
        return "config_frequency_info".concat(z ? "_incremental" : InitSecurityBridge.BLANK_STRING);
    }

    @Override // com.aliexpress.android.globalhouyi.info.frequency.b
    public final boolean updateConfigFrequencyInfo(BaseConfigItem baseConfigItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "349389546")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("349389546", new Object[]{this, baseConfigItem})).booleanValue();
        }
        if (baseConfigItem != null && baseConfigItem.freq != null) {
            String strQ = q(baseConfigItem.isIncremental());
            String str = baseConfigItem.indexID;
            long startTimeStamp = baseConfigItem.getStartTimeStamp();
            long jF = PopLayer.m().f();
            BaseConfigItem.FrequencyConfigInfo frequencyConfigInfo = baseConfigItem.freq;
            if (p(frequencyConfigInfo.freqMaxCount, strQ, str, startTimeStamp, jF, frequencyConfigInfo.freqSecs, frequencyConfigInfo.freqIntervalSecs) == 0) {
                return true;
            }
        }
        return false;
    }
}
