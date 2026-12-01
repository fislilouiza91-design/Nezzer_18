package com.alibaba.global.payment.ui.viewholder2;

import com.alibaba.global.verifysdk.VerifyEntryActivity;
import com.alibaba.global.verifysdk.base.InitData;
import com.aliexpress.module.home.kr.tab.KRHomeViewPagerFragment;
import com.aliexpress.module.placeorder.biz.ui.PlaceOrderActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class u implements androidx.p004lifecycle.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13765a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13766b;

    public /* synthetic */ u(Object obj, int i12) {
        this.f13765a = i12;
        this.f13766b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f13765a) {
            case 0:
                PaymentKlarnaViewHolder.Y((PaymentKlarnaViewHolder) this.f13766b, (Boolean) obj);
                break;
            case 1:
                VerifyEntryActivity.k((VerifyEntryActivity) this.f13766b, (InitData) obj);
                break;
            case 2:
                KRHomeViewPagerFragment.m77initAtmosphereView$lambda21$lambda20((KRHomeViewPagerFragment) this.f13766b, (xp0.j) obj);
                break;
            default:
                PlaceOrderActivity.x((PlaceOrderActivity) this.f13766b, (Integer) obj);
                break;
        }
    }
}
