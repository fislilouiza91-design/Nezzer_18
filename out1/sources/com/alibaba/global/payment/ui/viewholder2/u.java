package com.alibaba.global.payment.ui.viewholder2;

import com.alibaba.global.verifysdk.VerifyEntryActivity;
import com.alibaba.global.verifysdk.base.InitData;
import com.aliexpress.module.home.kr.tab.KRHomeViewPagerFragment;
import com.aliexpress.module.placeorder.biz.ui.PlaceOrderActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class u implements androidx.p002lifecycle.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11649b;

    public /* synthetic */ u(Object obj, int i10) {
        this.f11648a = i10;
        this.f11649b = obj;
    }

    @Override // androidx.p002lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f11648a) {
            case 0:
                PaymentKlarnaViewHolder.Y((PaymentKlarnaViewHolder) this.f11649b, (Boolean) obj);
                break;
            case 1:
                VerifyEntryActivity.k((VerifyEntryActivity) this.f11649b, (InitData) obj);
                break;
            case 2:
                KRHomeViewPagerFragment.H2((KRHomeViewPagerFragment) this.f11649b, (xp0.j) obj);
                break;
            default:
                PlaceOrderActivity.x((PlaceOrderActivity) this.f11649b, (Integer) obj);
                break;
        }
    }
}
