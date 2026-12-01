package com.aliexpress.sky.user.ui.newloginandregister.view;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.widgets.verifyPhoneNumWidget.MobileNumberVerificationCodeView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class x1 implements MobileNumberVerificationCodeView.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyVerifyForBindFragment a;

    public x1(SkyVerifyForBindFragment skyVerifyForBindFragment) {
        this.a = skyVerifyForBindFragment;
    }

    @Override // com.aliexpress.sky.user.widgets.verifyPhoneNumWidget.MobileNumberVerificationCodeView.b
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-765728484")) {
            iSurgeon.surgeon$dispatch("-765728484", new Object[]{this});
            return;
        }
        SkyVerifyForBindFragment skyVerifyForBindFragment = this.a;
        if (skyVerifyForBindFragment.n.getVisibility() == 0) {
            skyVerifyForBindFragment.n.setVisibility(8);
        }
        skyVerifyForBindFragment.p.setEnabled(false);
        skyVerifyForBindFragment.p.setBackgroundResource(2131234162);
    }

    @Override // com.aliexpress.sky.user.widgets.verifyPhoneNumWidget.MobileNumberVerificationCodeView.b
    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "153655847")) {
            iSurgeon.surgeon$dispatch("153655847", new Object[]{this});
            return;
        }
        SkyVerifyForBindFragment skyVerifyForBindFragment = this.a;
        if (skyVerifyForBindFragment.m.getInputContent() == null || skyVerifyForBindFragment.m.getInputContent().length() != skyVerifyForBindFragment.h) {
            skyVerifyForBindFragment.p.setEnabled(false);
            skyVerifyForBindFragment.p.setBackgroundResource(2131234162);
        } else {
            skyVerifyForBindFragment.p.setEnabled(true);
            skyVerifyForBindFragment.p.setBackgroundResource(2131234149);
            skyVerifyForBindFragment.R2(skyVerifyForBindFragment.m.getEditText());
            SkyVerifyForBindFragment.O2(skyVerifyForBindFragment);
        }
    }
}
