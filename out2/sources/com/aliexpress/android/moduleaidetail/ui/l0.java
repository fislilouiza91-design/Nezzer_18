package com.aliexpress.android.moduleaidetail.ui;

import com.aliexpress.android.tracking.ui.tracking.TrackingFragment;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.w.library.page.open.fragment.OpenWalletCPFFragment;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class l0 implements androidx.lifecycle.f0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ AEBasicFragment b;

    public /* synthetic */ l0(AEBasicFragment aEBasicFragment, int i) {
        this.a = i;
        this.b = aEBasicFragment;
    }

    public final void onChanged(Object obj) {
        switch (this.a) {
            case 0:
                AIProductDetailFragment.T2((AIProductDetailFragment) this.b, (kotlin.l) obj);
                break;
            case 1:
                TrackingFragment.E2((TrackingFragment) this.b, (HashMap) obj);
                break;
            default:
                OpenWalletCPFFragment.n3(this.b, (com.alibaba.arch.i) obj);
                break;
        }
    }
}
