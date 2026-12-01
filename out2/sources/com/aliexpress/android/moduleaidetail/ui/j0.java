package com.aliexpress.android.moduleaidetail.ui;

import com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment;
import com.aliexpress.android.tracking.ui.tracking.TrackingFragment;
import com.aliexpress.framework.base.AEBasicFragment;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class j0 implements androidx.lifecycle.f0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ AEBasicFragment b;

    public /* synthetic */ j0(AEBasicFragment aEBasicFragment, int i) {
        this.a = i;
        this.b = aEBasicFragment;
    }

    public final void onChanged(Object obj) {
        switch (this.a) {
            case 0:
                AIProductDetailFragment.I2((AIProductDetailFragment) this.b, (List) obj);
                break;
            case 1:
                AISkuPanelFragment.a3((AISkuPanelFragment) this.b, (List) obj);
                break;
            default:
                TrackingFragment.H2((TrackingFragment) this.b, (com.alibaba.arch.h) obj);
                break;
        }
    }
}
