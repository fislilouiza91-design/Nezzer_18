package com.aliexpress.android.aesearch.category.module.content;

import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import com.aliexpress.android.aesearch.category.types.CategoryLoadStatus;
import com.aliexpress.android.aesearch.srp.page.SearchResultFragment;
import com.aliexpress.android.moduleaidetail.viewmodel.sku.SkuStateManager;
import com.aliexpress.module.global.payment.floor.viewhoder2.AEPaymentBillingAddressViewHolder;
import com.aliexpress.module.global.payment.test.AEFrontPaymentTestFragment;
import com.aliexpress.w.counter.signup.WSignUpCounterFragment2;
import com.aliexpress.w.library.page.bonus.fragment.BonusHistoryFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class h implements f0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public final void onChanged(Object obj) {
        switch (this.a) {
            case 0:
                CategoryFeedFragment.I2((CategoryFeedFragment) this.b, (CategoryLoadStatus) obj);
                break;
            case 1:
                SearchResultFragment.E2((SearchResultFragment) this.b, (com.aliexpress.android.aesearch.srp.module.waterfall.k) obj);
                break;
            case 2:
                SkuStateManager.a((d0) this.b, (Integer) obj);
                break;
            case 3:
                AEFrontPaymentTestFragment.M2((AEFrontPaymentTestFragment) this.b, (com.alibaba.global.payment.sdk.request.c) obj);
                break;
            case 4:
                WSignUpCounterFragment2.U2((WSignUpCounterFragment2) this.b, (ed1.a) obj);
                break;
            case 5:
                AEPaymentBillingAddressViewHolder.Y((AEPaymentBillingAddressViewHolder) this.b, (Boolean) obj);
                break;
            default:
                BonusHistoryFragment.K2((BonusHistoryFragment) this.b, (com.alibaba.arch.i) obj);
                break;
        }
    }
}
