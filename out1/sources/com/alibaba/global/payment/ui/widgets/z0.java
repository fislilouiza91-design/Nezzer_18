package com.alibaba.global.payment.ui.widgets;

import android.view.View;
import com.alibaba.global.payment.ui.pojo.PaymentInstallmentFieldData;
import com.aliexpress.android.order.ui.widget.OrderConfirmDialog;
import java.io.Serializable;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class z0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12504a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f12505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Serializable f12506c;

    public /* synthetic */ z0(PaymentInstallmentListView paymentInstallmentListView, PaymentInstallmentFieldData paymentInstallmentFieldData) {
        this.f12505b = paymentInstallmentListView;
        this.f12506c = paymentInstallmentFieldData;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f12504a) {
            case 0:
                PaymentInstallmentListView.b((PaymentInstallmentListView) this.f12505b, (PaymentInstallmentFieldData) this.f12506c, view);
                break;
            default:
                OrderConfirmDialog.c((OrderConfirmDialog) this.f12505b, this.f12506c, view);
                break;
        }
    }

    public /* synthetic */ z0(OrderConfirmDialog orderConfirmDialog, kv1.a aVar) {
        this.f12505b = orderConfirmDialog;
        this.f12506c = (Lambda) aVar;
    }
}
