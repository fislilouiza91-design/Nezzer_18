package com.aliexpress.sky.user.ui.newloginandregister.view;

import com.alibaba.sky.auth.user.pojo.PhoneCheckVerificationCodeResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.tao.log.statistics.TLogEventConst;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g1 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SkyPhoneVerifyFrameFragment f39987a;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ PhoneCheckVerificationCodeResult f39988a;

        public a(PhoneCheckVerificationCodeResult phoneCheckVerificationCodeResult) {
            this.f39988a = phoneCheckVerificationCodeResult;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-389751789")) {
                iSurgeon.surgeon$dispatch("-389751789", new Object[]{this});
                return;
            }
            g1 g1Var = g1.this;
            if (g1Var.f39987a.isAdded()) {
                PhoneCheckVerificationCodeResult phoneCheckVerificationCodeResult = this.f39988a;
                boolean z12 = phoneCheckVerificationCodeResult.success;
                SkyPhoneVerifyFrameFragment skyPhoneVerifyFrameFragment = g1Var.f39987a;
                if (z12) {
                    com.aliexpress.sky.user.util.c0.e(skyPhoneVerifyFrameFragment.getPage(), "AEMember_register_phone_verifyphone_clk_success", null);
                    PhoneCheckVerificationCodeResult.ReturnData returnData = phoneCheckVerificationCodeResult.returnObject;
                    skyPhoneVerifyFrameFragment.f39887h = returnData.safeTicket;
                    skyPhoneVerifyFrameFragment.f39888i = returnData.phoneVerifySuccessTicket;
                    SkyPhoneVerifyFrameFragment.S2(skyPhoneVerifyFrameFragment);
                    return;
                }
                HashMap map = new HashMap();
                map.put(TLogEventConst.PARAM_ERR_CODE, String.valueOf(phoneCheckVerificationCodeResult.code));
                map.put(TLogEventConst.PARAM_ERR_MSG, phoneCheckVerificationCodeResult.codeInfo);
                com.aliexpress.sky.user.util.c0.e(skyPhoneVerifyFrameFragment.getPage(), "AEMember_register_phone_verifyphone_clk_failed", map);
                skyPhoneVerifyFrameFragment.Z2(phoneCheckVerificationCodeResult.codeInfo);
            }
        }
    }

    public g1(SkyPhoneVerifyFrameFragment skyPhoneVerifyFrameFragment) {
        this.f39987a = skyPhoneVerifyFrameFragment;
    }

    public final void a(int i12, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "551324019")) {
            iSurgeon.surgeon$dispatch("551324019", new Object[]{this, Integer.valueOf(i12), str, null});
        } else {
            this.f39987a.f67963a.post(new h1(this, i12, str));
        }
    }

    public final void b(PhoneCheckVerificationCodeResult phoneCheckVerificationCodeResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "632607926")) {
            iSurgeon.surgeon$dispatch("632607926", new Object[]{this, phoneCheckVerificationCodeResult});
        } else {
            this.f39987a.f67963a.post(new a(phoneCheckVerificationCodeResult));
        }
    }
}
