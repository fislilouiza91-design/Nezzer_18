package com.alibaba.global.payment.ui.widgets;

import android.view.View;
import com.alibaba.global.payment.ui.pojo.PaymentInstallmentFieldData;
import com.aliexpress.android.order.ui.widget.OrderConfirmDialog;
import java.io.Serializable;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class y0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14615a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14616b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Serializable f14617c;

    public /* synthetic */ y0(PaymentInstallmentItemView paymentInstallmentItemView, PaymentInstallmentFieldData.Installment installment) {
        this.f14616b = paymentInstallmentItemView;
        this.f14617c = installment;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [kotlin.jvm.internal.Lambda, kv1.a] */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f14615a) {
            case 0:
                PaymentInstallmentItemView.a((PaymentInstallmentItemView) this.f14616b, (PaymentInstallmentFieldData.Installment) this.f14617c, view);
                break;
            default:
                OrderConfirmDialog.e((OrderConfirmDialog) this.f14616b, (Lambda) this.f14617c, view);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ y0(OrderConfirmDialog orderConfirmDialog, kv1.a aVar) {
        this.f14616b = orderConfirmDialog;
        this.f14617c = (Lambda) aVar;
    }
}
