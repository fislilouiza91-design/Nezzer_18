package com.alibaba.global.payment.ui.viewholder2;

import com.aliexpress.android.moduleaisku.ui.AISkuNPANCBottomBarVHV2;
import com.aliexpress.android.placeorder.ui.PlaceOrderActivity;
import com.aliexpress.w.library.page.open.vm.OpenWalletVerifyCodeModel;
import com.aliexpress.w.library.page.open.vm.OpenWalletVerifyCodeModel$loadingState$1$1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class s implements androidx.p004lifecycle.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13758b;

    public /* synthetic */ s(Object obj, int i12) {
        this.f13757a = i12;
        this.f13758b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f13757a) {
            case 0:
                PaymentKlarnaViewHolder.X((PaymentKlarnaViewHolder) this.f13758b, (Boolean) obj);
                break;
            case 1:
                AISkuNPANCBottomBarVHV2.a0((AISkuNPANCBottomBarVHV2) this.f13758b, (String) obj);
                break;
            case 2:
                PlaceOrderActivity.D((PlaceOrderActivity) this.f13758b, (d80.b) obj);
                break;
            default:
                OpenWalletVerifyCodeModel.P0((OpenWalletVerifyCodeModel$loadingState$1$1) this.f13758b, obj);
                break;
        }
    }
}
