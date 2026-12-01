package com.alibaba.global.payment.ui.widgets;

import android.view.View;
import com.alibaba.global.payment.ui.pojo.PaymentInstallmentFieldData;
import com.aliexpress.android.order.ui.widget.OrderConfirmDialog;
import java.io.Serializable;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class y0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12498a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f12499b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Serializable f12500c;

    public /* synthetic */ y0(PaymentInstallmentItemView paymentInstallmentItemView, PaymentInstallmentFieldData.Installment installment) {
        this.f12499b = paymentInstallmentItemView;
        this.f12500c = installment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f12498a) {
            case 0:
                PaymentInstallmentItemView.a((PaymentInstallmentItemView) this.f12499b, (PaymentInstallmentFieldData.Installment) this.f12500c, view);
                break;
            default:
                OrderConfirmDialog.e((OrderConfirmDialog) this.f12499b, this.f12500c, view);
                break;
        }
    }

    public /* synthetic */ y0(OrderConfirmDialog orderConfirmDialog, kv1.a aVar) {
        this.f12499b = orderConfirmDialog;
        this.f12500c = (Lambda) aVar;
    }
}
