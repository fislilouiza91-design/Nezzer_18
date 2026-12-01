package com.alibaba.global.payment.ui.viewholder2;

import com.aliexpress.module.cart.anc.biz.ANCCartFragment;
import com.aliexpress.module.shippingmethod.v2.components.shipTo.ShipToProvider;
import com.aliexpress.w.library.page.home.rep.WalletHomeBonusRepository;
import com.aliexpress.w.library.page.home.rep.WalletHomeBonusRepository$renderBonus$1$1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class f0 implements androidx.p004lifecycle.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13710b;

    public /* synthetic */ f0(Object obj, int i12) {
        this.f13709a = i12;
        this.f13710b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f13709a) {
            case 0:
                PaymentRadioItemViewHolder.V((PaymentRadioItemViewHolder) this.f13710b, (Boolean) obj);
                break;
            case 1:
                ANCCartFragment.M2((ANCCartFragment) this.f13710b, (Integer) obj);
                break;
            case 2:
                WalletHomeBonusRepository.a((WalletHomeBonusRepository$renderBonus$1$1) this.f13710b, obj);
                break;
            default:
                ShipToProvider.ShipToViewHolder.W((ShipToProvider.ShipToViewHolder) this.f13710b, (String) obj);
                break;
        }
    }
}
