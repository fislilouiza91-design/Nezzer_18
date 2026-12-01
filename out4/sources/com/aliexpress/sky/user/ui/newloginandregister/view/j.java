package com.aliexpress.sky.user.ui.newloginandregister.view;

import com.alibaba.sky.auth.user.pojo.SkyBindPhoneSendCodeResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j implements d61.f.a<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyBindPhoneFragment a;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ SkyBindPhoneSendCodeResult a;

        public a(SkyBindPhoneSendCodeResult skyBindPhoneSendCodeResult) {
            this.a = skyBindPhoneSendCodeResult;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-734804780")) {
                iSurgeon.surgeon$dispatch("-734804780", new Object[]{this});
                return;
            }
            SkyBindPhoneSendCodeResult skyBindPhoneSendCodeResult = this.a;
            boolean zIsSuccess = skyBindPhoneSendCodeResult.isSuccess();
            j jVar = j.this;
            if (!zIsSuccess || skyBindPhoneSendCodeResult.getCode() != 0 || !"success".equals(skyBindPhoneSendCodeResult.getCodeInfo()) || !com.aliexpress.service.utils.x.f(skyBindPhoneSendCodeResult.getReturnObject())) {
                jVar.a.Y2(skyBindPhoneSendCodeResult.getCodeInfo());
            } else {
                jVar.a.W2();
                SkyBindPhoneFragment.O2(jVar.a, skyBindPhoneSendCodeResult.getReturnObject());
            }
        }
    }

    public class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ Exception a;

        public b(Exception exc) {
            this.a = exc;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1752708053")) {
                iSurgeon.surgeon$dispatch("1752708053", new Object[]{this});
                return;
            }
            j jVar = j.this;
            if (jVar.a.S2()) {
                return;
            }
            jVar.a.Y2(this.a.getMessage());
        }
    }

    public j(SkyBindPhoneFragment skyBindPhoneFragment) {
        this.a = skyBindPhoneFragment;
    }

    public final Object run(d61.f.b bVar) {
        SkyBindPhoneFragment skyBindPhoneFragment = this.a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1695989512")) {
            return iSurgeon.surgeon$dispatch("1695989512", new Object[]{this, bVar});
        }
        try {
            bm.o0 o0Var = new bm.o0();
            o0Var.b(skyBindPhoneFragment.o.countryNumber + "-" + skyBindPhoneFragment.m.getText());
            o0Var.c("sns_register_bind_phone");
            skyBindPhoneFragment.v.post(new a((SkyBindPhoneSendCodeResult) o0Var.request()));
            return null;
        } catch (Exception e) {
            skyBindPhoneFragment.v.post(new b(e));
            dm.j.a("AeUserSdk_sendCode", e);
            return null;
        }
    }
}
