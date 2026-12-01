package com.aliexpress.w.library.page.home;

import bg0.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ WalletHomeActivity a;

    public a(WalletHomeActivity walletHomeActivity) {
        this.a = walletHomeActivity;
    }

    public final void onLoginCancel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1808339643")) {
            iSurgeon.surgeon$dispatch("-1808339643", new Object[]{this});
        } else {
            WalletHomeActivity.access$onLoginFailed(this.a);
        }
    }

    public final void onLoginSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1450065736")) {
            iSurgeon.surgeon$dispatch("1450065736", new Object[]{this});
        } else {
            WalletHomeActivity.access$onSignInSuccess(this.a);
        }
    }
}
