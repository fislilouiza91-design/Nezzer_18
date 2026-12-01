package com.aliexpress.sky.user.manager;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class s implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyConfigManager a;

    public s(SkyConfigManager skyConfigManager) {
        this.a = skyConfigManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1451323098")) {
            iSurgeon.surgeon$dispatch("1451323098", new Object[]{this});
            return;
        }
        if (!pl.a.h().o()) {
            AEApp aEApp = com.aidc.immortal.a.a;
            SkyConfigManager skyConfigManager = this.a;
            if (SkyConfigManager.b(skyConfigManager, aEApp)) {
                skyConfigManager.r(true, null);
            }
            com.aliexpress.sky.user.util.b.d();
        }
        com.alibaba.sky.auth.snsuser.ui.a.a.e();
    }
}
