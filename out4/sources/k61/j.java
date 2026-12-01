package k61;

import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j implements l61.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ l61.a a;

    public j(l61.a aVar) {
        this.a = aVar;
    }

    @Override // l61.a
    public final void onLoginCancel(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1848587907")) {
            iSurgeon.surgeon$dispatch("1848587907", new Object[]{this, null});
        } else {
            this.a.onLoginCancel(null);
        }
    }

    @Override // l61.a
    public final void onLoginSuccess(LoginInfo loginInfo, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1295845113")) {
            iSurgeon.surgeon$dispatch("1295845113", new Object[]{this, loginInfo, null});
        } else {
            this.a.onLoginSuccess(loginInfo, null);
        }
    }
}
