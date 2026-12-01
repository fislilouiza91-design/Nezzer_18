package com.aliexpress.sky.user.ui.newloginandregister.view;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.widgets.verifyPhoneNumWidget.MobileNumberVerificationCodeView;
import com.taobao.orange.OrangeConfig;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class r1 implements MobileNumberVerificationCodeView.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyPhoneVerifyFrameFragment a;

    public r1(SkyPhoneVerifyFrameFragment skyPhoneVerifyFrameFragment) {
        this.a = skyPhoneVerifyFrameFragment;
    }

    @Override // com.aliexpress.sky.user.widgets.verifyPhoneNumWidget.MobileNumberVerificationCodeView.b
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "382788842")) {
            iSurgeon.surgeon$dispatch("382788842", new Object[]{this});
            return;
        }
        SkyPhoneVerifyFrameFragment skyPhoneVerifyFrameFragment = this.a;
        if (skyPhoneVerifyFrameFragment.t.getVisibility() == 0) {
            skyPhoneVerifyFrameFragment.t.setVisibility(8);
        }
        skyPhoneVerifyFrameFragment.v.setEnabled(false);
        skyPhoneVerifyFrameFragment.v.setBackgroundResource(2131234162);
    }

    @Override // com.aliexpress.sky.user.widgets.verifyPhoneNumWidget.MobileNumberVerificationCodeView.b
    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1302173173")) {
            iSurgeon.surgeon$dispatch("1302173173", new Object[]{this});
            return;
        }
        SkyPhoneVerifyFrameFragment skyPhoneVerifyFrameFragment = this.a;
        if (skyPhoneVerifyFrameFragment.s.getInputContent() == null || skyPhoneVerifyFrameFragment.s.getInputContent().length() != 6) {
            skyPhoneVerifyFrameFragment.v.setEnabled(false);
            skyPhoneVerifyFrameFragment.v.setBackgroundResource(2131234162);
            return;
        }
        skyPhoneVerifyFrameFragment.v.setEnabled(true);
        if (OrangeConfig.getInstance().getConfig("ae_sky_ui", "newUICountryList", "US,SA,AE,QA,KW,BH,OM").contains(skyPhoneVerifyFrameFragment.getSelectedCountryCode())) {
            skyPhoneVerifyFrameFragment.v.setBackgroundResource(2131234149);
        } else {
            skyPhoneVerifyFrameFragment.v.setBackgroundResource(2131234173);
        }
        skyPhoneVerifyFrameFragment.W2(skyPhoneVerifyFrameFragment.s.getEditText());
        String inputContent = skyPhoneVerifyFrameFragment.s.getInputContent();
        skyPhoneVerifyFrameFragment.getClass();
        SkyPhoneVerifyFrameFragment.U2(skyPhoneVerifyFrameFragment, inputContent);
    }
}
