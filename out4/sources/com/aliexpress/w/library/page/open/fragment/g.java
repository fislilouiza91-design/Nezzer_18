package com.aliexpress.w.library.page.open.fragment;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g implements id1.b.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ OpenWalletVerifySMSCodeFragment a;

    public g(OpenWalletVerifySMSCodeFragment openWalletVerifySMSCodeFragment) {
        this.a = openWalletVerifySMSCodeFragment;
    }

    @Override // id1.b.a
    public final void ARefUrlLinkClicked(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2071024297")) {
            iSurgeon.surgeon$dispatch("2071024297", new Object[]{this, str});
        } else {
            this.a.D3();
        }
    }
}
