package com.aliexpress.android.moduleaidetail.ui;

import com.aliexpress.android.moduleaidetail.ui.shipping.AICardShippingProvider;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class g0 implements androidx.lifecycle.f0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public final void onChanged(Object obj) {
        switch (this.a) {
            case 0:
                AIProductDetailFragment.K2((AIProductDetailFragment) this.b, (HashMap) obj);
                break;
            case 1:
                AICardShippingProvider.AICardShippingHolder.X((AICardShippingProvider.AICardShippingHolder) this.b, (List) obj);
                break;
            default:
                com.aliexpress.module.home.homev3.view.manager.k.a((com.aliexpress.module.home.homev3.view.manager.k) this.b, (String) obj);
                break;
        }
    }
}
