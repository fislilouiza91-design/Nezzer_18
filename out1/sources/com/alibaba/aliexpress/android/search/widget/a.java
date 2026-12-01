package com.alibaba.aliexpress.android.search.widget;

import android.view.View;
import com.alibaba.global.payment.ui.widgets.RadioItemView;
import com.aliexpress.android.order.ui.widget.OrderConfirmReceiptGoodsDialog;
import com.aliexpress.module.cart.biz.components.beans.PromotionText;
import com.aliexpress.module.global.payment.test.AEFrontPaymentTestFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7593b;

    public /* synthetic */ a(Object obj, int i10) {
        this.f7592a = i10;
        this.f7593b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f7592a) {
            case 0:
                CommonSearchBox.c((CommonSearchBox) this.f7593b, view);
                break;
            case 1:
                RadioItemView.g((RadioItemView) this.f7593b, view);
                break;
            case 2:
                com.aliexpress.android.aesearch.srp.module.waterfall.error.a.p((com.aliexpress.android.aesearch.srp.module.waterfall.error.a) this.f7593b, view);
                break;
            case 3:
                OrderConfirmReceiptGoodsDialog.F2((OrderConfirmReceiptGoodsDialog) this.f7593b, view);
                break;
            case 4:
                com.aliexpress.module.cart.dynamic_island.g.F2((com.aliexpress.module.cart.dynamic_island.g) this.f7593b, view);
                break;
            case 5:
                AEFrontPaymentTestFragment.Q2((AEFrontPaymentTestFragment) this.f7593b, view);
                break;
            default:
                ml0.b.a((PromotionText) this.f7593b, view);
                break;
        }
    }
}
