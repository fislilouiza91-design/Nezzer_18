package com.aliexpress.android.aesearch.category.module.content;

import androidx.lifecycle.f0;
import com.aliexpress.android.aesearch.srp.share.SearchListCoordinator;
import com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper;
import com.aliexpress.android.moduleaisku.ui.AISkuANCQuantityVH;
import com.aliexpress.module.cart.anc.biz.ANCCartChoiceBarImpl;
import com.aliexpress.module.global.payment.floor.viewhoder2.AEPaymentBillingAddressViewHolder;
import com.aliexpress.module.home.kr.anc.tab.KRHomeFragmentV5;
import com.aliexpress.w.counter.signup.WSignUpCounterRepository;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class j implements f0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public final void onChanged(Object obj) {
        switch (this.a) {
            case 0:
                CategoryFeedFragment.G2((CategoryFeedFragment) this.b, (hx.k) obj);
                break;
            case 1:
                SearchListCoordinator.a((SearchListCoordinator) this.b, (nz.d) obj);
                break;
            case 2:
                AIDetailBottomBarHelper.a((AIDetailBottomBarHelper) this.b, (c60.c) obj);
                break;
            case 3:
                AISkuANCQuantityVH.X((AISkuANCQuantityVH) this.b, (String) obj);
                break;
            case 4:
                ANCCartChoiceBarImpl.f((ANCCartChoiceBarImpl) this.b, (wl0.c) obj);
                break;
            case 5:
                KRHomeFragmentV5.L2((KRHomeFragmentV5) this.b, (xp0.j) obj);
                break;
            case 6:
                WSignUpCounterRepository.a((WSignUpCounterRepository.renderData.1.1) this.b, obj);
                break;
            default:
                AEPaymentBillingAddressViewHolder.b0((AEPaymentBillingAddressViewHolder) this.b, (Boolean) obj);
                break;
        }
    }
}
