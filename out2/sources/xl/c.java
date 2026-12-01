package xl;

import com.alibaba.sky.auth.user.pojo.RefreshTokenInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import zl.g;
import zl.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ h a;

    public c(h hVar) {
        this.a = hVar;
    }

    @Override // zl.g
    public final void a(RefreshTokenInfo refreshTokenInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-779511196")) {
            iSurgeon.surgeon$dispatch("-779511196", new Object[]{this, refreshTokenInfo});
        } else {
            this.a.a(refreshTokenInfo);
        }
    }

    @Override // zl.g
    public final void b(int i, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "258781525")) {
            iSurgeon.surgeon$dispatch("258781525", new Object[]{this, Integer.valueOf(i), str});
        } else {
            ql.a.e().o();
            this.a.b(i, str);
        }
    }
}
