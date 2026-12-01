package com.aliexpress.sky.user.ui.newloginandregister.view;

import com.alibaba.sky.auth.user.pojo.SkyPhonePrecheckResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i implements d61.f.a<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyBindPhoneFragment a;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ SkyPhonePrecheckResult a;

        public a(SkyPhonePrecheckResult skyPhonePrecheckResult) {
            this.a = skyPhonePrecheckResult;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1062146579")) {
                iSurgeon.surgeon$dispatch("1062146579", new Object[]{this});
            } else {
                i.this.a.Y2(this.a.getCodeInfo());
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
            if (InstrumentAPI.support(iSurgeon, "-745307884")) {
                iSurgeon.surgeon$dispatch("-745307884", new Object[]{this});
                return;
            }
            i iVar = i.this;
            if (iVar.a.S2()) {
                return;
            }
            iVar.a.Y2(this.a.getMessage());
        }
    }

    public i(SkyBindPhoneFragment skyBindPhoneFragment) {
        this.a = skyBindPhoneFragment;
    }

    public final Object run(d61.f.b bVar) {
        SkyBindPhoneFragment skyBindPhoneFragment = this.a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "488071337")) {
            return iSurgeon.surgeon$dispatch("488071337", new Object[]{this, bVar});
        }
        try {
            bm.d0 d0Var = new bm.d0();
            d0Var.b(skyBindPhoneFragment.o.countryNumber + "-" + skyBindPhoneFragment.m.getText());
            SkyPhonePrecheckResult skyPhonePrecheckResult = (SkyPhonePrecheckResult) d0Var.request();
            if (skyPhonePrecheckResult.isSuccess()) {
                SkyBindPhoneFragment.R2(skyBindPhoneFragment);
            } else {
                skyBindPhoneFragment.v.post(new a(skyPhonePrecheckResult));
            }
            return null;
        } catch (Exception e) {
            skyBindPhoneFragment.v.post(new b(e));
            dm.j.a("AeUserSdk_checkPhoneValid", e);
            return null;
        }
    }
}
