package k61;

import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l61.a f57556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LoginInfo f57557b;

    public i(l61.a aVar, LoginInfo loginInfo) {
        this.f57556a = aVar;
        this.f57557b = loginInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-614979873")) {
            iSurgeon.surgeon$dispatch("-614979873", new Object[]{this});
        } else {
            this.f57556a.onLoginSuccess(this.f57557b, null);
        }
    }
}
