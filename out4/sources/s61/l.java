package s61;

import com.alibaba.sky.auth.user.bean.VerificationCodeInfo;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.ui.fragments.SkySnsEmailExistLoginFragmentV2;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class l implements zl.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkySnsEmailExistLoginFragmentV2 a;

    public l(SkySnsEmailExistLoginFragmentV2 skySnsEmailExistLoginFragmentV2) {
        this.a = skySnsEmailExistLoginFragmentV2;
    }

    public final void a(int i, String str, VerificationCodeInfo verificationCodeInfo, Serializable serializable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2004650524")) {
            iSurgeon.surgeon$dispatch("-2004650524", new Object[]{this, Integer.valueOf(i), str, verificationCodeInfo, serializable});
            return;
        }
        SkySnsEmailExistLoginFragmentV2 skySnsEmailExistLoginFragmentV2 = this.a;
        skySnsEmailExistLoginFragmentV2.J.c(skySnsEmailExistLoginFragmentV2.B, skySnsEmailExistLoginFragmentV2.y, "password", i + "", str, skySnsEmailExistLoginFragmentV2.getPage());
        if (skySnsEmailExistLoginFragmentV2.getContext() == null) {
            return;
        }
        skySnsEmailExistLoginFragmentV2.k.setWarningBorder(true);
        SkySnsEmailExistLoginFragmentV2.V2(skySnsEmailExistLoginFragmentV2);
        SkySnsEmailExistLoginFragmentV2.W2(skySnsEmailExistLoginFragmentV2, i, str);
    }

    public final void b(LoginInfo loginInfo, Serializable serializable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1473580192")) {
            iSurgeon.surgeon$dispatch("1473580192", new Object[]{this, loginInfo, serializable});
            return;
        }
        SkySnsEmailExistLoginFragmentV2 skySnsEmailExistLoginFragmentV2 = this.a;
        skySnsEmailExistLoginFragmentV2.J.d(skySnsEmailExistLoginFragmentV2.B, skySnsEmailExistLoginFragmentV2.y, "password", String.valueOf(loginInfo.memberSeq), skySnsEmailExistLoginFragmentV2.getPage());
        skySnsEmailExistLoginFragmentV2.H = loginInfo;
        skySnsEmailExistLoginFragmentV2.Z2("password");
    }
}
