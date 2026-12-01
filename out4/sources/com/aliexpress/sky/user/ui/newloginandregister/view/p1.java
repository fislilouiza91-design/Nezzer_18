package com.aliexpress.sky.user.ui.newloginandregister.view;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class p1 implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyPhoneVerifyFrameFragment a;

    public p1(SkyPhoneVerifyFrameFragment skyPhoneVerifyFrameFragment) {
        this.a = skyPhoneVerifyFrameFragment;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-626489851")) {
            iSurgeon.surgeon$dispatch("-626489851", new Object[]{this, view});
            return;
        }
        SkyPhoneVerifyFrameFragment skyPhoneVerifyFrameFragment = this.a;
        if (skyPhoneVerifyFrameFragment.getActivity() != null) {
            skyPhoneVerifyFrameFragment.getActivity().onBackPressed();
        }
    }
}
