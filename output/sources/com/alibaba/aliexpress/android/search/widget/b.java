package com.alibaba.aliexpress.android.search.widget;

import android.view.View;
import com.aliexpress.android.order.ui.widget.OrderConfirmReceiptGoodsDialog;
import com.aliexpress.module.global.payment.test.AEFrontPaymentTestFragment;
import com.aliexpress.module.home.kr.anc.tab.KRHomeFragmentV5;
import com.aliexpress.sky.user.ui.passkey.SkyPasskeyCreateAccountFragment;
import com.aliexpress.w.library.page.bonus.fragment.BonusContainerFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9700b;

    public /* synthetic */ b(Object obj, int i12) {
        this.f9699a = i12;
        this.f9700b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f9699a) {
            case 0:
                CommonSearchBox.d((CommonSearchBox) this.f9700b, view);
                break;
            case 1:
                OrderConfirmReceiptGoodsDialog.G2((OrderConfirmReceiptGoodsDialog) this.f9700b, view);
                break;
            case 2:
                com.aliexpress.module.cart.dynamic_island.g.H2((com.aliexpress.module.cart.dynamic_island.g) this.f9700b, view);
                break;
            case 3:
                AEFrontPaymentTestFragment.L2((AEFrontPaymentTestFragment) this.f9700b, view);
                break;
            case 4:
                KRHomeFragmentV5.W2((KRHomeFragmentV5) this.f9700b, view);
                break;
            case 5:
                BonusContainerFragment.J2((BonusContainerFragment) this.f9700b, view);
                break;
            default:
                SkyPasskeyCreateAccountFragment.U2((SkyPasskeyCreateAccountFragment) this.f9700b, view);
                break;
        }
    }
}
