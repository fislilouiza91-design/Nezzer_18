package com.aliexpress.sky.user.ui.newloginandregister.view;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class q1 implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyPhoneVerifyFrameFragment a;

    public q1(SkyPhoneVerifyFrameFragment skyPhoneVerifyFrameFragment) {
        this.a = skyPhoneVerifyFrameFragment;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1658373604")) {
            iSurgeon.surgeon$dispatch("1658373604", new Object[]{this, view});
            return;
        }
        StringBuilder sb = new StringBuilder();
        SkyPhoneVerifyFrameFragment skyPhoneVerifyFrameFragment = this.a;
        sb.append(skyPhoneVerifyFrameFragment.getSPM_A());
        sb.append(".phonesmslogin.instead.0");
        com.aliexpress.sky.user.util.c0.n("Login_Phone_SMS_Login", "AEMember_signin_phone_password_instead_clk", sb.toString(), null);
        FragmentActivity activity = skyPhoneVerifyFrameFragment.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }
}
