package s61;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.ui.fragments.SkySnsEmailExistLoginFragmentV2;
import com.aliexpress.sky.user.widgets.verifyPhoneNumWidget.MobileNumberVerificationCodeView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class s implements MobileNumberVerificationCodeView.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkySnsEmailExistLoginFragmentV2 a;

    public s(SkySnsEmailExistLoginFragmentV2 skySnsEmailExistLoginFragmentV2) {
        this.a = skySnsEmailExistLoginFragmentV2;
    }

    @Override // com.aliexpress.sky.user.widgets.verifyPhoneNumWidget.MobileNumberVerificationCodeView.b
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1284141330")) {
            iSurgeon.surgeon$dispatch("-1284141330", new Object[]{this});
            return;
        }
        SkySnsEmailExistLoginFragmentV2 skySnsEmailExistLoginFragmentV2 = this.a;
        skySnsEmailExistLoginFragmentV2.m.changeAllEditTextBackground(skySnsEmailExistLoginFragmentV2.getResources().getDrawable(2131234296));
        if (skySnsEmailExistLoginFragmentV2.n.getVisibility() == 0) {
            skySnsEmailExistLoginFragmentV2.n.setVisibility(8);
        }
        skySnsEmailExistLoginFragmentV2.a3();
    }

    @Override // com.aliexpress.sky.user.widgets.verifyPhoneNumWidget.MobileNumberVerificationCodeView.b
    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-364756999")) {
            iSurgeon.surgeon$dispatch("-364756999", new Object[]{this});
            return;
        }
        SkySnsEmailExistLoginFragmentV2 skySnsEmailExistLoginFragmentV2 = this.a;
        if (skySnsEmailExistLoginFragmentV2.m.getInputContent() == null || skySnsEmailExistLoginFragmentV2.m.getInputContent().length() != 4) {
            return;
        }
        SkySnsEmailExistLoginFragmentV2.Y2(skySnsEmailExistLoginFragmentV2);
        SkySnsEmailExistLoginFragmentV2.O2(skySnsEmailExistLoginFragmentV2, skySnsEmailExistLoginFragmentV2.m.getEditText());
    }
}
