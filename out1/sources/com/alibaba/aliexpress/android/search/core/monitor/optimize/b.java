package com.alibaba.aliexpress.android.search.core.monitor.optimize;

import com.ahe.android.hybridengine.AHERootView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final AHERootView a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2055869155")) {
            return (AHERootView) iSurgeon.surgeon$dispatch("2055869155", new Object[]{this});
        }
        return null;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1873571760") ? (String) iSurgeon.surgeon$dispatch("-1873571760", new Object[]{this}) : "CacheViewInfo{position=0, aheView=null, templateName='null', dxUserContext=null}";
    }
}
