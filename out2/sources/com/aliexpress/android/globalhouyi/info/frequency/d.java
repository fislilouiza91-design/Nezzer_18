package com.aliexpress.android.globalhouyi.info.frequency;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.List;
import t30.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d extends com.aliexpress.android.globalhouyi.info.frequency.a implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class a {
        public static final d a = new d();
    }

    public static b j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-33967426") ? (b) iSurgeon.surgeon$dispatch("-33967426", new Object[0]) : a.a;
    }

    @Override // com.aliexpress.android.globalhouyi.info.frequency.a, com.aliexpress.android.globalhouyi.info.frequency.b
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-843512740")) {
            iSurgeon.surgeon$dispatch("-843512740", new Object[]{this});
        } else {
            super.a();
        }
    }

    @Override // com.aliexpress.android.globalhouyi.info.frequency.b
    public final int checkConfigFrequencyInfo(BaseConfigItem baseConfigItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1799852732")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1799852732", new Object[]{this, baseConfigItem})).intValue();
        }
        if (baseConfigItem == null || baseConfigItem.freq == null) {
            return -1;
        }
        String strI = i(baseConfigItem.isIncremental());
        String str = baseConfigItem.indexID;
        long startTimeStamp = baseConfigItem.getStartTimeStamp();
        long jF = PopLayer.m().f();
        BaseConfigItem.FrequencyConfigInfo frequencyConfigInfo = baseConfigItem.freq;
        return b(strI, str, startTimeStamp, jF, frequencyConfigInfo.freqSecs, frequencyConfigInfo.freqMaxCount, frequencyConfigInfo.freqFirstOffset, frequencyConfigInfo.freqEnableSection, frequencyConfigInfo.freqIntervalSecs);
    }

    @Override // com.aliexpress.android.globalhouyi.info.frequency.b
    public final void clearAll() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-441645724")) {
            iSurgeon.surgeon$dispatch("-441645724", new Object[]{this});
        }
    }

    @Override // com.aliexpress.android.globalhouyi.info.frequency.b
    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1404143045")) {
            iSurgeon.surgeon$dispatch("-1404143045", new Object[]{this});
            return;
        }
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(i(true));
            arrayList.add(i(false));
            c(arrayList);
        } catch (Exception e) {
            j.b("PopFrequencyInfoFileHelper_clearFrequencyInfo", e);
        }
    }

    @Override // com.aliexpress.android.globalhouyi.info.frequency.b
    public final FrequencyManager.FrequencyInfo getFrequencyInfo(BaseConfigItem baseConfigItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "965043456") ? (FrequencyManager.FrequencyInfo) iSurgeon.surgeon$dispatch("965043456", new Object[]{this, baseConfigItem}) : e(i(baseConfigItem.isIncremental()), baseConfigItem.indexID);
    }

    public final String i(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-238718007")) {
            return (String) iSurgeon.surgeon$dispatch("-238718007", new Object[]{this, Boolean.valueOf(z)});
        }
        return "config_frequency_info".concat(z ? "_incremental" : InitSecurityBridge.BLANK_STRING);
    }

    @Override // com.aliexpress.android.globalhouyi.info.frequency.b
    public final void putFrequencyInfos(List<BaseConfigItem> list, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "494965865")) {
            iSurgeon.surgeon$dispatch("494965865", new Object[]{this, list, Boolean.valueOf(z)});
            return;
        }
        if (list == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (BaseConfigItem baseConfigItem : list) {
            BaseConfigItem.FrequencyConfigInfo frequencyConfigInfo = baseConfigItem.freq;
            if (frequencyConfigInfo != null && f(frequencyConfigInfo.freqSecs, frequencyConfigInfo.freqIntervalSecs)) {
                arrayList.add(baseConfigItem.indexID);
            }
        }
        g(i(z), arrayList);
    }

    @Override // com.aliexpress.android.globalhouyi.info.frequency.b
    public final boolean updateConfigFrequencyInfo(BaseConfigItem baseConfigItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1040211566")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1040211566", new Object[]{this, baseConfigItem})).booleanValue();
        }
        if (baseConfigItem != null && baseConfigItem.freq != null) {
            String strI = i(baseConfigItem.isIncremental());
            String str = baseConfigItem.indexID;
            long startTimeStamp = baseConfigItem.getStartTimeStamp();
            long jF = PopLayer.m().f();
            BaseConfigItem.FrequencyConfigInfo frequencyConfigInfo = baseConfigItem.freq;
            if (h(frequencyConfigInfo.freqMaxCount, strI, str, startTimeStamp, jF, frequencyConfigInfo.freqSecs, frequencyConfigInfo.freqIntervalSecs) == 0) {
                return true;
            }
        }
        return false;
    }
}
