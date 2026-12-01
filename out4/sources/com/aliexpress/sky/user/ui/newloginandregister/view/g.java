package com.aliexpress.sky.user.ui.newloginandregister.view;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyBindPhoneFragment a;

    public g(SkyBindPhoneFragment skyBindPhoneFragment) {
        this.a = skyBindPhoneFragment;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "968690156")) {
            iSurgeon.surgeon$dispatch("968690156", new Object[]{this, view});
            return;
        }
        SkyBindPhoneFragment skyBindPhoneFragment = this.a;
        com.aliexpress.sky.user.util.c0.o(skyBindPhoneFragment.getPage(), "bind_phone_close", null);
        skyBindPhoneFragment.getHostActivity().finish();
    }
}
