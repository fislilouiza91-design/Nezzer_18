package com.alibaba.aliexpress.android.search.activate.nav.activate;

import androidx.p002lifecycle.d0;
import androidx.p002lifecycle.f0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.ui.viewholder2.RecommendItemViewHolder;
import com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel;
import com.aliexpress.w.library.page.open.OpenWalletActivity;
import com.aliexpress.w.library.page.open.bean.OpenWalletData;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class j implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6691b;

    public /* synthetic */ j(Object obj, int i10) {
        this.f6690a = i10;
        this.f6691b = obj;
    }

    @Override // androidx.p002lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f6690a) {
            case 0:
                SearchActivatePresenter.b((SearchActivatePresenter.AnonymousClass2) this.f6691b, obj);
                break;
            case 1:
                RecommendItemViewHolder.U((RecommendItemViewHolder) this.f6691b, (Boolean) obj);
                break;
            case 2:
                AISkuPanelViewModel.c1((d0) this.f6691b, (JSONObject) obj);
                break;
            default:
                OpenWalletActivity.q((OpenWalletActivity) this.f6691b, (OpenWalletData) obj);
                break;
        }
    }
}
