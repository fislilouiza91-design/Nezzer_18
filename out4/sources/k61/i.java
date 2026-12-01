package k61;

import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ l61.a a;
    public final /* synthetic */ LoginInfo b;

    public i(l61.a aVar, LoginInfo loginInfo) {
        this.a = aVar;
        this.b = loginInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-614979873")) {
            iSurgeon.surgeon$dispatch("-614979873", new Object[]{this});
        } else {
            this.a.onLoginSuccess(this.b, null);
        }
    }
}
