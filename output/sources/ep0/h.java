package ep0;

import com.alibaba.sky.auth.user.pojo.RefreshTokenInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class h implements zl.g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // zl.g
    public final void a(RefreshTokenInfo refreshTokenInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-73861714")) {
            iSurgeon.surgeon$dispatch("-73861714", new Object[]{this, refreshTokenInfo});
        }
    }

    @Override // zl.g
    public final void b(int i12, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-523364533")) {
            iSurgeon.surgeon$dispatch("-523364533", new Object[]{this, Integer.valueOf(i12), str});
        }
    }
}
