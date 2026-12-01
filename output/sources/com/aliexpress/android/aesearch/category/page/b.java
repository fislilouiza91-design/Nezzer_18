package com.aliexpress.android.aesearch.category.page;

import androidx.p004lifecycle.f0;
import com.aliexpress.android.placeorder.ui.PlaceOrderActivity;
import com.aliexpress.module.home.kr.tab.KRHomeViewPagerFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class b implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f18453b;

    public /* synthetic */ b(Object obj, int i12) {
        this.f18452a = i12;
        this.f18453b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f18452a) {
            case 0:
                CategoryFragment.E2((CategoryFragment) this.f18453b, (hx.n) obj);
                break;
            case 1:
                PlaceOrderActivity.w((PlaceOrderActivity) this.f18453b, (d80.e) obj);
                break;
            default:
                KRHomeViewPagerFragment.m79initTopLogoObserver$lambda8((KRHomeViewPagerFragment) this.f18453b, (Boolean) obj);
                break;
        }
    }
}
