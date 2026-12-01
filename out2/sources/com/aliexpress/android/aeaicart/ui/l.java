package com.aliexpress.android.aeaicart.ui;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.usecase.CheckoutUseCase$handleCheckout$1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class l implements bg0.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ CheckoutUseCase$handleCheckout$1 a;

    public l(CheckoutUseCase$handleCheckout$1 checkoutUseCase$handleCheckout$1) {
        this.a = checkoutUseCase$handleCheckout$1;
    }

    public final void onLoginCancel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1271774953")) {
            iSurgeon.surgeon$dispatch("1271774953", new Object[]{this});
        }
    }

    public final void onLoginSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1850629596")) {
            iSurgeon.surgeon$dispatch("-1850629596", new Object[]{this});
        } else {
            invoke();
        }
    }
}
