package com.aliexpress.sky.user.ui.newloginandregister.view;

import com.alibaba.sky.auth.user.pojo.EmailVerifyResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class u implements zl.j<EmailVerifyResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyEmailVerifyFrameFragmentV2 a;

    public u(SkyEmailVerifyFrameFragmentV2 skyEmailVerifyFrameFragmentV2) {
        this.a = skyEmailVerifyFrameFragmentV2;
    }

    public final void onFailed(int i, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "252385254")) {
            iSurgeon.surgeon$dispatch("252385254", new Object[]{this, Integer.valueOf(i), str});
            return;
        }
        HashMap map = new HashMap();
        map.put("errCode", String.valueOf(i));
        map.put("errMsg", str);
        com.aliexpress.sky.user.util.c0.f("AEMember_CPFRegister_VerifyEmailCodeFailed", map);
        this.a.W2(str);
    }

    public final void onSuccess(Object obj) {
        EmailVerifyResult emailVerifyResult = (EmailVerifyResult) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "836103327")) {
            iSurgeon.surgeon$dispatch("836103327", new Object[]{this, emailVerifyResult});
            return;
        }
        SkyEmailVerifyFrameFragmentV2 skyEmailVerifyFrameFragmentV2 = this.a;
        if (skyEmailVerifyFrameFragmentV2.isAdded()) {
            com.aliexpress.sky.user.util.c0.f("AEMember_CPFRegister_VerifyEmailCodeSuccess", new HashMap());
            if (emailVerifyResult == null || emailVerifyResult.getReturnObject() == null) {
                return;
            }
            String phoneVerifySuccessTicket = emailVerifyResult.getReturnObject().getPhoneVerifySuccessTicket();
            skyEmailVerifyFrameFragmentV2.o.setEnabled(true);
            skyEmailVerifyFrameFragmentV2.s.setVisibility(8);
            skyEmailVerifyFrameFragmentV2.t.setVisibility(0);
            skyEmailVerifyFrameFragmentV2.X2(phoneVerifySuccessTicket);
        }
    }
}
