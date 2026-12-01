package com.aliexpress.module.placeorder.biz.ui;

import androidx.p004lifecycle.f0;
import com.aliexpress.w.library.page.home.fragment2.WalletHomeMyCardFragment;
import com.aliexpress.w.library.page.rebind.fragment.RebindVerifyFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class y implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f34384b;

    public /* synthetic */ y(Object obj, int i12) {
        this.f34383a = i12;
        this.f34384b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f34383a) {
            case 0:
                PlaceOrderActivity.D((PlaceOrderActivity) this.f34384b, (Integer) obj);
                break;
            case 1:
                WalletHomeMyCardFragment.S2((WalletHomeMyCardFragment) this.f34384b, (com.alibaba.arch.i) obj);
                break;
            default:
                RebindVerifyFragment.s3((RebindVerifyFragment) this.f34384b, (com.alibaba.arch.i) obj);
                break;
        }
    }
}
