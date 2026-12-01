package yl;

import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.sky.auth.user.pojo.results.SMSLoginCodeVerificationResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class s0 implements zl.l {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ zl.l a;

    public s0(zl.l lVar) {
        this.a = lVar;
    }

    @Override // zl.l
    public final void a(LoginInfo loginInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1742735848")) {
            iSurgeon.surgeon$dispatch("1742735848", new Object[]{this, loginInfo});
        } else {
            n0.f(new aq0.x(this.a), loginInfo);
        }
    }

    @Override // zl.l
    public final void b(int i, String str, SMSLoginCodeVerificationResult sMSLoginCodeVerificationResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-410695840")) {
            iSurgeon.surgeon$dispatch("-410695840", new Object[]{this, Integer.valueOf(i), str, sMSLoginCodeVerificationResult});
        } else {
            n0.g(new aq0.w(this.a), Integer.valueOf(i), str, sMSLoginCodeVerificationResult);
        }
    }
}
