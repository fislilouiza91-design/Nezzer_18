package com.aliexpress.aepageflash;

import android.app.Application;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.app.BaseApplication;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements BaseApplication.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ PageFlashCenter a;

    public b(PageFlashCenter pageFlashCenter) {
        this.a = pageFlashCenter;
    }

    public final void onApplicationEnterBackground(@Nullable Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1366804394")) {
            iSurgeon.surgeon$dispatch("1366804394", new Object[]{this, application});
        } else {
            PageFlashCenter.a(this.a);
        }
    }

    public final void onApplicationEnterForeground(@Nullable Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1351588415")) {
            iSurgeon.surgeon$dispatch("1351588415", new Object[]{this, application});
        } else {
            this.a.u();
        }
    }
}
