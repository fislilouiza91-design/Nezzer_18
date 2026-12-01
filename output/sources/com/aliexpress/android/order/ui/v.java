package com.aliexpress.android.order.ui;

import com.alibaba.global.payment.ui.viewmodel.PaymentPaymentResultActionViewModel;
import com.aliexpress.sky.user.ui.fragments.cpf.SkyCpfVerifyFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class v implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f23821b;

    public /* synthetic */ v(Object obj, int i12) {
        this.f23820a = i12;
        this.f23821b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f23820a) {
            case 0:
                OrderListFragment.E2((OrderListFragment) this.f23821b);
                break;
            case 1:
                com.aliexpress.module.global.payment.result.e.K1((PaymentPaymentResultActionViewModel) this.f23821b);
                break;
            default:
                SkyCpfVerifyFragment.U2((SkyCpfVerifyFragment) this.f23821b);
                break;
        }
    }
}
