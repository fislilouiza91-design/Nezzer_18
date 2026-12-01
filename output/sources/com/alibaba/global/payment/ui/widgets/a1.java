package com.alibaba.global.payment.ui.widgets;

import android.view.View;
import com.alibaba.global.payment.ui.pojo.PaymentInstallmentFieldData;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class a1 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f14430c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f14431d;

    public /* synthetic */ a1(int i12, Object obj, Object obj2, Object obj3) {
        this.f14428a = i12;
        this.f14429b = obj;
        this.f14430c = obj2;
        this.f14431d = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f14428a) {
            case 0:
                PaymentInstallmentListView.a((PaymentInstallmentFieldData) this.f14429b, (PaymentInstallmentFieldData.Installment) this.f14430c, (PaymentInstallmentListView) this.f14431d, view);
                break;
            default:
                com.aliexpress.android.aesearch.category.module.categorynav.a.C0171a.S((com.aliexpress.android.aesearch.category.module.categorynav.a) this.f14429b, (hx.m) this.f14430c, (com.aliexpress.android.aesearch.category.module.categorynav.a.C0171a) this.f14431d, view);
                break;
        }
    }
}
