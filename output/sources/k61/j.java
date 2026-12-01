package k61;

import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j implements l61.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l61.a f57558a;

    public j(l61.a aVar) {
        this.f57558a = aVar;
    }

    @Override // l61.a
    public final void onLoginCancel(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1848587907")) {
            iSurgeon.surgeon$dispatch("1848587907", new Object[]{this, null});
        } else {
            this.f57558a.onLoginCancel(null);
        }
    }

    @Override // l61.a
    public final void onLoginSuccess(LoginInfo loginInfo, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1295845113")) {
            iSurgeon.surgeon$dispatch("1295845113", new Object[]{this, loginInfo, null});
        } else {
            this.f57558a.onLoginSuccess(loginInfo, null);
        }
    }
}
