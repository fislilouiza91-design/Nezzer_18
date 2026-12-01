package com.aliexpress.android.globalhouyiadapter;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.layermanager.PopRequest;
import com.aliexpress.android.globalhouyi.norm.ICheckValidConfigAdapter;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements ICheckValidConfigAdapter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.android.globalhouyi.norm.ICheckValidConfigAdapter
    public final void onCheckFailed(BaseConfigItem baseConfigItem, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1863875330")) {
            iSurgeon.surgeon$dispatch("1863875330", new Object[]{this, baseConfigItem, str});
            return;
        }
        b40.f.h(baseConfigItem, "Failed_" + str);
    }

    @Override // com.aliexpress.android.globalhouyi.norm.ICheckValidConfigAdapter
    public final void onCheckPassed(BaseConfigItem baseConfigItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2124471253")) {
            iSurgeon.surgeon$dispatch("-2124471253", new Object[]{this, baseConfigItem});
        } else {
            b40.f.i(baseConfigItem);
        }
    }

    @Override // com.aliexpress.android.globalhouyi.norm.ICheckValidConfigAdapter
    public final void onCheckFailed(PopRequest popRequest, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "978755124")) {
            iSurgeon.surgeon$dispatch("978755124", new Object[]{this, popRequest, str});
            return;
        }
        b40.f.g(popRequest, "Failed_" + str, null);
    }

    @Override // com.aliexpress.android.globalhouyi.norm.ICheckValidConfigAdapter
    public final void onCheckFailed(PopRequest popRequest, String str, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "533499601")) {
            iSurgeon.surgeon$dispatch("533499601", new Object[]{this, popRequest, str, map});
            return;
        }
        b40.f.g(popRequest, "Failed_" + str, map);
    }
}
