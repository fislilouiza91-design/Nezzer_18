package com.aliexpress.module.traffic;

import android.app.Application;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.app.BaseApplication;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class k0 implements BaseApplication.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.service.app.BaseApplication.c
    public final void onApplicationEnterBackground(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1820637088")) {
            iSurgeon.surgeon$dispatch("-1820637088", new Object[]{this, application});
        } else {
            ib0.a.c().B("traffic_src_app");
        }
    }

    @Override // com.aliexpress.service.app.BaseApplication.c
    public final void onApplicationEnterForeground(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1835853067")) {
            iSurgeon.surgeon$dispatch("-1835853067", new Object[]{this, application});
        }
    }
}
