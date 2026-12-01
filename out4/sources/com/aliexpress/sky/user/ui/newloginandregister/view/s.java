package com.aliexpress.sky.user.ui.newloginandregister.view;

import android.view.View;
import android.widget.EditText;
import com.alibaba.sky.auth.user.pojo.EmailVerifyRequestParams;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class s implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyEmailVerifyFrameFragmentV2 a;

    public s(SkyEmailVerifyFrameFragmentV2 skyEmailVerifyFrameFragmentV2) {
        this.a = skyEmailVerifyFrameFragmentV2;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "880838134")) {
            iSurgeon.surgeon$dispatch("880838134", new Object[]{this, view});
            return;
        }
        SkyEmailVerifyFrameFragmentV2 skyEmailVerifyFrameFragmentV2 = this.a;
        EmailVerifyRequestParams emailVerifyRequestParams = skyEmailVerifyFrameFragmentV2.h;
        if (emailVerifyRequestParams != null) {
            if (emailVerifyRequestParams.isLogin) {
                com.aliexpress.sky.user.util.c0.n(skyEmailVerifyFrameFragmentV2.getPage(), "login_email_check_resend", ke.i.j(skyEmailVerifyFrameFragmentV2, skyEmailVerifyFrameFragmentV2.getSPM_B(), "resendcode", ""), new HashMap());
            } else {
                com.aliexpress.sky.user.util.c0.n(skyEmailVerifyFrameFragmentV2.getPage(), "register_email_check_resend", ke.i.j(skyEmailVerifyFrameFragmentV2, skyEmailVerifyFrameFragmentV2.getSPM_B(), "resendcode", ""), new HashMap());
            }
        }
        SkyEmailVerifyFrameFragmentV2.Q2(skyEmailVerifyFrameFragmentV2);
        skyEmailVerifyFrameFragmentV2.i.start();
        skyEmailVerifyFrameFragmentV2.l.clearInputContent();
        skyEmailVerifyFrameFragmentV2.o.setEnabled(false);
        skyEmailVerifyFrameFragmentV2.n.setClickable(false);
        EditText editText = skyEmailVerifyFrameFragmentV2.l.getEditText();
        editText.setFocusable(true);
        editText.requestFocus();
    }
}
