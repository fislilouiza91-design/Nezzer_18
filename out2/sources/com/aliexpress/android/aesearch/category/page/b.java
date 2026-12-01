package com.aliexpress.android.aesearch.category.page;

import androidx.lifecycle.f0;
import com.aliexpress.android.placeorder.ui.PlaceOrderActivity;
import com.aliexpress.module.home.kr.tab.KRHomeViewPagerFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class b implements f0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public final void onChanged(Object obj) {
        switch (this.a) {
            case 0:
                CategoryFragment.E2((CategoryFragment) this.b, (hx.n) obj);
                break;
            case 1:
                PlaceOrderActivity.w((PlaceOrderActivity) this.b, (d80.e) obj);
                break;
            default:
                KRHomeViewPagerFragment.L2((KRHomeViewPagerFragment) this.b, (Boolean) obj);
                break;
        }
    }
}
