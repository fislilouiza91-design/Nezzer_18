package am;

import com.alibaba.sky.auth.user.pojo.RefreshTokenInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements zl.g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ d a;

    public c(d dVar) {
        this.a = dVar;
    }

    @Override // zl.g
    public final void a(RefreshTokenInfo refreshTokenInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "691331710")) {
            iSurgeon.surgeon$dispatch("691331710", new Object[]{this, refreshTokenInfo});
        } else {
            this.a.b.k();
        }
    }

    @Override // zl.g
    public final void b(int i, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-80706437")) {
            iSurgeon.surgeon$dispatch("-80706437", new Object[]{this, Integer.valueOf(i), str});
            return;
        }
        this.a.b.j(i, str);
        if (i == 1) {
            ql.a.e().o();
        }
    }
}
