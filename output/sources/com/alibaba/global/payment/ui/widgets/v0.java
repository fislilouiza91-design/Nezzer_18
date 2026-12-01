package com.alibaba.global.payment.ui.widgets;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class v0 implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PaymentFailedView f14600a;

    public v0(PaymentFailedView paymentFailedView) {
        this.f14600a = paymentFailedView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1664283131")) {
            iSurgeon.surgeon$dispatch("-1664283131", new Object[]{this, view});
            return;
        }
        PaymentFailedView paymentFailedView = this.f14600a;
        if (paymentFailedView.f14240e != null) {
            paymentFailedView.f14240e.onClick(view);
        }
    }
}
