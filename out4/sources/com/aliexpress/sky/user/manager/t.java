package com.aliexpress.sky.user.manager;

import com.alibaba.sky.auth.user.pojo.LoginConfigs;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class t implements zl.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyConfigManager a;

    public t(SkyConfigManager skyConfigManager) {
        this.a = skyConfigManager;
    }

    public final void a(LoginConfigs loginConfigs) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-547710693")) {
            iSurgeon.surgeon$dispatch("-547710693", new Object[]{this, loginConfigs});
        } else {
            SkyConfigManager.d(this.a, loginConfigs);
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-558351990")) {
            iSurgeon.surgeon$dispatch("-558351990", new Object[]{this});
        }
    }
}
