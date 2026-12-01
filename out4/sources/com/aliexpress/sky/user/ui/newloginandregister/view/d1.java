package com.aliexpress.sky.user.ui.newloginandregister.view;

import com.alibaba.sky.auth.user.pojo.SkyBindPhoneVerifyCodeResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d1 implements d61.f.a<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ String a;
    public final /* synthetic */ SkyPhoneVerifyFrameFragment b;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ SkyBindPhoneVerifyCodeResult a;

        public a(SkyBindPhoneVerifyCodeResult skyBindPhoneVerifyCodeResult) {
            this.a = skyBindPhoneVerifyCodeResult;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "706134992")) {
                iSurgeon.surgeon$dispatch("706134992", new Object[]{this});
                return;
            }
            SkyBindPhoneVerifyCodeResult skyBindPhoneVerifyCodeResult = this.a;
            boolean zIsSuccess = skyBindPhoneVerifyCodeResult.isSuccess();
            d1 d1Var = d1.this;
            if (!zIsSuccess || skyBindPhoneVerifyCodeResult.getCode() != 0 || !"success".equals(skyBindPhoneVerifyCodeResult.getCodeInfo())) {
                if (com.aliexpress.service.utils.x.f(skyBindPhoneVerifyCodeResult.getCodeInfo())) {
                    d1Var.b.Z2(skyBindPhoneVerifyCodeResult.getCodeInfo());
                }
            } else {
                HashMap map = new HashMap();
                map.put("Type", "sns_register");
                com.aliexpress.sky.user.util.c0.o("Login_Phone_SMS_Bind", "bind_success", map);
                SkyPhoneVerifyFrameFragment.R2(d1Var.b);
            }
        }
    }

    public class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1101319471")) {
                iSurgeon.surgeon$dispatch("-1101319471", new Object[]{this});
            } else {
                d1.this.b.Z2(null);
            }
        }
    }

    public d1(SkyPhoneVerifyFrameFragment skyPhoneVerifyFrameFragment, String str) {
        this.b = skyPhoneVerifyFrameFragment;
        this.a = str;
    }

    public final Object run(d61.f.b bVar) {
        SkyPhoneVerifyFrameFragment skyPhoneVerifyFrameFragment = this.b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1143555188")) {
            return iSurgeon.surgeon$dispatch("-1143555188", new Object[]{this, bVar});
        }
        try {
            bm.i iVar = new bm.i();
            iVar.b(skyPhoneVerifyFrameFragment.k.cellphone);
            iVar.d("sns_register_bind_phone");
            iVar.c(skyPhoneVerifyFrameFragment.k.safeTicket);
            iVar.e(this.a);
            skyPhoneVerifyFrameFragment.a.post(new a((SkyBindPhoneVerifyCodeResult) iVar.request()));
            return null;
        } catch (Exception e) {
            dm.j.a("checkBindVerificationCodeRequest", e);
            skyPhoneVerifyFrameFragment.a.post(new b());
            return null;
        }
    }
}
