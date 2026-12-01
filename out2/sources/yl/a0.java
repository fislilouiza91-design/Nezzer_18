package yl;

import com.alibaba.sky.auth.user.pojo.RefreshTokenInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a0 implements zl.g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ zl.h a;

    public a0(zl.h hVar) {
        this.a = hVar;
    }

    @Override // zl.g
    public final void a(RefreshTokenInfo refreshTokenInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "425827008")) {
            iSurgeon.surgeon$dispatch("425827008", new Object[]{this, refreshTokenInfo});
        } else {
            ql.a.e().t(refreshTokenInfo);
            this.a.a(refreshTokenInfo);
        }
    }

    @Override // zl.g
    public final void b(int i, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1519760263")) {
            iSurgeon.surgeon$dispatch("-1519760263", new Object[]{this, Integer.valueOf(i), str});
        } else {
            ql.a.e().o();
            this.a.b(i, str);
        }
    }
}
