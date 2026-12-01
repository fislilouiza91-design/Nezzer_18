package com.aliexpress.sky.user.ui.newloginandregister.view;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyBindPhoneFragment a;

    public h(SkyBindPhoneFragment skyBindPhoneFragment) {
        this.a = skyBindPhoneFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-500096443")) {
            iSurgeon.surgeon$dispatch("-500096443", new Object[]{this});
            return;
        }
        SkyBindPhoneFragment skyBindPhoneFragment = this.a;
        skyBindPhoneFragment.V2();
        skyBindPhoneFragment.m.onEditing();
        skyBindPhoneFragment.n.setVisibility(8);
    }
}
