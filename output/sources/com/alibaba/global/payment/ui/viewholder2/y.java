package com.alibaba.global.payment.ui.viewholder2;

import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.android.placeorder.ui.PlaceOrderFragment;
import com.aliexpress.module.placeorder.biz.ui.PlaceOrderActivity;
import com.aliexpress.w.library.page.home.bean.SelectType;
import com.aliexpress.w.library.page.home.fragment2.WalletHomeBonusFragment;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class y implements androidx.p004lifecycle.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13780b;

    public /* synthetic */ y(Object obj, int i12) {
        this.f13779a = i12;
        this.f13780b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f13779a) {
            case 0:
                PaymentKlarnaViewHolder.W((PaymentKlarnaViewHolder) this.f13780b, (Boolean) obj);
                break;
            case 1:
                ANCContainerView.l((ANCContainerView) this.f13780b, (Boolean) obj);
                break;
            case 2:
                PlaceOrderFragment.E2((PlaceOrderFragment) this.f13780b, (List) obj);
                break;
            case 3:
                PlaceOrderActivity.w((PlaceOrderActivity) this.f13780b, (Map) obj);
                break;
            default:
                WalletHomeBonusFragment.S2((WalletHomeBonusFragment) this.f13780b, (SelectType) obj);
                break;
        }
    }
}
