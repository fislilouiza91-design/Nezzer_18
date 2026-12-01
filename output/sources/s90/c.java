package s90;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.auth.ui.BaseAuthFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements bg0.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseAuthFragment f68008a;

    public c(BaseAuthFragment baseAuthFragment) {
        this.f68008a = baseAuthFragment;
    }

    @Override // bg0.c
    public final void onLoginCancel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1191024574")) {
            iSurgeon.surgeon$dispatch("1191024574", new Object[]{this});
        } else {
            this.f68008a.e0();
        }
    }

    @Override // bg0.c
    public final void onLoginSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-58924049")) {
            iSurgeon.surgeon$dispatch("-58924049", new Object[]{this});
        } else {
            this.f68008a.d1();
        }
    }
}
