package com.aliexpress.android.moduleaidetail.ui;

import com.aliexpress.android.moduleaisku.ui.AISkuUSPropertiesProvider;
import com.aliexpress.android.tracking.ui.tracking.TrackingFragment;
import com.aliexpress.component.marketing.pojo.GetShareCouponResult;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class m0 implements androidx.lifecycle.f0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public final void onChanged(Object obj) {
        switch (this.a) {
            case 0:
                AIProductDetailFragment.H2((AIProductDetailFragment) this.b, (GetShareCouponResult) obj);
                break;
            case 1:
                AISkuUSPropertiesProvider.AISkuANCPropertiesViewHolder.T((AISkuUSPropertiesProvider.AISkuANCPropertiesViewHolder) this.b, (List) obj);
                break;
            default:
                TrackingFragment.F2((TrackingFragment) this.b, (String) obj);
                break;
        }
    }
}
