package com.aliexpress.adc.ui.impl.page;

import androidx.p004lifecycle.f0;
import com.alibaba.arch.i;
import com.aliexpress.android.aesearch.category.page.CategoryFragment;
import com.aliexpress.w.library.page.home.WalletHomeActivity;
import hx.n;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class e implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15907b;

    public /* synthetic */ e(Object obj, int i12) {
        this.f15906a = i12;
        this.f15907b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f15906a) {
            case 0:
                PullRefreshDelegate.c((PullRefreshDelegate$bindViewModel$1$4) this.f15907b, obj);
                break;
            case 1:
                CategoryFragment.G2((CategoryFragment) this.f15907b, (n) obj);
                break;
            default:
                WalletHomeActivity.o((WalletHomeActivity) this.f15907b, (i) obj);
                break;
        }
    }
}
