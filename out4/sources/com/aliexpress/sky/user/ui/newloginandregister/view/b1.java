package com.aliexpress.sky.user.ui.newloginandregister.view;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b1 implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyPhoneVerifyFrameFragment a;

    public b1(SkyPhoneVerifyFrameFragment skyPhoneVerifyFrameFragment) {
        this.a = skyPhoneVerifyFrameFragment;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1746452559")) {
            iSurgeon.surgeon$dispatch("1746452559", new Object[]{this, view});
            return;
        }
        SkyPhoneVerifyFrameFragment skyPhoneVerifyFrameFragment = this.a;
        String inputContent = skyPhoneVerifyFrameFragment.s.getInputContent();
        if (com.aliexpress.service.utils.x.f(inputContent) && inputContent.length() == 6) {
            skyPhoneVerifyFrameFragment.getClass();
            SkyPhoneVerifyFrameFragment.U2(skyPhoneVerifyFrameFragment, inputContent);
        }
    }
}
