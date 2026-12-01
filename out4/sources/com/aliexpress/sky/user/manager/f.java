package com.aliexpress.sky.user.manager;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.service.nav.Nav;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ String a;

    public f(String str) {
        this.a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1158297809")) {
            iSurgeon.surgeon$dispatch("1158297809", new Object[]{this});
            return;
        }
        String str = this.a;
        if (com.aliexpress.service.utils.x.f(str)) {
            Nav.d(PopLayer.m().r()).z(str);
        }
    }
}
