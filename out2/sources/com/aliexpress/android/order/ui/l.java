package com.aliexpress.android.order.ui;

import com.ahe.jscore.sdk.api.AHECallBackContext;
import com.alibaba.aliexpress.android.search.activate.nav.view.bar.ActivateSearchBarLayoutV2;
import com.aliexpress.component.ahe.jscore.uniapi.util.AHEUniAPIUtil;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class l implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                OrderDetailFragment$registerExternalRefreshBroadcast$receiver$1.a((OrderDetailFragment) this.b);
                break;
            case 1:
                com.aliexpress.module.traffic.c.b((com.aliexpress.module.traffic.c) this.b);
                break;
            case 2:
                ActivateSearchBarLayoutV2.b((ActivateSearchBarLayoutV2) this.b);
                break;
            case 3:
                i40.b.b((i40.a) this.b);
                break;
            default:
                AHEUniAPIUtil.a.a((AHECallBackContext) this.b);
                break;
        }
    }
}
