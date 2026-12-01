package com.alibaba.global.payment.ui.viewholder2;

import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.android.placeorder.types.popup.GlobalPopupData;
import com.aliexpress.android.placeorder.ui.PlaceOrderActivity;
import com.aliexpress.module.placeorder.engine.data.PODialogData;
import com.aliexpress.w.library.page.home.fragment2.WalletHomeBaseFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class w implements androidx.p004lifecycle.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13773b;

    public /* synthetic */ w(Object obj, int i12) {
        this.f13772a = i12;
        this.f13773b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f13772a) {
            case 0:
                PaymentKlarnaViewHolder.U((PaymentKlarnaViewHolder) this.f13773b, (Boolean) obj);
                break;
            case 1:
                ANCContainerView.q((ANCContainerView) this.f13773b, (com.alibaba.arch.h) obj);
                break;
            case 2:
                PlaceOrderActivity.p((PlaceOrderActivity) this.f13773b, (GlobalPopupData) obj);
                break;
            case 3:
                com.aliexpress.module.placeorder.biz.ui.PlaceOrderActivity.z((com.aliexpress.module.placeorder.biz.ui.PlaceOrderActivity) this.f13773b, (PODialogData) obj);
                break;
            default:
                WalletHomeBaseFragment.I2((WalletHomeBaseFragment) this.f13773b, (com.alibaba.arch.h) obj);
                break;
        }
    }
}
