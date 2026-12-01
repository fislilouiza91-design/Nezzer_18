package am;

import com.alibaba.sky.auth.user.pojo.RefreshTokenInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements zl.g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ d a;

    public b(d dVar) {
        this.a = dVar;
    }

    @Override // zl.g
    public final void a(RefreshTokenInfo refreshTokenInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-417483489")) {
            iSurgeon.surgeon$dispatch("-417483489", new Object[]{this, refreshTokenInfo});
        } else {
            this.a.b.k();
        }
    }

    @Override // zl.g
    public final void b(int i, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1620034042")) {
            iSurgeon.surgeon$dispatch("1620034042", new Object[]{this, Integer.valueOf(i), str});
            return;
        }
        this.a.b.j(i, str);
        if (i == 1) {
            ql.a.e().o();
        }
    }
}
