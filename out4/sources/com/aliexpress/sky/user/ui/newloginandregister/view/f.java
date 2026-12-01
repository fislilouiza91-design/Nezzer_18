package com.aliexpress.sky.user.ui.newloginandregister.view;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.util.ToastUtil;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyBindPhoneFragment a;

    public f(SkyBindPhoneFragment skyBindPhoneFragment) {
        this.a = skyBindPhoneFragment;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1316173299")) {
            iSurgeon.surgeon$dispatch("-1316173299", new Object[]{this, view});
            return;
        }
        boolean zK = k61.o.c().k();
        SkyBindPhoneFragment skyBindPhoneFragment = this.a;
        if (!zK) {
            ToastUtil.b(com.aidc.immortal.a.a, 0, skyBindPhoneFragment.getString(2131886172));
            return;
        }
        com.aliexpress.sky.user.util.c0.o(skyBindPhoneFragment.getPage(), "send_sms_clk", null);
        skyBindPhoneFragment.m.clearFocus();
        skyBindPhoneFragment.X2();
        SkyBindPhoneFragment.Q2(skyBindPhoneFragment);
    }
}
