package com.alibaba.global.payment.ui.viewholder2;

import com.aliexpress.android.placeorder.types.PageConfig;
import com.aliexpress.android.placeorder.ui.PlaceOrderActivity;
import com.aliexpress.w.library.page.home.fragment2.WalletHomeBaseFragment;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class x implements androidx.p004lifecycle.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13776b;

    public /* synthetic */ x(Object obj, int i12) {
        this.f13775a = i12;
        this.f13776b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f13775a) {
            case 0:
                PaymentKlarnaViewHolder.a0((PaymentKlarnaViewHolder) this.f13776b, (Boolean) obj);
                break;
            case 1:
                PlaceOrderActivity.r((PlaceOrderActivity) this.f13776b, (PageConfig) obj);
                break;
            case 2:
                com.aliexpress.module.placeorder.biz.ui.PlaceOrderActivity.r((com.aliexpress.module.placeorder.biz.ui.PlaceOrderActivity) this.f13776b, (com.aliexpress.module.placeorder.engine.data.PageConfig.Popup) obj);
                break;
            default:
                WalletHomeBaseFragment.J2((WalletHomeBaseFragment) this.f13776b, (List) obj);
                break;
        }
    }
}
