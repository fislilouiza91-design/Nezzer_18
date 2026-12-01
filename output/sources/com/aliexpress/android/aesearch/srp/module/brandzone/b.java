package com.aliexpress.android.aesearch.srp.module.brandzone;

import androidx.p004lifecycle.f0;
import com.alibaba.arch.i;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment;
import com.aliexpress.android.order.ui.StatusTabsHolder;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class b implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19753b;

    public /* synthetic */ b(Object obj, int i12) {
        this.f19752a = i12;
        this.f19753b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f19752a) {
            case 0:
                BrandZoneBackgroundModule.q((BrandZoneBackgroundModule) this.f19753b, (d) obj);
                break;
            case 1:
                AIProductDetailFragment.Y2((AIProductDetailFragment) this.f19753b, (i) obj);
                break;
            default:
                StatusTabsHolder.T((StatusTabsHolder) this.f19753b, (String) obj);
                break;
        }
    }
}
