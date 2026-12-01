package z61;

import aq0.a0;
import com.alibaba.sky.auth.snsuser.bean.LoginErrorInfo;
import com.alibaba.sky.auth.snsuser.bean.SnsLoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.ui.fragments.SkyLoginRegisterGuideFragmentV3;
import com.aliexpress.sky.user.ui.passkey.SkyPasskeyCreateAccountFragment;
import com.aliexpress.sky.user.util.y;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class l implements tl.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyPasskeyCreateAccountFragment a;
    public final /* synthetic */ String b;

    public l(SkyPasskeyCreateAccountFragment skyPasskeyCreateAccountFragment, String str) {
        this.a = skyPasskeyCreateAccountFragment;
        this.b = str;
    }

    public final void a(@NotNull LoginErrorInfo loginErrorInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-446193180")) {
            iSurgeon.surgeon$dispatch("-446193180", new Object[]{this, loginErrorInfo});
            return;
        }
        kotlin.jvm.internal.i.f(loginErrorInfo, "loginErrorInfo");
        SkyPasskeyCreateAccountFragment skyPasskeyCreateAccountFragment = this.a;
        com.aliexpress.service.utils.l.e(skyPasskeyCreateAccountFragment.g3(), "SnsAuth Failed, Type: " + this.b, new Object[0]);
        y.f(skyPasskeyCreateAccountFragment.getActivity(), loginErrorInfo, "SkyLoginRegisterGuideFragment", "LoginRegisterGuide");
    }

    public final void b(@NotNull SnsLoginInfo snsLoginInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-30245310")) {
            iSurgeon.surgeon$dispatch("-30245310", new Object[]{this, snsLoginInfo});
            return;
        }
        kotlin.jvm.internal.i.f(snsLoginInfo, "loginInfo");
        SkyPasskeyCreateAccountFragment skyPasskeyCreateAccountFragment = this.a;
        com.aliexpress.service.utils.l.a(skyPasskeyCreateAccountFragment.g3(), "SnsAuthType: " + this.b + "onLoginSuccess, Info: " + snsLoginInfo, new Object[0]);
        SkyLoginRegisterGuideFragmentV3.b bVarQ2 = skyPasskeyCreateAccountFragment.Q2();
        if (bVarQ2 != null) {
            bVarQ2.onLoginRegisterGuideSnsLoginSuccess(snsLoginInfo);
        }
    }

    public final void onLoginCancel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1171159872")) {
            iSurgeon.surgeon$dispatch("-1171159872", new Object[]{this});
        } else {
            com.aliexpress.service.utils.l.a("SnsFragment", a0.b(new StringBuilder(), this.b, "onLoginCancel"), new Object[0]);
        }
    }
}
