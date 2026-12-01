package com.aliexpress.sky.user.ui.newloginandregister.view;

import com.alibaba.sky.auth.user.pojo.SkyBindPhoneSendCodeResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.util.ToastUtil;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j1 implements d61.f.a<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyPhoneVerifyFrameFragment a;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ SkyBindPhoneSendCodeResult a;

        public a(SkyBindPhoneSendCodeResult skyBindPhoneSendCodeResult) {
            this.a = skyBindPhoneSendCodeResult;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "311312789")) {
                iSurgeon.surgeon$dispatch("311312789", new Object[]{this});
                return;
            }
            SkyBindPhoneSendCodeResult skyBindPhoneSendCodeResult = this.a;
            if (!skyBindPhoneSendCodeResult.isSuccess() || skyBindPhoneSendCodeResult.getCode() != 0 || !"success".equals(skyBindPhoneSendCodeResult.getCodeInfo()) || !com.aliexpress.service.utils.x.f(skyBindPhoneSendCodeResult.getReturnObject())) {
                if (com.aliexpress.service.utils.x.f(skyBindPhoneSendCodeResult.getCodeInfo())) {
                    ToastUtil.b(com.aidc.immortal.a.a, 0, skyBindPhoneSendCodeResult.getCodeInfo());
                }
            } else {
                j1 j1Var = j1.this;
                j1Var.a.k.safeTicket = skyBindPhoneSendCodeResult.getReturnObject();
                j1Var.a.h = skyBindPhoneSendCodeResult.getReturnObject();
                ToastUtil.b(com.aidc.immortal.a.a, 0, skyBindPhoneSendCodeResult.getCodeInfo());
            }
        }
    }

    public j1(SkyPhoneVerifyFrameFragment skyPhoneVerifyFrameFragment) {
        this.a = skyPhoneVerifyFrameFragment;
    }

    public final Object run(d61.f.b bVar) {
        SkyPhoneVerifyFrameFragment skyPhoneVerifyFrameFragment = this.a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "601068391")) {
            return iSurgeon.surgeon$dispatch("601068391", new Object[]{this, bVar});
        }
        try {
            bm.o0 o0Var = new bm.o0();
            o0Var.b(skyPhoneVerifyFrameFragment.k.cellphone);
            o0Var.c("sns_register_bind_phone");
            skyPhoneVerifyFrameFragment.a.post(new a((SkyBindPhoneSendCodeResult) o0Var.request()));
            return null;
        } catch (Exception e) {
            dm.j.a("sendBindPhoneVerificationCodeRequest", e);
            return null;
        }
    }
}
