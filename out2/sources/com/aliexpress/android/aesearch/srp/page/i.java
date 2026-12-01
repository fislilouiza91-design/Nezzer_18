package com.aliexpress.android.aesearch.srp.page;

import androidx.lifecycle.f0;
import com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper;
import com.aliexpress.component.countrypicker.CyPrCtPickerResult;
import com.aliexpress.module.addon.anc.engine.ANCAddOnEngine;
import com.aliexpress.module.global.payment.floor.viewhoder2.AEPaymentBillingAddressViewHolder;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class i implements f0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public final void onChanged(Object obj) {
        switch (this.a) {
            case 0:
                SearchResultFragment.H2((SearchResultFragment) this.b, (Boolean) obj);
                break;
            case 1:
                AIDetailBottomBarHelper.n((AIDetailBottomBarHelper) this.b, (Boolean) obj);
                break;
            case 2:
                ANCAddOnEngine.g((ANCAddOnEngine) this.b, (List) obj);
                break;
            default:
                AEPaymentBillingAddressViewHolder.Z((AEPaymentBillingAddressViewHolder) this.b, (CyPrCtPickerResult) obj);
                break;
        }
    }
}
