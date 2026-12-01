package com.alibaba.global.payment.ui.widgets;

import android.view.View;
import com.alibaba.global.payment.ui.pojo.PaymentInstallmentFieldData;
import com.aliexpress.android.order.ui.widget.OrderConfirmDialog;
import java.io.Serializable;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class z0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14621a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Serializable f14623c;

    public /* synthetic */ z0(PaymentInstallmentListView paymentInstallmentListView, PaymentInstallmentFieldData paymentInstallmentFieldData) {
        this.f14622b = paymentInstallmentListView;
        this.f14623c = paymentInstallmentFieldData;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [kotlin.jvm.internal.Lambda, kv1.a] */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f14621a) {
            case 0:
                PaymentInstallmentListView.b((PaymentInstallmentListView) this.f14622b, (PaymentInstallmentFieldData) this.f14623c, view);
                break;
            default:
                OrderConfirmDialog.c((OrderConfirmDialog) this.f14622b, (Lambda) this.f14623c, view);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ z0(OrderConfirmDialog orderConfirmDialog, kv1.a aVar) {
        this.f14622b = orderConfirmDialog;
        this.f14623c = (Lambda) aVar;
    }
}
