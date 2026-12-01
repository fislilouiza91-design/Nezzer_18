package com.aliexpress.sky.user.manager;

import com.alibaba.sky.auth.user.pojo.LoginConfigs;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.service.nav.Nav;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ c a;

    public d(c cVar) {
        this.a = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "478239439")) {
            iSurgeon.surgeon$dispatch("478239439", new Object[]{this});
            return;
        }
        c cVar = this.a;
        LoginConfigs.RegisterFinishBenefits registerFinishBenefits = cVar.a;
        if (registerFinishBenefits != null && registerFinishBenefits.isDisplay() && com.aliexpress.service.utils.x.f(cVar.a.getBenefitsPageUrl())) {
            Nav.d(PopLayer.m().r()).z(cVar.a.getBenefitsPageUrl());
        }
    }
}
