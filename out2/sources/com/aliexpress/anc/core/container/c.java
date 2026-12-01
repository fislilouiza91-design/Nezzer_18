package com.aliexpress.anc.core.container;

import androidx.lifecycle.f0;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.android.placeorder.ui.PlaceOrderFragment;
import com.aliexpress.module.global.wallet.ae.AEWalletBindCardFragment2;
import com.aliexpress.module.home.kr.tab.KRMultiTabLayoutManager;
import com.aliexpress.module.home.kr.tab.p;
import com.aliexpress.module.placeorder.biz.ui.PlaceOrderActivity;
import com.aliexpress.w.library.page.rebind.fragment.RebindVerifyFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class c implements f0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public final void onChanged(Object obj) {
        switch (this.a) {
            case 0:
                ANCContainerView.r((ANCContainerView) this.b, (Boolean) obj);
                break;
            case 1:
                PlaceOrderFragment.F2((PlaceOrderFragment) this.b, (IAncItemModel) obj);
                break;
            case 2:
                AEWalletBindCardFragment2.t3((AEWalletBindCardFragment2) this.b, (String) obj);
                break;
            case 3:
                KRMultiTabLayoutManager.initTabLayoutObserver.1.a((p) this.b, (Boolean) obj);
                break;
            case 4:
                PlaceOrderActivity.u((PlaceOrderActivity) this.b, (Boolean) obj);
                break;
            default:
                RebindVerifyFragment.q3((RebindVerifyFragment) this.b, (com.alibaba.arch.i) obj);
                break;
        }
    }
}
