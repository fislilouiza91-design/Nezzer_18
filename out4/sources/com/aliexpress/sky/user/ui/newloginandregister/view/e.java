package com.aliexpress.sky.user.ui.newloginandregister.view;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.widgets.SkyEditTextForPhone;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e implements SkyEditTextForPhone.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyBindPhoneFragment a;

    public e(SkyBindPhoneFragment skyBindPhoneFragment) {
        this.a = skyBindPhoneFragment;
    }

    @Override // com.aliexpress.sky.user.widgets.SkyEditTextForPhone.b
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "483262596")) {
            iSurgeon.surgeon$dispatch("483262596", new Object[]{this});
        } else {
            this.a.V2();
        }
    }

    @Override // com.aliexpress.sky.user.widgets.SkyEditTextForPhone.b
    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1092022059")) {
            iSurgeon.surgeon$dispatch("1092022059", new Object[]{this});
        }
    }

    @Override // com.aliexpress.sky.user.widgets.SkyEditTextForPhone.b
    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-861071515")) {
            iSurgeon.surgeon$dispatch("-861071515", new Object[]{this});
            return;
        }
        SkyBindPhoneFragment skyBindPhoneFragment = this.a;
        if (skyBindPhoneFragment.isAdded() && skyBindPhoneFragment.isAlive()) {
            if (com.aliexpress.service.utils.x.c(skyBindPhoneFragment.m.getText())) {
                SkyBindPhoneFragment.P2(skyBindPhoneFragment);
                return;
            }
            SkyEditTextForPhone skyEditTextForPhone = skyBindPhoneFragment.m;
            if (skyEditTextForPhone.isNumeric(skyEditTextForPhone.getText())) {
                skyBindPhoneFragment.Z2();
            } else {
                skyBindPhoneFragment.Y2(skyBindPhoneFragment.getString(2131886702));
            }
        }
    }

    @Override // com.aliexpress.sky.user.widgets.SkyEditTextForPhone.b
    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1747948319")) {
            iSurgeon.surgeon$dispatch("1747948319", new Object[]{this});
        }
    }
}
