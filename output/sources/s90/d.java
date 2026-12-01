package s90;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.auth.ui.BaseAuthFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d implements bg0.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseAuthFragment f68009a;

    public d(BaseAuthFragment baseAuthFragment) {
        this.f68009a = baseAuthFragment;
    }

    @Override // bg0.c
    public final void onLoginCancel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "346552703")) {
            iSurgeon.surgeon$dispatch("346552703", new Object[]{this});
        } else {
            this.f68009a.e0();
        }
    }

    @Override // bg0.c
    public final void onLoginSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-467748274")) {
            iSurgeon.surgeon$dispatch("-467748274", new Object[]{this});
        } else {
            this.f68009a.d1();
        }
    }
}
