package com.aliexpress.sky.user.ui.newloginandregister.view;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class t1 implements m61.i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyVerifyForBindFragment a;

    public t1(SkyVerifyForBindFragment skyVerifyForBindFragment) {
        this.a = skyVerifyForBindFragment;
    }

    @Override // m61.i
    public final void a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1510055868")) {
            iSurgeon.surgeon$dispatch("-1510055868", new Object[]{this, str});
        } else {
            this.a.T2(str);
        }
    }

    @Override // m61.i
    public final void onSuccess(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-534666310")) {
            iSurgeon.surgeon$dispatch("-534666310", new Object[]{this, str});
        } else {
            this.a.i.safeTicket = str;
        }
    }
}
