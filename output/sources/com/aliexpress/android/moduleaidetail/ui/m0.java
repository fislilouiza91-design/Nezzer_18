package com.aliexpress.android.moduleaidetail.ui;

import com.aliexpress.android.moduleaisku.ui.AISkuUSPropertiesProvider;
import com.aliexpress.android.tracking.ui.tracking.TrackingFragment;
import com.aliexpress.component.marketing.pojo.GetShareCouponResult;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class m0 implements androidx.p004lifecycle.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f21703b;

    public /* synthetic */ m0(Object obj, int i12) {
        this.f21702a = i12;
        this.f21703b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f21702a) {
            case 0:
                AIProductDetailFragment.H2((AIProductDetailFragment) this.f21703b, (GetShareCouponResult) obj);
                break;
            case 1:
                AISkuUSPropertiesProvider.AISkuANCPropertiesViewHolder.T((AISkuUSPropertiesProvider.AISkuANCPropertiesViewHolder) this.f21703b, (List) obj);
                break;
            default:
                TrackingFragment.F2((TrackingFragment) this.f21703b, (String) obj);
                break;
        }
    }
}
