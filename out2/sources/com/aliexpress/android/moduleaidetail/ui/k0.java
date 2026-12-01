package com.aliexpress.android.moduleaidetail.ui;

import com.aliexpress.android.tracking.ui.tracking.TrackingFragment;
import com.aliexpress.framework.base.AEBasicFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class k0 implements androidx.lifecycle.f0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ AEBasicFragment b;

    public /* synthetic */ k0(AEBasicFragment aEBasicFragment, int i) {
        this.a = i;
        this.b = aEBasicFragment;
    }

    public final void onChanged(Object obj) {
        switch (this.a) {
            case 0:
                AIProductDetailFragment.a3((AIProductDetailFragment) this.b, (y50.j.b) obj);
                break;
            default:
                TrackingFragment.G2((TrackingFragment) this.b, (String) obj);
                break;
        }
    }
}
