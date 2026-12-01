package com.aliexpress.adc.ui.impl.page;

import androidx.lifecycle.f0;
import com.alibaba.arch.i;
import com.aliexpress.android.aesearch.category.page.CategoryFragment;
import com.aliexpress.w.library.page.home.WalletHomeActivity;
import hx.n;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class e implements f0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public final void onChanged(Object obj) {
        switch (this.a) {
            case 0:
                PullRefreshDelegate.c((PullRefreshDelegate$bindViewModel$1$4) this.b, obj);
                break;
            case 1:
                CategoryFragment.G2((CategoryFragment) this.b, (n) obj);
                break;
            default:
                WalletHomeActivity.o((WalletHomeActivity) this.b, (i) obj);
                break;
        }
    }
}
