package k61;

import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class m implements l61.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // l61.b
    public final void a(LoginInfo loginInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "828830208")) {
            iSurgeon.surgeon$dispatch("828830208", new Object[]{this, loginInfo, null});
        }
    }

    @Override // l61.b
    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-196768292")) {
            iSurgeon.surgeon$dispatch("-196768292", new Object[]{this, null});
        }
    }

    @Override // l61.b
    public final void onLoginSuccess(LoginInfo loginInfo, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-417908586")) {
            iSurgeon.surgeon$dispatch("-417908586", new Object[]{this, loginInfo, null});
        }
    }
}
