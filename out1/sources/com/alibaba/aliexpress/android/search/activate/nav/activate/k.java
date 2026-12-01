package com.alibaba.aliexpress.android.search.activate.nav.activate;

import androidx.p002lifecycle.d0;
import androidx.p002lifecycle.f0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.ui.viewholder2.RecommendItemViewHolder;
import com.alibaba.global.payment.ui.viewmodel.PaymentRadioItemViewModel;
import com.aliexpress.android.moduleaidetail.ui.event.l;
import com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel;
import com.aliexpress.w.library.page.open.OpenWalletActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class k implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6693b;

    public /* synthetic */ k(Object obj, int i10) {
        this.f6692a = i10;
        this.f6693b = obj;
    }

    @Override // androidx.p002lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f6692a) {
            case 0:
                SearchActivatePresenter.a((SearchActivatePresenter.AnonymousClass3) this.f6693b, obj);
                break;
            case 1:
                RecommendItemViewHolder.W((PaymentRadioItemViewModel) this.f6693b, (Boolean) obj);
                break;
            case 2:
                l.a((l) this.f6693b, (Boolean) obj);
                break;
            case 3:
                AISkuPanelViewModel.O0((d0) this.f6693b, (JSONObject) obj);
                break;
            default:
                OpenWalletActivity.o((OpenWalletActivity) this.f6693b, (String) obj);
                break;
        }
    }
}
