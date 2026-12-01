package com.aliexpress.sky.user.ui.newloginandregister.view;

import com.alibaba.sky.auth.user.pojo.PhoneRegisterParamsCheckResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.util.ToastUtil;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k1 implements zl.f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyPhoneVerifyFrameFragment a;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ PhoneRegisterParamsCheckResult a;

        public a(PhoneRegisterParamsCheckResult phoneRegisterParamsCheckResult) {
            this.a = phoneRegisterParamsCheckResult;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1931104492")) {
                iSurgeon.surgeon$dispatch("1931104492", new Object[]{this});
                return;
            }
            PhoneRegisterParamsCheckResult phoneRegisterParamsCheckResult = this.a;
            if (phoneRegisterParamsCheckResult.success) {
                k1.this.a.h = phoneRegisterParamsCheckResult.returnObject.safeTicket;
                ToastUtil.b(com.aidc.immortal.a.a, 0, phoneRegisterParamsCheckResult.codeInfo);
            }
        }
    }

    public k1(SkyPhoneVerifyFrameFragment skyPhoneVerifyFrameFragment) {
        this.a = skyPhoneVerifyFrameFragment;
    }

    public final void a(PhoneRegisterParamsCheckResult phoneRegisterParamsCheckResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1887423442")) {
            iSurgeon.surgeon$dispatch("-1887423442", new Object[]{this, phoneRegisterParamsCheckResult});
        } else {
            this.a.a.post(new a(phoneRegisterParamsCheckResult));
        }
    }

    public final void onFailed(int i, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "757301355")) {
            iSurgeon.surgeon$dispatch("757301355", new Object[]{this, Integer.valueOf(i), str, null});
        } else {
            ToastUtil.b(com.aidc.immortal.a.a, 0, str);
        }
    }
}
