package km;

import com.alibaba.snsauth.user.ins.sdk.model.TokenInfo;
import com.alibaba.snsauth.user.ins.sdk.ui.InsOpenAuthActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import nm.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements f<TokenInfo> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ InsOpenAuthActivity.a.C0013a a;

    public a(InsOpenAuthActivity.a.C0013a c0013a) {
        this.a = c0013a;
    }

    @Override // nm.f
    public final void a(nm.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1435217869")) {
            iSurgeon.surgeon$dispatch("-1435217869", new Object[]{this, dVar});
        } else {
            c.a(dVar, this.a);
        }
    }

    @Override // nm.f
    public final void onSuccess(TokenInfo tokenInfo) {
        TokenInfo tokenInfo2 = tokenInfo;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-428390067")) {
            iSurgeon.surgeon$dispatch("-428390067", new Object[]{this, tokenInfo2});
        } else {
            this.a.b(tokenInfo2);
        }
    }
}
