package com.aliexpress.android.aesearch.srp.module.brandzone;

import androidx.lifecycle.f0;
import com.alibaba.arch.i;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment;
import com.aliexpress.android.order.ui.StatusTabsHolder;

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
                BrandZoneBackgroundModule.q((BrandZoneBackgroundModule) this.b, (d) obj);
                break;
            case 1:
                AIProductDetailFragment.Y2((AIProductDetailFragment) this.b, (i) obj);
                break;
            default:
                StatusTabsHolder.T((StatusTabsHolder) this.b, (String) obj);
                break;
        }
    }
}
