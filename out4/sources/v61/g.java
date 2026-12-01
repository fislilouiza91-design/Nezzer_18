package v61;

import com.alibaba.sky.auth.user.bean.VerificationCodeInfo;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.ui.fragments.relogin.SkyReloginPassFragment;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g implements zl.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyReloginPassFragment a;

    public g(SkyReloginPassFragment skyReloginPassFragment) {
        this.a = skyReloginPassFragment;
    }

    public final void a(int i, String str, VerificationCodeInfo verificationCodeInfo, Serializable serializable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1123562754")) {
            iSurgeon.surgeon$dispatch("1123562754", new Object[]{this, Integer.valueOf(i), str, verificationCodeInfo, serializable});
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        SkyReloginPassFragment skyReloginPassFragment = this.a;
        skyReloginPassFragment.z = jCurrentTimeMillis;
        r61.b.a aVar = new r61.b.a(skyReloginPassFragment.n, skyReloginPassFragment.A, a50.a.d(new StringBuilder(), skyReloginPassFragment.z - skyReloginPassFragment.y, "ms"));
        skyReloginPassFragment.B.j(i, str, skyReloginPassFragment.getPage(), aVar);
        SkyReloginPassFragment.U2(skyReloginPassFragment);
        SkyReloginPassFragment.W2(skyReloginPassFragment, i, str, verificationCodeInfo, aVar);
    }

    public final void b(LoginInfo loginInfo, Serializable serializable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-766863166")) {
            iSurgeon.surgeon$dispatch("-766863166", new Object[]{this, loginInfo, serializable});
            return;
        }
        o61.i iVarS = o61.i.s();
        SkyReloginPassFragment skyReloginPassFragment = this.a;
        iVarS.B(skyReloginPassFragment.getActivity(), skyReloginPassFragment.n, skyReloginPassFragment.o);
        skyReloginPassFragment.z = System.currentTimeMillis();
        skyReloginPassFragment.B.n(new r61.b.a(skyReloginPassFragment.n, skyReloginPassFragment.A, a50.a.d(new StringBuilder(), skyReloginPassFragment.z - skyReloginPassFragment.y, "ms")), skyReloginPassFragment.getPage());
        SkyReloginPassFragment.U2(skyReloginPassFragment);
        SkyReloginPassFragment.V2(skyReloginPassFragment, loginInfo, "email");
    }
}
