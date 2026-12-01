package com.aliexpress.android.aesearch.srp.page;

import androidx.p004lifecycle.f0;
import com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper;
import com.aliexpress.component.countrypicker.CyPrCtPickerResult;
import com.aliexpress.module.addon.anc.engine.ANCAddOnEngine;
import com.aliexpress.module.global.payment.floor.viewhoder2.AEPaymentBillingAddressViewHolder;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class i implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f20152b;

    public /* synthetic */ i(Object obj, int i12) {
        this.f20151a = i12;
        this.f20152b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f20151a) {
            case 0:
                SearchResultFragment.H2((SearchResultFragment) this.f20152b, (Boolean) obj);
                break;
            case 1:
                AIDetailBottomBarHelper.n((AIDetailBottomBarHelper) this.f20152b, (Boolean) obj);
                break;
            case 2:
                ANCAddOnEngine.g((ANCAddOnEngine) this.f20152b, (List) obj);
                break;
            default:
                AEPaymentBillingAddressViewHolder.Z((AEPaymentBillingAddressViewHolder) this.f20152b, (CyPrCtPickerResult) obj);
                break;
        }
    }
}
