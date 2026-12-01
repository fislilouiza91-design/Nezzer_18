package com.alibaba.global.payment.ui.viewmodel;

import androidx.p002lifecycle.C0250e0;
import com.alibaba.global.payment.sdk.model.UltronParser;
import com.taobao.android.ultron.common.model.IDMComponent;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class c0 implements UltronParser.b {
    @Override // com.alibaba.global.payment.sdk.floorcontainer.UltronParser.b
    public final hk.a b(IDMComponent iDMComponent) {
        if (!com.alibaba.global.payment.sdk.util.t.c(iDMComponent, "native$paymentResultAction")) {
            return null;
        }
        PaymentPaymentResultActionViewModel paymentPaymentResultActionViewModel = new PaymentPaymentResultActionViewModel(iDMComponent, "native$paymentResultAction");
        paymentPaymentResultActionViewModel.f11699f = new C0250e0<>();
        return paymentPaymentResultActionViewModel;
    }
}
