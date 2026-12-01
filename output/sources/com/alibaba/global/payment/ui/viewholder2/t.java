package com.alibaba.global.payment.ui.viewholder2;

import com.aliexpress.android.placeorder.ui.PlaceOrderActivity;
import com.aliexpress.w.library.page.open.vm.OpenWalletVerifyCodeModel;
import com.aliexpress.w.library.page.open.vm.OpenWalletVerifyCodeModel$loadingState$1$2;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class t implements androidx.p004lifecycle.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13763b;

    public /* synthetic */ t(Object obj, int i12) {
        this.f13762a = i12;
        this.f13763b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f13762a) {
            case 0:
                PaymentKlarnaViewHolder.V((PaymentKlarnaViewHolder) this.f13763b, (Boolean) obj);
                break;
            case 1:
                PlaceOrderActivity.x((PlaceOrderActivity) this.f13763b, (d80.k) obj);
                break;
            case 2:
                com.aliexpress.module.placeorder.biz.ui.PlaceOrderActivity.q((com.aliexpress.module.placeorder.biz.ui.PlaceOrderActivity) this.f13763b, (String) obj);
                break;
            default:
                OpenWalletVerifyCodeModel.S0((OpenWalletVerifyCodeModel$loadingState$1$2) this.f13763b, obj);
                break;
        }
    }
}
