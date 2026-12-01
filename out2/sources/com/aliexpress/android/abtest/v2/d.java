package com.aliexpress.android.abtest.v2;

import android.app.Application;
import com.aliexpress.android.abtest.v2.model.NewExperimentItem;
import com.aliexpress.android.aeflash.health.HealthWatcher;
import com.aliexpress.android.aesearch.recommend.common.testhost.CommonRecommendTestHostFragment;
import com.aliexpress.module.home.v4.viewholder.ANCVenueEntranceViewHolderV2;
import com.aliexpress.module.navigation.DispatcherActivity;
import com.aliexpress.sky.user.manager.z;
import java.util.LinkedHashMap;
import tu.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class d implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                e.b((NewExperimentItem) this.b);
                break;
            case 1:
                HealthWatcher.a.c((LinkedHashMap) this.b);
                break;
            case 2:
                ((CommonRecommendTestHostFragment) this.b).K2();
                break;
            case 3:
                ANCVenueEntranceViewHolderV2.k0((ANCVenueEntranceViewHolderV2) this.b);
                break;
            case 4:
                DispatcherActivity.n((DispatcherActivity) this.b);
                break;
            case 5:
                z.h((Application) this.b);
                break;
            case 6:
                hs0.d.b((hs0.d.c) this.b);
                break;
            default:
                i.a((i) this.b);
                break;
        }
    }
}
