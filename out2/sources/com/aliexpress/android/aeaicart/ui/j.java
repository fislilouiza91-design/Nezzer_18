package com.aliexpress.android.aeaicart.ui;

import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUInfo;
import com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel;
import com.aliexpress.module.shippingmethod.v2.ui.ShipTrackingFragment;
import com.aliexpress.w.library.page.open.fragment.OpenBindCardFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class j implements f0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public final void onChanged(Object obj) {
        switch (this.a) {
            case 0:
                CartPageFragment.F2((CartPageFragment) this.b, (String) obj);
                break;
            case 1:
                AISkuPanelViewModel.i1((d0) this.b, (GalaxySKUInfo) obj);
                break;
            case 2:
                ShipTrackingFragment.F2((ShipTrackingFragment) this.b, (com.alibaba.arch.h) obj);
                break;
            default:
                OpenBindCardFragment.o3((OpenBindCardFragment.initObserver.4) this.b, obj);
                break;
        }
    }
}
