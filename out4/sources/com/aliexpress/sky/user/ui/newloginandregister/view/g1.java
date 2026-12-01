package com.aliexpress.sky.user.ui.newloginandregister.view;

import com.alibaba.sky.auth.user.pojo.PhoneCheckVerificationCodeResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g1 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyPhoneVerifyFrameFragment a;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ PhoneCheckVerificationCodeResult a;

        public a(PhoneCheckVerificationCodeResult phoneCheckVerificationCodeResult) {
            this.a = phoneCheckVerificationCodeResult;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-389751789")) {
                iSurgeon.surgeon$dispatch("-389751789", new Object[]{this});
                return;
            }
            g1 g1Var = g1.this;
            if (g1Var.a.isAdded()) {
                PhoneCheckVerificationCodeResult phoneCheckVerificationCodeResult = this.a;
                boolean z = phoneCheckVerificationCodeResult.success;
                SkyPhoneVerifyFrameFragment skyPhoneVerifyFrameFragment = g1Var.a;
                if (z) {
                    com.aliexpress.sky.user.util.c0.e(skyPhoneVerifyFrameFragment.getPage(), "AEMember_register_phone_verifyphone_clk_success", null);
                    PhoneCheckVerificationCodeResult.ReturnData returnData = phoneCheckVerificationCodeResult.returnObject;
                    skyPhoneVerifyFrameFragment.h = returnData.safeTicket;
                    skyPhoneVerifyFrameFragment.i = returnData.phoneVerifySuccessTicket;
                    SkyPhoneVerifyFrameFragment.S2(skyPhoneVerifyFrameFragment);
                    return;
                }
                HashMap map = new HashMap();
                map.put("errCode", String.valueOf(phoneCheckVerificationCodeResult.code));
                map.put("errMsg", phoneCheckVerificationCodeResult.codeInfo);
                com.aliexpress.sky.user.util.c0.e(skyPhoneVerifyFrameFragment.getPage(), "AEMember_register_phone_verifyphone_clk_failed", map);
                skyPhoneVerifyFrameFragment.Z2(phoneCheckVerificationCodeResult.codeInfo);
            }
        }
    }

    public g1(SkyPhoneVerifyFrameFragment skyPhoneVerifyFrameFragment) {
        this.a = skyPhoneVerifyFrameFragment;
    }

    public final void a(int i, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "551324019")) {
            iSurgeon.surgeon$dispatch("551324019", new Object[]{this, Integer.valueOf(i), str, null});
        } else {
            this.a.a.post(new h1(this, i, str));
        }
    }

    public final void b(PhoneCheckVerificationCodeResult phoneCheckVerificationCodeResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "632607926")) {
            iSurgeon.surgeon$dispatch("632607926", new Object[]{this, phoneCheckVerificationCodeResult});
        } else {
            this.a.a.post(new a(phoneCheckVerificationCodeResult));
        }
    }
}
