package com.aliexpress.sky.user.ui.newloginandregister.view;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.widgets.verifyPhoneNumWidget.MobileNumberVerificationCodeView;
import com.taobao.orange.OrangeConfig;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class q implements MobileNumberVerificationCodeView.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyEmailVerifyFrameFragmentV2 a;

    public q(SkyEmailVerifyFrameFragmentV2 skyEmailVerifyFrameFragmentV2) {
        this.a = skyEmailVerifyFrameFragmentV2;
    }

    @Override // com.aliexpress.sky.user.widgets.verifyPhoneNumWidget.MobileNumberVerificationCodeView.b
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1190742613")) {
            iSurgeon.surgeon$dispatch("1190742613", new Object[]{this});
            return;
        }
        SkyEmailVerifyFrameFragmentV2 skyEmailVerifyFrameFragmentV2 = this.a;
        if (skyEmailVerifyFrameFragmentV2.m.getVisibility() == 0) {
            skyEmailVerifyFrameFragmentV2.m.setVisibility(8);
        }
        skyEmailVerifyFrameFragmentV2.o.setEnabled(false);
        skyEmailVerifyFrameFragmentV2.o.setBackgroundResource(2131234162);
    }

    @Override // com.aliexpress.sky.user.widgets.verifyPhoneNumWidget.MobileNumberVerificationCodeView.b
    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2110126944")) {
            iSurgeon.surgeon$dispatch("2110126944", new Object[]{this});
            return;
        }
        SkyEmailVerifyFrameFragmentV2 skyEmailVerifyFrameFragmentV2 = this.a;
        if (skyEmailVerifyFrameFragmentV2.l.getInputContent() == null || skyEmailVerifyFrameFragmentV2.l.getInputContent().length() != 4) {
            skyEmailVerifyFrameFragmentV2.o.setEnabled(false);
            skyEmailVerifyFrameFragmentV2.o.setBackgroundResource(2131234162);
            return;
        }
        skyEmailVerifyFrameFragmentV2.o.setEnabled(true);
        if (OrangeConfig.getInstance().getConfig("ae_sky_ui", "newUICountryList", "US,SA,AE,QA,KW,BH,OM").contains(tg0.e.q().g())) {
            skyEmailVerifyFrameFragmentV2.o.setBackgroundResource(2131234149);
        } else {
            skyEmailVerifyFrameFragmentV2.o.setBackgroundResource(2131234173);
        }
        skyEmailVerifyFrameFragmentV2.R2(skyEmailVerifyFrameFragmentV2.l.getEditText());
        SkyEmailVerifyFrameFragmentV2.P2(skyEmailVerifyFrameFragmentV2);
    }
}
