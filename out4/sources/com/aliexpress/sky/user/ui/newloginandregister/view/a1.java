package com.aliexpress.sky.user.ui.newloginandregister.view;

import android.view.View;
import android.widget.EditText;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.agoo.control.data.RegisterDO;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a1 implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyPhoneVerifyFrameFragment a;

    public a1(SkyPhoneVerifyFrameFragment skyPhoneVerifyFrameFragment) {
        this.a = skyPhoneVerifyFrameFragment;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-538410896")) {
            iSurgeon.surgeon$dispatch("-538410896", new Object[]{this, view});
            return;
        }
        SkyPhoneVerifyFrameFragment skyPhoneVerifyFrameFragment = this.a;
        if (RegisterDO.JSON_CMD_REGISTER.equals(skyPhoneVerifyFrameFragment.y)) {
            SkyPhoneVerifyFrameFragment.P2(skyPhoneVerifyFrameFragment);
            aj1.j.c(skyPhoneVerifyFrameFragment.getPage(), "register_phone_check_resend", null);
        } else if ("login".equals(skyPhoneVerifyFrameFragment.y)) {
            skyPhoneVerifyFrameFragment.a3(true);
            aj1.j.c(skyPhoneVerifyFrameFragment.getPage(), "login_phone_check_resend", null);
        } else {
            aj1.j.c(skyPhoneVerifyFrameFragment.getPage(), "verify_phone_check_resend", null);
            SkyPhoneVerifyFrameFragment.Q2(skyPhoneVerifyFrameFragment);
        }
        skyPhoneVerifyFrameFragment.o.start();
        skyPhoneVerifyFrameFragment.s.clearInputContent();
        skyPhoneVerifyFrameFragment.v.setEnabled(false);
        skyPhoneVerifyFrameFragment.u.setClickable(false);
        EditText editText = skyPhoneVerifyFrameFragment.s.getEditText();
        editText.setFocusable(true);
        editText.requestFocus();
    }
}
