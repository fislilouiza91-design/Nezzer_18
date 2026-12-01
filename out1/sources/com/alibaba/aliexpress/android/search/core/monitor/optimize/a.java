package com.alibaba.aliexpress.android.search.core.monitor.optimize;

import com.ahe.android.hybridengine.AHERootView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-378361466")) {
            return (String) iSurgeon.surgeon$dispatch("-378361466", new Object[]{this});
        }
        return null;
    }

    @Nullable
    public final AHERootView b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1582031607")) {
            return (AHERootView) iSurgeon.surgeon$dispatch("-1582031607", new Object[]{this});
        }
        return null;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "683629052") ? (String) iSurgeon.surgeon$dispatch("683629052", new Object[]{this}) : "CacheViewInfo{, aheView=null, templateName='null'}";
    }
}
