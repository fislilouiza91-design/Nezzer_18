package com.aliexpress.android.countryregion.sdk;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final IRegionEntryApplication a;
    public final IRegionEntryApplication.IRegionTaskInfo b;

    public b(IRegionEntryApplication iRegionEntryApplication, IRegionEntryApplication.IRegionTaskInfo iRegionTaskInfo) {
        Objects.requireNonNull(iRegionTaskInfo, "taskInfo must not be null");
        this.a = iRegionEntryApplication;
        this.b = iRegionTaskInfo;
    }

    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-500735275")) {
            return (String) iSurgeon.surgeon$dispatch("-500735275", new Object[]{this});
        }
        return "RegionEntryAppPOJO{entryApp=" + this.a + ", taskInfo=" + this.b + ", onAppCreateTaskExecuted=false, onAppBootFinishedTaskExecuted=false}";
    }
}
