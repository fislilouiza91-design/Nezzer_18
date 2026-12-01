package v61;

import com.alibaba.sky.auth.user.bean.VerificationCodeInfo;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.ui.fragments.relogin.SkyReloginPassFragment;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class m implements zl.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyReloginPassFragment a;

    public m(SkyReloginPassFragment skyReloginPassFragment) {
        this.a = skyReloginPassFragment;
    }

    public final void a(int i, String str, VerificationCodeInfo verificationCodeInfo, Serializable serializable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1856224992")) {
            iSurgeon.surgeon$dispatch("1856224992", new Object[]{this, Integer.valueOf(i), str, verificationCodeInfo, serializable});
        } else {
            SkyReloginPassFragment.T2(this.a, i, str);
        }
    }

    public final void b(LoginInfo loginInfo, Serializable serializable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1782145572")) {
            iSurgeon.surgeon$dispatch("1782145572", new Object[]{this, loginInfo, serializable});
        } else {
            SkyReloginPassFragment.Q2(this.a, loginInfo);
        }
    }
}
