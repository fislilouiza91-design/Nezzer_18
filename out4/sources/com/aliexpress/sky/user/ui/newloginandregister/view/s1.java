package com.aliexpress.sky.user.ui.newloginandregister.view;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.agoo.control.data.RegisterDO;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class s1 implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyPhoneVerifyFrameFragment a;

    public s1(SkyPhoneVerifyFrameFragment skyPhoneVerifyFrameFragment) {
        this.a = skyPhoneVerifyFrameFragment;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1933133218")) {
            iSurgeon.surgeon$dispatch("1933133218", new Object[]{this, view});
            return;
        }
        SkyPhoneVerifyFrameFragment skyPhoneVerifyFrameFragment = this.a;
        if ("login".equals(skyPhoneVerifyFrameFragment.y)) {
            com.aliexpress.sky.user.util.c0.n("Login_Phone_SMS_Login", "AEMember_signin_phone_editphone_clk", skyPhoneVerifyFrameFragment.getSPM_A() + ".phonesmslogin.modifyphone.0", null);
        } else if (RegisterDO.JSON_CMD_REGISTER.equals(skyPhoneVerifyFrameFragment.y)) {
            com.aliexpress.sky.user.util.c0.n("Register_Phone_SMS_Register", "AEMember_register_phone_modifyphone_clk", skyPhoneVerifyFrameFragment.getSPM_A() + ".phonesmsregister.modifyphone.0", null);
        } else {
            com.aliexpress.sky.user.util.c0.n("Login_Phone_SMS_Bind", "AEMember_bind_phone_modifyphone_clk", skyPhoneVerifyFrameFragment.getSPM_A() + ".phonesmsbind.modifyphone.0", null);
        }
        FragmentActivity activity = skyPhoneVerifyFrameFragment.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }
}
