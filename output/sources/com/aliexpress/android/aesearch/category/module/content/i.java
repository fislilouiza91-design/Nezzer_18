package com.aliexpress.android.aesearch.category.module.content;

import androidx.p004lifecycle.f0;
import com.aliexpress.android.aesearch.category.types.CategoryLoadMoreStatus;
import com.aliexpress.module.global.payment.floor.viewhoder2.AEPaymentBillingAddressViewHolder;
import com.aliexpress.w.counter.signup.WSignUpCounterMainViewModel2;
import com.aliexpress.w.counter.signup.WSignUpCounterMainViewModel2$asyncRequest$1;
import com.aliexpress.w.library.page.bonus.fragment.BonusHistoryFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class i implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f18385b;

    public /* synthetic */ i(Object obj, int i12) {
        this.f18384a = i12;
        this.f18385b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f18384a) {
            case 0:
                CategoryFeedFragment.E2((CategoryFeedFragment) this.f18385b, (CategoryLoadMoreStatus) obj);
                break;
            case 1:
                WSignUpCounterMainViewModel2.h1((WSignUpCounterMainViewModel2$asyncRequest$1) this.f18385b, obj);
                break;
            case 2:
                AEPaymentBillingAddressViewHolder.a0((AEPaymentBillingAddressViewHolder) this.f18385b, (Boolean) obj);
                break;
            default:
                BonusHistoryFragment.L2((BonusHistoryFragment) this.f18385b, (com.alibaba.arch.i) obj);
                break;
        }
    }
}
